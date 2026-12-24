package com.example.assistant

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.PersistentLanguageTopBarToggle
import com.example.SoundManager
import com.example.namaz.NamazCurriculumRepository
import com.example.ui.theme.BackgroundGray
import com.example.ui.theme.RoyalEmerald

@Composable
fun IslamicAiHomeFeatureCard(
  selectedLang: String,
  onOpenAssistant: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    shape = RoundedCornerShape(22.dp),
    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    modifier = modifier
      .fillMaxWidth()
      .clickable { onOpenAssistant() }
      .testTag("home_islamic_ai_card")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          Brush.horizontalGradient(
            listOf(Color(0xFF064E3B), Color(0xFF0A5C36), Color(0xFF047857))
          )
        )
        .padding(16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = CircleShape,
        color = Color(0xFFFEF3C7).copy(alpha = 0.2f),
        border = BorderStroke(1.dp, Color(0xFFFDE68A).copy(alpha = 0.65f)),
        modifier = Modifier.size(48.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Default.AutoAwesome,
            contentDescription = null,
            tint = Color(0xFFFDE68A),
            modifier = Modifier.size(24.dp)
          )
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = when (selectedLang) {
              "EN" -> "Islamic Education AI Assistant"
              "AR" -> "المساعد الإسلامي الذكي"
              else -> "ইসলামিক শিক্ষা AI সহায়ক"
            },
            style = TextStyle(
              fontSize = 15.5.sp,
              fontWeight = FontWeight.ExtraBold,
              color = Color.White
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = Color(0xFFFDE68A).copy(alpha = 0.24f)
          ) {
            Text(
              text = "Hanafi AI",
              style = TextStyle(
                fontSize = 9.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFEF3C7)
              ),
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
              maxLines = 1
            )
          }
        }
        Spacer(modifier = Modifier.height(3.dp))
        Text(
          text = when (selectedLang) {
            "EN" -> "Ask step-by-step Wudhu, Salah, Duas & Fiqh in Bengali across 7 modules"
            "AR" -> "اسأل عن الوضوء والصلاة والأحكام خطوة بخطوة باللغة البنغالية"
            else -> "অজু, নামাজ, সূরা-দোয়া ও হানাফি ফিকহ ধাপে ধাপে জানুন (৭ মডিউল গাইড)"
          },
          style = TextStyle(
            fontSize = 11.5.sp,
            color = Color.White.copy(alpha = 0.9f),
            lineHeight = 16.sp
          ),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color.White,
        modifier = Modifier.defaultMinSize(minHeight = 40.dp)
      ) {
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
        ) {
          Text(
            text = when (selectedLang) {
              "EN" -> "Ask AI"
              "AR" -> "اسأل"
              else -> "জিজ্ঞাসা"
            },
            style = TextStyle(
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              color = RoyalEmerald
            ),
            maxLines = 1
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IslamicAiAssistantScreen(
  selectedLang: String,
  onLanguageChange: (String) -> Unit,
  soundManager: SoundManager,
  onNavigateToNamazModule: (String) -> Unit,
  onBack: () -> Unit,
  viewModel: IslamicAiViewModel = viewModel()
) {
  BackHandler { onBack() }

  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val messages by viewModel.messages.collectAsStateWithLifecycle()
  val isAudioPlaying by soundManager.isPlayingStateFlow.collectAsStateWithLifecycle()

  var promptText by rememberSaveable { mutableStateOf("") }
  var playingMessageId by remember { mutableStateOf<String?>(null) }
  val activeAudioMsgId = if (isAudioPlaying) playingMessageId else null
  val listState = rememberLazyListState()

  val isBusy = uiState is AiChatUiState.Loading || uiState is AiChatUiState.Streaming

  LaunchedEffect(messages.size, uiState) {
    if (messages.isNotEmpty() || uiState is AiChatUiState.Streaming) {
      val targetIdx = (listState.layoutInfo.totalItemsCount - 1).coerceAtLeast(0)
      listState.animateScrollToItem(targetIdx)
    }
  }

  Scaffold(
    containerColor = BackgroundGray,
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = when (selectedLang) {
                "EN" -> "Islamic Education AI"
                "AR" -> "المساعد الإسلامي التعليمي"
                else -> "ইসলামিক শিক্ষা AI সহায়ক"
              },
              style = TextStyle(
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              ),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Text(
              text = when (selectedLang) {
                "EN" -> "Authentic Hanafi Fiqh Guide • 7 Modules"
                "AR" -> "مرشد الوضوء والصلاة على الفقه الحنفي"
                else -> "সহিহ হানাফি ফিকহ ও ৭ মডিউল গাইড"
              },
              style = TextStyle(fontSize = 11.sp, color = Color(0xFFDCFCE7)),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        },
        navigationIcon = {
          IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("ai_back_button")
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = when (selectedLang) {
                "EN" -> "Back"
                "AR" -> "رجوع"
                else -> "পেছনে যান"
              },
              tint = Color.White
            )
          }
        },
        actions = {
          if (messages.isNotEmpty()) {
            IconButton(
              onClick = {
                soundManager.stopAudio()
                playingMessageId = null
                viewModel.clearConversation()
              },
              modifier = Modifier.testTag("ai_reset_chat_button")
            ) {
              Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = when (selectedLang) {
                  "EN" -> "New conversation"
                  "AR" -> "محادثة جديدة"
                  else -> "নতুন আলোচনা"
                },
                tint = Color.White
              )
            }
          }
          PersistentLanguageTopBarToggle(
            selectedLang = selectedLang,
            onLanguageChange = onLanguageChange,
            menuContainerColor = RoyalEmerald,
            modifier = Modifier.padding(end = 6.dp)
          )
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = RoyalEmerald)
      )
    },
    bottomBar = {
      Surface(
        color = Color.White,
        shadowElevation = 10.dp,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        modifier = Modifier
          .fillMaxWidth()
          .navigationBarsPadding()
          .imePadding()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 680.dp)
            .padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          OutlinedTextField(
            value = promptText,
            onValueChange = { promptText = it },
            placeholder = {
              Text(
                text = when (selectedLang) {
                  "EN" -> "Ask about Wudhu, Salah, Duas, Farz/Wajib..."
                  "AR" -> "اكتب سؤالك عن الوضوء أو الصلاة..."
                  else -> "অজু, নামাজ, সূরা বা মাসআলা লিখুন..."
                },
                fontSize = 13.sp,
                color = Color(0xFF94A3B8)
              )
            },
            maxLines = 4,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
              focusedBorderColor = RoyalEmerald,
              unfocusedBorderColor = Color(0xFFCBD5E1),
              focusedContainerColor = Color(0xFFF8FAFC),
              unfocusedContainerColor = Color(0xFFF8FAFC)
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(
              onSend = {
                if (promptText.isNotBlank() && !isBusy) {
                  val outgoing = promptText
                  promptText = ""
                  viewModel.askQuestion(outgoing)
                }
              }
            ),
            modifier = Modifier
              .weight(1f)
              .testTag("ai_prompt_input")
          )

          Spacer(modifier = Modifier.width(8.dp))

          Surface(
            shape = CircleShape,
            color = if (promptText.isNotBlank() && !isBusy) RoyalEmerald else Color(0xFFCBD5E1),
            modifier = Modifier.size(48.dp)
          ) {
            IconButton(
              onClick = {
                if (promptText.isNotBlank() && !isBusy) {
                  val outgoing = promptText
                  promptText = ""
                  viewModel.askQuestion(outgoing)
                }
              },
              enabled = promptText.isNotBlank() && !isBusy,
              modifier = Modifier
                .fillMaxSize()
                .testTag("ai_send_button")
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = when (selectedLang) {
                  "EN" -> "Send question"
                  "AR" -> "إرسال"
                  else -> "প্রশ্ন পাঠান"
                },
                tint = Color.White,
                modifier = Modifier.size(20.dp)
              )
            }
          }
        }
      }
    }
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .testTag("ai_assistant_screen"),
      contentAlignment = Alignment.TopCenter
    ) {
      Column(
        modifier = Modifier
          .fillMaxSize()
          .widthIn(max = 680.dp)
      ) {
        // Quick 7-Module Prompt Strip
        Surface(
          color = Color.White,
          border = BorderStroke(0.5.dp, Color(0xFFE2E8F0)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(top = 8.dp, bottom = 10.dp)) {
            Text(
              text = when (selectedLang) {
                "EN" -> "Quick Topics (7 Core Modules)"
                "AR" -> "مواضيع سريعة (٧ وحدات أساسية)"
                else -> "৭টি মূল মডিউল থেকে দ্রুত প্রশ্ন করুন"
              },
              style = TextStyle(
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF475569)
              ),
              modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            LazyRow(
              contentPadding = PaddingValues(horizontal = 16.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              modifier = Modifier.testTag("ai_module_strip")
            ) {
              items(
                items = IslamicAiPromptContract.quickModuleChips,
                key = { it.moduleNumber }
              ) { chip ->
                val chipLabel = when (selectedLang) {
                  "EN" -> chip.badgeEn
                  "AR" -> chip.badgeAr
                  else -> chip.badgeBn
                }
                Surface(
                  shape = RoundedCornerShape(14.dp),
                  color = Color(0xFFECFDF5),
                  border = BorderStroke(1.dp, Color(0xFFA7F3D0)),
                  modifier = Modifier
                    .defaultMinSize(minHeight = 40.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(enabled = !isBusy) {
                      viewModel.askQuestion(
                        rawPrompt = chip.promptBn,
                        suggestedSubSectionId = chip.targetSubSectionId
                      )
                    }
                    .testTag("ai_quick_module_${chip.moduleNumber}")
                ) {
                  Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                  ) {
                    Text(
                      text = chipLabel,
                      style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = RoyalEmerald
                      ),
                      maxLines = 1
                    )
                  }
                }
              }
            }
          }
        }

        // Conversation Stream & Empty Welcome Guide
        LazyColumn(
          state = listState,
          contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
            .testTag("ai_chat_list")
        ) {
          if (messages.isEmpty() && uiState is AiChatUiState.Idle) {
            item(key = "welcome_card") {
              IslamicAiWelcomeCard(
                selectedLang = selectedLang,
                onPromptSelected = { chip ->
                  viewModel.askQuestion(chip.promptBn, chip.targetSubSectionId)
                },
                onOpenModuleDirectly = onNavigateToNamazModule
              )
            }
          }

          items(
            items = messages,
            key = { it.id }
          ) { msg ->
            if (msg.role == ChatRole.USER) {
              UserQuestionBubble(text = msg.text)
            } else {
              AssistantGuidanceCard(
                message = msg,
                selectedLang = selectedLang,
                isPlayingAudio = activeAudioMsgId == msg.id,
                onToggleAudio = {
                  if (activeAudioMsgId == msg.id) {
                    soundManager.stopAudio()
                    playingMessageId = null
                  } else {
                    playingMessageId = msg.id
                    soundManager.playLocalizedPronunciation(
                      text = msg.text,
                      langCode = "BN",
                      onComplete = { playingMessageId = null }
                    )
                  }
                },
                onOpenRelatedModule = { subId ->
                  onNavigateToNamazModule(subId)
                }
              )
            }
          }

          when (val state = uiState) {
            is AiChatUiState.Loading -> {
              item(key = "loading_indicator") {
                StreamingStatusCard(
                  text = when (selectedLang) {
                    "EN" -> "Preparing authentic Hanafi answer..."
                    "AR" -> "جارٍ إعداد الإجابة التعليمية..."
                    else -> "হানাফি ফিকহ অনুযায়ী ধাপে ধাপে উত্তর প্রস্তুত হচ্ছে..."
                  },
                  isStreaming = false
                )
              }
            }
            is AiChatUiState.Streaming -> {
              item(key = "streaming_bubble") {
                StreamingStatusCard(
                  text = state.partialText,
                  isStreaming = true
                )
              }
            }
            is AiChatUiState.Error -> {
              item(key = "error_banner") {
                AiErrorCard(
                  errorMessage = state.message,
                  selectedLang = selectedLang,
                  onRetry = { viewModel.retryLastQuestion() }
                )
              }
            }
            else -> Unit
          }
        }
      }
    }
  }
}

