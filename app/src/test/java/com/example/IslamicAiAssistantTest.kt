package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.assistant.AiChatUiState
import com.example.assistant.ChatRole
import com.example.assistant.IslamicAiAssistantScreen
import com.example.assistant.IslamicAiEngine
import com.example.assistant.IslamicAiPromptContract
import com.example.assistant.IslamicAiViewModel
import com.example.assistant.IslamicChatMessage
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h915dp")
class IslamicAiAssistantTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  private class StubStreamingEngine(
    private val chunks: List<String> = emptyList(),
    private val failure: Throwable? = null
  ) : IslamicAiEngine {
    var resetCount = 0

    override fun resetSession() {
      resetCount++
    }

    override fun sendMessageStream(
      prompt: String,
      history: List<IslamicChatMessage>
    ): Flow<String> = flow {
      if (failure != null) throw failure
      for (c in chunks) {
        emit(c)
      }
    }
  }

  @Test
  fun systemPromptAndSevenModulesContract_meetAllRequirements() {
    val prompt = IslamicAiPromptContract.SYSTEM_INSTRUCTION
    assertTrue(prompt.contains("Hurufiya Sharif"))
    assertTrue(prompt.contains("Hanafi fiqh"))
    assertTrue(prompt.contains("faceless"))
    assertTrue(prompt.contains("পবিত্রতা"))
    assertTrue(prompt.contains("নতুনদের জন্য নামাজের নিয়ম"))
    assertTrue(prompt.contains("নামাজ আদায়ের পদ্ধতি"))
    assertTrue(prompt.contains("নামাজের প্রকারভেদ ও নিয়ম"))
    assertTrue(prompt.contains("বিশেষ ও ব্যতিক্রমধর্মী নামাজ"))
    assertTrue(prompt.contains("নামাজের ফরজ ও ওয়াজিব"))
    assertTrue(prompt.contains("নামাজ ভঙ্গের কারণসমূহ"))
    assertTrue(prompt.contains("inner/mental intention"))
    assertTrue(prompt.contains("Bismillahir Rahmanir Rahim"))
    assertTrue(prompt.contains("1/4th of the head is Farz"))
    assertTrue(prompt.contains("أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ"))
    assertTrue(prompt.contains("আশহাদু আল লা ইলাহা ইল্লাল্লাহু ওয়াহদাহু লা শারিকা লাহু"))

    assertEquals(7, IslamicAiPromptContract.quickModuleChips.size)
    assertEquals("special_eid", IslamicAiPromptContract.detectRelatedModuleSubSectionId("ঈদের নামাজের তাকবীর"))
    assertEquals("pobitrota_wudhu", IslamicAiPromptContract.detectRelatedModuleSubSectionId("অজুর নিয়ম"))
  }

  @Test
  fun viewModel_streamsResponseAndUpdatesChatHistory() = runTest {
    val dispatcher = StandardTestDispatcher(testScheduler)
    Dispatchers.setMain(dispatcher)
    try {
      val engine = StubStreamingEngine(
        chunks = listOf(
          "**অজুর ৪ ফরজ**\n",
          "• ১. মুখমণ্ডল ধোয়া\n• ২. কনুইসহ দুই হাত ধোয়া\n• ৩. মাথা মাসেহ\n• ৪. টাখনুসহ দুই পা ধোয়া।"
        )
      )
      val vm = IslamicAiViewModel(aiEngine = engine)

      vm.askQuestion("অজুর ফরজ কয়টি?", "pobitrota_wudhu")
      advanceUntilIdle()

      val state = vm.uiState.value
      assertTrue(state is AiChatUiState.Success)
      assertEquals(2, vm.messages.value.size)
      assertEquals(ChatRole.USER, vm.messages.value[0].role)
      assertEquals(ChatRole.ASSISTANT, vm.messages.value[1].role)
      assertEquals("pobitrota_wudhu", vm.messages.value[1].relatedSubSectionId)

      vm.clearConversation()
      assertEquals(1, engine.resetCount)
      assertTrue(vm.messages.value.isEmpty())
      assertEquals(AiChatUiState.Idle, vm.uiState.value)
    } finally {
      Dispatchers.resetMain()
    }
  }

  @Test
  fun viewModel_propagatesErrorsWithoutMocking() = runTest {
    val dispatcher = StandardTestDispatcher(testScheduler)
    Dispatchers.setMain(dispatcher)
    try {
      val vm = IslamicAiViewModel(
        aiEngine = StubStreamingEngine(failure = IllegalStateException("App Check failed"))
      )

      vm.askQuestion("জানাজার নামাজের নিয়ম কী?")
      advanceUntilIdle()

      val state = vm.uiState.value
      assertTrue(state is AiChatUiState.Error)
      assertEquals("App Check failed", (state as AiChatUiState.Error).message)
    } finally {
      Dispatchers.resetMain()
    }
  }

  @Test
  fun assistantScreen_rendersModulesHandlesPromptAndShowsDeepLink() {
    val context = ApplicationProvider.getApplicationContext<android.content.Context>()
    val soundManager = SoundManager.getInstance(context)
    val vm = IslamicAiViewModel(
      aiEngine = StubStreamingEngine(
        chunks = listOf("ঈদের নামাজ ২ রাকাত ওয়াজিব এবং ৬টি অতিরিক্ত তাকবীর রয়েছে।")
      )
    )
    var navigatedModuleId: String? = null

    composeTestRule.setContent {
      MyApplicationTheme {
        IslamicAiAssistantScreen(
          selectedLang = "BN",
          onLanguageChange = {},
          soundManager = soundManager,
          onNavigateToNamazModule = { navigatedModuleId = it },
          onBack = {},
          viewModel = vm
        )
      }
    }

    composeTestRule.onNodeWithTag("ai_assistant_screen").assertIsDisplayed()
    composeTestRule.onNodeWithTag("ai_welcome_card").assertIsDisplayed()

    composeTestRule.onNodeWithTag("ai_prompt_input").performTextInput("ঈদের নামাজ কিভাবে পড়ব?")
    composeTestRule.onNodeWithTag("ai_send_button").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("ai_chat_list")
      .performScrollToNode(hasTestTag("ai_module_deep_link_special_eid"))
    composeTestRule.onNodeWithTag("ai_module_deep_link_special_eid").assertIsDisplayed().performClick()
    assertEquals("special_eid", navigatedModuleId)
  }

  @Test
  fun assistantScreen_displaysTransparentErrorCardOnFailure() {
    val context = ApplicationProvider.getApplicationContext<android.content.Context>()
    val soundManager = SoundManager.getInstance(context)
    val vm = IslamicAiViewModel(
      aiEngine = StubStreamingEngine(failure = IllegalStateException("Network unavailable"))
    )

    composeTestRule.setContent {
      MyApplicationTheme {
        IslamicAiAssistantScreen(
          selectedLang = "BN",
          onLanguageChange = {},
          soundManager = soundManager,
          onNavigateToNamazModule = {},
          onBack = {},
          viewModel = vm
        )
      }
    }

    composeTestRule.onNodeWithTag("ai_quick_module_1").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("ai_error_banner").assertIsDisplayed()
    composeTestRule.onNodeWithText("Network unavailable").assertIsDisplayed()
  }
}
