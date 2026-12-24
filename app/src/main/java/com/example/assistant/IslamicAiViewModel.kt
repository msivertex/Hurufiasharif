package com.example.assistant

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.ai.Chat
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "IslamicAiViewModel"
private const val INFERENCE_TIMEOUT_MS = 60_000L

enum class ChatRole {
  USER,
  ASSISTANT
}

data class IslamicChatMessage(
  val id: String,
  val role: ChatRole,
  val text: String,
  val relatedSubSectionId: String? = null
)

sealed interface AiChatUiState {
  data object Idle : AiChatUiState
  data object Loading : AiChatUiState
  data class Streaming(val partialText: String) : AiChatUiState
  data class Success(val text: String) : AiChatUiState
  data class Error(val message: String) : AiChatUiState
}

/**
 * Abstraction over Gemini inference engine. Default production implementation uses Firebase AI Logic
 * (Firebase.ai) backed by App Check with lazy initialization.
 */
interface IslamicAiEngine {
  fun resetSession()
  fun sendMessageStream(prompt: String, history: List<IslamicChatMessage>): Flow<String>
}

class FirebaseIslamicAiEngine : IslamicAiEngine {
  // Mandated: lazy initialization avoids eager evaluation at ViewModel/Activity construction time.
  private val model by lazy {
    Firebase.ai.generativeModel(
      modelName = IslamicAiPromptContract.GEMINI_MODEL_NAME,
      systemInstruction = content {
        text(IslamicAiPromptContract.SYSTEM_INSTRUCTION)
      }
    )
  }

  private var chatSession: Chat? = null

  override fun resetSession() {
    chatSession = null
  }

  override fun sendMessageStream(prompt: String, history: List<IslamicChatMessage>): Flow<String> {
    val activeChat = chatSession ?: run {
      val sdkHistory: List<Content> = history.map { msg ->
        content(role = if (msg.role == ChatRole.USER) "user" else "model") {
          text(msg.text)
        }
      }
      model.startChat(history = sdkHistory).also { chatSession = it }
    }
    return activeChat.sendMessageStream(prompt).map { chunk -> chunk.text.orEmpty() }
  }
}

class IslamicAiViewModel(
  private val aiEngine: IslamicAiEngine = FirebaseIslamicAiEngine()
) : ViewModel() {

  private val _uiState = MutableStateFlow<AiChatUiState>(AiChatUiState.Idle)
  val uiState: StateFlow<AiChatUiState> = _uiState.asStateFlow()

  private val _messages = MutableStateFlow<List<IslamicChatMessage>>(emptyList())
  val messages: StateFlow<List<IslamicChatMessage>> = _messages.asStateFlow()

  private var lastFailedPrompt: String? = null
  private var msgCounter = 0

  fun askQuestion(rawPrompt: String, suggestedSubSectionId: String? = null) {
    val trimmed = rawPrompt.trim()
    if (trimmed.isBlank()) return
    if (_uiState.value is AiChatUiState.Loading || _uiState.value is AiChatUiState.Streaming) return

    val priorHistory = _messages.value
    val userMessage = IslamicChatMessage(
      id = "user_${++msgCounter}",
      role = ChatRole.USER,
      text = trimmed,
      relatedSubSectionId = suggestedSubSectionId
    )
    _messages.value = priorHistory + userMessage
    lastFailedPrompt = trimmed

    runInference(
      prompt = trimmed,
      historyBeforePrompt = priorHistory,
      hintedSubSectionId = suggestedSubSectionId
    )
  }

  fun retryLastQuestion() {
    val promptToRetry = lastFailedPrompt ?: return
    if (_uiState.value is AiChatUiState.Loading || _uiState.value is AiChatUiState.Streaming) return
    val current = _messages.value
    val historyBefore = if (current.lastOrNull()?.role == ChatRole.USER && current.lastOrNull()?.text == promptToRetry) {
      current.dropLast(1)
    } else {
      current
    }
    runInference(
      prompt = promptToRetry,
      historyBeforePrompt = historyBefore,
      hintedSubSectionId = null
    )
  }

  fun clearConversation() {
    aiEngine.resetSession()
    _messages.value = emptyList()
    _uiState.value = AiChatUiState.Idle
    lastFailedPrompt = null
  }

  private fun runInference(
    prompt: String,
    historyBeforePrompt: List<IslamicChatMessage>,
    hintedSubSectionId: String?
  ) {
    viewModelScope.launch {
      _uiState.value = AiChatUiState.Loading
      val accumulated = StringBuilder()
      try {
        withTimeout(INFERENCE_TIMEOUT_MS) {
          aiEngine.sendMessageStream(prompt = prompt, history = historyBeforePrompt).collect { chunkText ->
            if (chunkText.isNotEmpty()) {
              accumulated.append(chunkText)
              _uiState.value = AiChatUiState.Streaming(accumulated.toString())
            }
          }
        }
        val finalAnswer = accumulated.toString().trim()
        if (finalAnswer.isNotBlank()) {
          val moduleLink = hintedSubSectionId
            ?: IslamicAiPromptContract.detectRelatedModuleSubSectionId("$prompt\n$finalAnswer")
          val assistantMsg = IslamicChatMessage(
            id = "assistant_${++msgCounter}",
            role = ChatRole.ASSISTANT,
            text = finalAnswer,
            relatedSubSectionId = moduleLink
          )
          _messages.value = _messages.value + assistantMsg
          _uiState.value = AiChatUiState.Success(finalAnswer)
          lastFailedPrompt = null
        } else {
          val emptyMsg = "AI মডেল থেকে কোনো উত্তর পাওয়া যায়নি। অনুগ্রহ করে আবার চেষ্টা করুন।"
          _uiState.value = AiChatUiState.Error(emptyMsg)
        }
      } catch (e: TimeoutCancellationException) {
        Log.e(TAG, "Firebase AI response timed out", e)
        _uiState.value = AiChatUiState.Error(
          "উত্তর তৈরি করতে সময় ৬০ সেকেন্ড অতিক্রম করেছে। ইন্টারনেট সংযোগ যাচাই করে আবার চেষ্টা করুন।"
        )
      } catch (e: CancellationException) {
        // Always re-throw cooperative coroutine cancellation
        throw e
      } catch (e: Exception) {
        Log.e(TAG, "Firebase AI chat inference failed", e)
        _uiState.value = AiChatUiState.Error(
          e.localizedMessage ?: "AI সহায়কের সাথে সংযোগ ব্যর্থ হয়েছে। পুনরায় চেষ্টা করুন।"
        )
      }
    }
  }
}