@Composable
private fun IslamicAiWelcomeCard(
  selectedLang: String,
  onPromptSelected: (IslamicModuleGuideChip) -> Unit,
  onOpenModuleDirectly: (String) -> Unit
) {
  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    border = BorderStroke(1.dp, Color(0xFFA7F3D0)),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("ai_welcome_card")
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
          shape = CircleShape,
          color = RoyalEmerald.copy(alpha = 0.12f),
          modifier = Modifier.size(42.dp)
        ) {
          Box(contentAlignment = Alignment.Center) {
            Text(text = "🕌", fontSize = 20.sp)
          }
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column {
          Text(
            text = "আসসালামু আলাইকুম! আমি আপনার ইসলামিক শিক্ষা সহায়ক",
            style = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald)
          )
          Text(
            text = when (selectedLang) {
              "EN" -> "Responses in polite Bengali • Arabic + pronunciation + meaning"
              "AR" -> "إجابات دقيقة بالعربية والنطق البنغالي والمعاني"
              else -> "হানাফি ফিকহ • আরবি, বাংলা উচ্চারণ ও অর্থসহ ধাপে ধাপে গাইড"
            },
            style = TextStyle(fontSize = 11.5.sp, color = Color(0xFF64748B))
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = "অজু, ৪ রাকাত ফরজ নামাজ, জামাত ও মাসবুক, ফরজ-সুন্নত-বিতর-নফল-তাহাজ্জুদ, ঈদ-জানাজা কিংবা নামাজ ভঙ্গের কারণ—যেকোনো প্রশ্ন করুন বা নিচের ৭টি মডিউল থেকে বেছে নিন:",
        style = TextStyle(fontSize = 13.sp, color = Color(0xFF334155), lineHeight = 19.sp)
      )

      Spacer(modifier = Modifier.height(12.dp))

      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        IslamicAiPromptContract.quickModuleChips.forEach { chip ->
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color(0xFFF8FAFC),
            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
            modifier = Modifier
              .fillMaxWidth()
              .defaultMinSize(minHeight = 48.dp)
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .clickable { onPromptSelected(chip) }
                .padding(horizontal = 12.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = when (selectedLang) {
                  "EN" -> chip.badgeEn
                  "AR" -> chip.badgeAr
                  else -> chip.badgeBn
                },
                style = TextStyle(
                  fontSize = 13.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = Color(0xFF0F172A)
                ),
                modifier = Modifier.weight(1f)
              )
              Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFECFDF5),
                modifier = Modifier
                  .clip(RoundedCornerShape(8.dp))
                  .clickable { onOpenModuleDirectly(chip.targetSubSectionId) }
              ) {
                Text(
                  text = when (selectedLang) {
                    "EN" -> "Open"
                    "AR" -> "فتح"
                    else -> "মডিউল"
                  },
                  style = TextStyle(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = RoyalEmerald
                  ),
                  modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun UserQuestionBubble(text: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.End
  ) {
    Surface(
      shape = RoundedCornerShape(topStart = 18.dp, topEnd = 4.dp, bottomStart = 18.dp, bottomEnd = 18.dp),
      color = RoyalEmerald,
      modifier = Modifier.widthIn(max = 310.dp)
    ) {
      Text(
        text = text,
        style = TextStyle(
          fontSize = 13.5.sp,
          color = Color.White,
          lineHeight = 19.sp
        ),
        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
      )
    }
  }
}

@Composable
private fun AssistantGuidanceCard(
  message: IslamicChatMessage,
  selectedLang: String,
  isPlayingAudio: Boolean,
  onToggleAudio: () -> Unit,
  onOpenRelatedModule: (String) -> Unit
) {
  val relatedSubSection = message.relatedSubSectionId?.let { NamazCurriculumRepository.findSubSection(it) }

  Card(
    shape = RoundedCornerShape(topStart = 4.dp, topEnd = 18.dp, bottomStart = 18.dp, bottomEnd = 18.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    border = BorderStroke(1.dp, Color(0xFFD1FAE5)),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Surface(
            shape = CircleShape,
            color = RoyalEmerald.copy(alpha = 0.12f),
            modifier = Modifier.size(26.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = RoyalEmerald,
                modifier = Modifier.size(14.dp)
              )
            }
          }
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "হরুফিয়া AI ওস্তাদ (হানাফি ফিকহ)",
            style = TextStyle(fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald)
          )
        }

        Surface(
          shape = RoundedCornerShape(10.dp),
          color = if (isPlayingAudio) RoyalEmerald else Color(0xFFF1F5F9),
          modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable { onToggleAudio() }
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
          ) {
            Icon(
              imageVector = if (isPlayingAudio) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
              contentDescription = "Listen to guidance",
              tint = if (isPlayingAudio) Color.White else RoyalEmerald,
              modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isPlayingAudio) "থামুন" else "শুনুন",
              style = TextStyle(
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = if (isPlayingAudio) Color.White else RoyalEmerald
              )
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      FormattedGuidanceText(rawText = message.text)

      if (relatedSubSection != null) {
        Spacer(modifier = Modifier.height(10.dp))
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = Color(0xFFECFDF5),
          border = BorderStroke(1.dp, Color(0xFFA7F3D0)),
          modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable { onOpenRelatedModule(relatedSubSection.id) }
            .testTag("ai_module_deep_link_${relatedSubSection.id}")
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
              Icon(
                imageVector = Icons.Default.MenuBook,
                contentDescription = null,
                tint = RoyalEmerald,
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "${relatedSubSection.title.get(selectedLang)} দেখুন",
                style = TextStyle(
                  fontSize = 12.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = RoyalEmerald
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
            Text(
              text = "➔",
              style = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun FormattedGuidanceText(rawText: String) {
  val lines = remember(rawText) { rawText.lines() }
  Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
    lines.forEach { rawLine ->
      val line = rawLine.trimEnd()
      if (line.isBlank()) {
        Spacer(modifier = Modifier.height(2.dp))
      } else {
        val trimmed = line.trimStart()
        val isHashHeading = trimmed.startsWith("#")
        val isBoldHeading = trimmed.startsWith("**") &&
          trimmed.endsWith("**") &&
          trimmed.length > 4 &&
          trimmed.indexOf("**", 2) == trimmed.length - 2
        val isHeading = isHashHeading || isBoldHeading
        val contentLine = if (isHashHeading) trimmed.trimStart('#', ' ') else line
        val annotated = remember(contentLine, isHeading) {
          parseBoldAnnotatedString(
            text = contentLine,
            boldColor = if (isHeading) Color(0xFF065F46) else Color(0xFF0F172A)
          )
        }
        Text(
          text = annotated,
          style = TextStyle(
            fontSize = if (isHeading) 14.5.sp else 13.5.sp,
            fontWeight = if (isHeading) FontWeight.Bold else FontWeight.Normal,
            color = if (isHeading) Color(0xFF065F46) else Color(0xFF1E293B),
            lineHeight = 20.sp
          )
        )
      }
    }
  }
}

private fun parseBoldAnnotatedString(
  text: String,
  boldColor: Color
): AnnotatedString = buildAnnotatedString {
  var index = 0
  while (index < text.length) {
    val startBold = text.indexOf("**", index)
    if (startBold == -1) {
      append(text.substring(index))
      break
    }
    if (startBold > index) {
      append(text.substring(index, startBold))
    }
    val endBold = text.indexOf("**", startBold + 2)
    if (endBold == -1) {
      append(text.substring(startBold + 2))
      break
    }
    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = boldColor)) {
      append(text.substring(startBold + 2, endBold))
    }
    index = endBold + 2
  }
}

@Composable
private fun StreamingStatusCard(
  text: String,
  isStreaming: Boolean
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    border = BorderStroke(1.dp, Color(0xFFBBF7D0)),
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier.padding(14.dp),
      verticalAlignment = Alignment.Top
    ) {
      CircularProgressIndicator(
        modifier = Modifier.size(18.dp),
        color = RoyalEmerald,
        strokeWidth = 2.dp
      )
      Spacer(modifier = Modifier.width(10.dp))
      if (isStreaming) {
        FormattedGuidanceText(rawText = text)
      } else {
        Text(
          text = text,
          style = TextStyle(fontSize = 13.sp, color = Color(0xFF475569), fontWeight = FontWeight.Medium)
        )
      }
    }
  }
}

@Composable
private fun AiErrorCard(
  errorMessage: String,
  selectedLang: String,
  onRetry: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)),
    border = BorderStroke(1.dp, Color(0xFFFCA5A5)),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("ai_error_banner")
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Text(
        text = when (selectedLang) {
          "EN" -> "Connection Issue"
          "AR" -> "تعذر الاتصال بالمساعد"
          else -> "AI সহায়কের সাথে সংযোগে সমস্যা হয়েছে"
        },
        style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFB91C1C))
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = errorMessage,
        style = TextStyle(fontSize = 12.5.sp, color = Color(0xFF7F1D1D), lineHeight = 18.sp)
      )
      Spacer(modifier = Modifier.height(10.dp))
      Button(
        onClick = onRetry,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626)),
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
      ) {
        Text(
          text = when (selectedLang) {
            "EN" -> "Try Again"
            "AR" -> "إعادة المحاولة"
            else -> "পুনরায় চেষ্টা করুন"
          },
          fontWeight = FontWeight.Bold,
          color = Color.White
        )
      }
    }
  }
}
