package com.example.namaz

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.PersistentLanguageTopBarToggle
import com.example.SalatRepository
import com.example.ui.theme.BackgroundGray
import com.example.ui.theme.RoyalEmerald

private enum class NamazExtraSheet {
  NONE,
  STEPS_GUIDE,
  RAKATS_TABLE
}

private sealed interface NamazHubRoute {
  data object MainModules : NamazHubRoute
  data class ModuleSubOptions(val category: NamazCategory) : NamazHubRoute
  data class SubSectionDetail(
    val category: NamazCategory?,
    val subSection: NamazSubSection
  ) : NamazHubRoute
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NamazHubScreen(
  selectedLang: String,
  onLanguageChange: (String) -> Unit = {},
  initialSubSectionId: String? = null,
  @Suppress("UNUSED_PARAMETER") onOpenAiAssistant: (() -> Unit)? = null,
  onBack: () -> Unit
) {
  var selectedCategoryId by remember(initialSubSectionId) {
    mutableStateOf(
      initialSubSectionId?.let { NamazCurriculumRepository.findCategoryBySubSection(it)?.id }
    )
  }
  var selectedSubSectionId by remember(initialSubSectionId) { mutableStateOf(initialSubSectionId) }
  var activeExtraSheet by remember { mutableStateOf(NamazExtraSheet.NONE) }

  val currentSubSection = selectedSubSectionId?.let { NamazCurriculumRepository.findSubSection(it) }
  val currentCategory = selectedCategoryId?.let { NamazCurriculumRepository.findCategory(it) }
    ?: currentSubSection?.let { NamazCurriculumRepository.findCategoryBySubSection(it.id) }

  val currentRoute: NamazHubRoute = when {
    currentSubSection != null -> NamazHubRoute.SubSectionDetail(currentCategory, currentSubSection)
    currentCategory != null -> NamazHubRoute.ModuleSubOptions(currentCategory)
    else -> NamazHubRoute.MainModules
  }

  val handleModuleClick: (String) -> Unit = { moduleId ->
    val resolvedCategory = NamazCurriculumRepository.findCategory(moduleId)
    if (resolvedCategory != null) {
      selectedCategoryId = resolvedCategory.id
      selectedSubSectionId = null
    }
  }

  val handleNavigateBack: () -> Unit = {
    when {
      activeExtraSheet != NamazExtraSheet.NONE -> activeExtraSheet = NamazExtraSheet.NONE
      selectedSubSectionId != null -> {
        if (selectedCategoryId == null) {
          selectedCategoryId = currentCategory?.id
        }
        selectedSubSectionId = null
      }
      selectedCategoryId != null -> selectedCategoryId = null
      else -> onBack()
    }
  }

  BackHandler(
    enabled = currentSubSection != null ||
      currentCategory != null ||
      activeExtraSheet != NamazExtraSheet.NONE
  ) {
    handleNavigateBack()
  }

  Scaffold(
    containerColor = BackgroundGray,
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = when (currentRoute) {
                is NamazHubRoute.SubSectionDetail -> currentRoute.subSection.title.get(selectedLang)
                is NamazHubRoute.ModuleSubOptions -> currentRoute.category.title.get(selectedLang)
                NamazHubRoute.MainModules -> when (selectedLang) {
                  "EN" -> "Namaz (Salah) Academy"
                  "AR" -> "قسم تعليم الصلاة وأحكامها"
                  else -> "নামাজ শিক্ষা ও পূর্ণাঙ্গ গাইড"
                }
              },
              style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              ),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            val topSubtitle = when (currentRoute) {
              is NamazHubRoute.SubSectionDetail -> currentRoute.category?.title?.get(selectedLang)
              is NamazHubRoute.ModuleSubOptions -> currentRoute.category.subtitle.get(selectedLang)
              NamazHubRoute.MainModules -> null
            }
            if (topSubtitle != null) {
              Text(
                text = topSubtitle,
                style = TextStyle(fontSize = 11.sp, color = Color.White.copy(alpha = 0.85f)),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
        },
        navigationIcon = {
          IconButton(
            onClick = handleNavigateBack,
            modifier = Modifier.testTag("namaz_back_button")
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
          PersistentLanguageTopBarToggle(
            selectedLang = selectedLang,
            onLanguageChange = onLanguageChange,
            menuContainerColor = RoyalEmerald,
            modifier = Modifier.padding(end = 8.dp)
          )
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = RoyalEmerald)
      )
    }
  ) { padding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .navigationBarsPadding(),
      contentAlignment = Alignment.TopCenter
    ) {
      AnimatedContent(
        targetState = currentRoute,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "namaz_view_transition",
        modifier = Modifier
          .fillMaxSize()
          .widthIn(max = 680.dp)
      ) { route ->
        when (route) {
          NamazHubRoute.MainModules -> {
            NamazCategoryHubList(
              selectedLang = selectedLang,
              onSelectCategory = handleModuleClick
            )
          }
          is NamazHubRoute.ModuleSubOptions -> {
            NamazModuleSubOptionsView(
              category = route.category,
              selectedLang = selectedLang,
              onSelectSubSection = { selectedSubSectionId = it }
            )
          }
          is NamazHubRoute.SubSectionDetail -> {
            NamazSubSectionDetailView(
              category = route.category,
              subSection = route.subSection,
              selectedLang = selectedLang,
              onOpenSteps = { activeExtraSheet = NamazExtraSheet.STEPS_GUIDE },
              onOpenRakats = { activeExtraSheet = NamazExtraSheet.RAKATS_TABLE }
            )
          }
        }
      }
    }
  }

  when (activeExtraSheet) {
    NamazExtraSheet.STEPS_GUIDE -> NamazStepsDialog(
      selectedLang = selectedLang,
      onDismiss = { activeExtraSheet = NamazExtraSheet.NONE }
    )
    NamazExtraSheet.RAKATS_TABLE -> NamazRakatsDialog(
      selectedLang = selectedLang,
      onDismiss = { activeExtraSheet = NamazExtraSheet.NONE }
    )
    NamazExtraSheet.NONE -> Unit
  }
}

@Composable
private fun NamazCategoryHubList(
  selectedLang: String,
  onSelectCategory: (String) -> Unit
) {
  LazyColumn(
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("namaz_category_list")
  ) {
    // 7 Main Module Cards Only — starting directly from Module 1 (পবিত্রতা) down to Module 7
    items(
      items = NamazCurriculumRepository.categories,
      key = { it.id }
    ) { category ->
      NamazCategoryCard(
        category = category,
        selectedLang = selectedLang,
        onClick = { onSelectCategory(category.id) }
      )
    }

    item { Spacer(modifier = Modifier.height(20.dp)) }
  }
}

@Composable
private fun NamazCategoryCard(
  category: NamazCategory,
  selectedLang: String,
  onClick: () -> Unit
) {
  val accentColor = Color(category.accentColorHex)

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
    modifier = Modifier
      .fillMaxWidth()
      .defaultMinSize(minHeight = 80.dp)
      .clip(RoundedCornerShape(20.dp))
      .clickable(onClick = onClick)
      .testTag("namaz_category_${category.id}")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          Brush.horizontalGradient(
            listOf(
              accentColor.copy(alpha = 0.10f),
              Color.White
            )
          )
        )
        .padding(horizontal = 16.dp, vertical = 14.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = accentColor,
        modifier = Modifier.size(46.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Text(text = category.iconEmoji, fontSize = 22.sp)
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = accentColor.copy(alpha = 0.14f)
          ) {
            Text(
              text = when (selectedLang) {
                "EN" -> "MODULE ${category.numberBadge}"
                "AR" -> "الوحدة ${category.numberBadge}"
                else -> "মডিউল ${category.numberBadge}"
              },
              style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.ExtraBold,
                color = accentColor,
                letterSpacing = 0.4.sp
              ),
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
            )
          }

          Surface(
            shape = RoundedCornerShape(6.dp),
            color = Color(0xFFF1F5F9)
          ) {
            Text(
              text = when (selectedLang) {
                "EN" -> "${category.subSections.size} topics"
                "AR" -> "${category.subSections.size} أقسام"
                else -> "${category.subSections.size}টি অধ্যায়"
              },
              style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF475569)
              ),
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        }
        Spacer(modifier = Modifier.height(5.dp))
        Text(
          text = category.title.get(selectedLang),
          style = TextStyle(
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A)
          )
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = category.subtitle.get(selectedLang),
          style = TextStyle(
            fontSize = 12.5.sp,
            color = Color(0xFF475569),
            lineHeight = 17.sp
          )
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      Icon(
        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
        contentDescription = null,
        tint = accentColor
      )
    }
  }
}

@Composable
private fun NamazModuleSubOptionsView(
  category: NamazCategory,
  selectedLang: String,
  onSelectSubSection: (String) -> Unit
) {
  val accentColor = Color(category.accentColorHex)

  LazyColumn(
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("namaz_sub_options_list")
  ) {
    items(
      items = category.subSections,
      key = { it.id }
    ) { sub ->
      if (sub.isFeatured) {
        FeaturedEidPrayerCard(
          subSection = sub,
          selectedLang = selectedLang,
          onClick = { onSelectSubSection(sub.id) }
        )
      } else {
        SubSectionOptionRow(
          subSection = sub,
          accentColor = accentColor,
          selectedLang = selectedLang,
          onClick = { onSelectSubSection(sub.id) }
        )
      }
    }

    item { Spacer(modifier = Modifier.height(20.dp)) }
  }
}

@Composable
private fun FeaturedEidPrayerCard(
  subSection: NamazSubSection,
  selectedLang: String,
  onClick: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = Color.Transparent,
    border = BorderStroke(1.2.dp, Color(0xFFF59E0B).copy(alpha = 0.7f)),
    shadowElevation = 2.dp,
    modifier = Modifier
      .fillMaxWidth()
      .defaultMinSize(minHeight = 64.dp)
      .clip(RoundedCornerShape(16.dp))
      .clickable(onClick = onClick)
      .testTag("namaz_sub_${subSection.id}")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          Brush.horizontalGradient(
            listOf(Color(0xFFFEF3C7), Color(0xFFECFDF5))
          )
        )
        .padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = CircleShape,
        color = Color(0xFFD97706).copy(alpha = 0.16f),
        modifier = Modifier.size(42.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Text(text = "🌙", fontSize = 20.sp)
        }
      }
      Spacer(modifier = Modifier.width(12.dp))
      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = subSection.title.get(selectedLang),
            style = TextStyle(
              fontSize = 15.5.sp,
              fontWeight = FontWeight.ExtraBold,
              color = Color(0xFF78350F)
            )
          )
          subSection.badge?.let { badge ->
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color(0xFFD97706)
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.5.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.AutoAwesome,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(11.dp)
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                  text = badge.get(selectedLang),
                  style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White),
                  maxLines = 1
                )
              }
            }
          }
        }
        Spacer(modifier = Modifier.height(3.dp))
        Text(
          text = subSection.subtitle.get(selectedLang),
          style = TextStyle(fontSize = 12.sp, color = Color(0xFF92400E), lineHeight = 16.sp)
        )
      }
      Icon(
        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
        contentDescription = null,
        tint = Color(0xFFB45309)
      )
    }
  }
}

@Composable
private fun SubSectionOptionRow(
  subSection: NamazSubSection,
  accentColor: Color,
  selectedLang: String,
  onClick: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
    modifier = Modifier
      .fillMaxWidth()
      .defaultMinSize(minHeight = 68.dp)
      .clip(RoundedCornerShape(16.dp))
      .clickable(onClick = onClick)
      .testTag("namaz_sub_${subSection.id}")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 14.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = accentColor.copy(alpha = 0.10f),
        modifier = Modifier.size(36.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Text(text = subSection.iconEmoji, fontSize = 18.sp)
        }
      }
      Spacer(modifier = Modifier.width(11.dp))
      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = subSection.title.get(selectedLang),
            style = TextStyle(
              fontSize = 14.5.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF1E293B)
            ),
            modifier = Modifier.weight(1f, fill = false)
          )
          subSection.badge?.let { badge ->
            Spacer(modifier = Modifier.width(6.dp))
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = accentColor.copy(alpha = 0.14f)
            ) {
              Text(
                text = badge.get(selectedLang),
                style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold, color = accentColor),
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                maxLines = 1
              )
            }
          }
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = subSection.subtitle.get(selectedLang),
          style = TextStyle(fontSize = 11.5.sp, color = Color(0xFF64748B), lineHeight = 15.sp),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
      }
      Icon(
        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
        contentDescription = null,
        tint = Color(0xFF94A3B8)
      )
    }
  }
}

@Composable
private fun NamazSubSectionDetailView(
  category: NamazCategory?,
  subSection: NamazSubSection,
  selectedLang: String,
  onOpenSteps: () -> Unit,
  onOpenRakats: () -> Unit
) {
  val accentColor = Color(category?.accentColorHex ?: 0xFF047857L)

  LazyColumn(
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("namaz_detail_view")
  ) {
    // Concise Summary Card (without repeating the TopAppBar title or cross-topic sibling chips)
    item {
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
          containerColor = if (subSection.isFeatured) Color(0xFFFFFBEB) else Color(0xFFECFDF5)
        ),
        border = BorderStroke(
          1.dp,
          if (subSection.isFeatured) Color(0xFFF59E0B).copy(alpha = 0.55f) else accentColor.copy(alpha = 0.35f)
        ),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text(
            text = subSection.subtitle.get(selectedLang),
            style = TextStyle(
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold,
              color = if (subSection.isFeatured) Color(0xFF92400E) else Color(0xFF047857)
            )
          )
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = subSection.summary.get(selectedLang),
            style = TextStyle(
              fontSize = 13.5.sp,
              color = Color(0xFF1E293B),
              lineHeight = 20.sp
            )
          )

          if (subSection.showStepByStepLink || subSection.showRakatTableLink) {
            Spacer(modifier = Modifier.height(12.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              if (subSection.showStepByStepLink) {
                Button(
                  onClick = onOpenSteps,
                  colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier
                    .weight(1f)
                    .defaultMinSize(minHeight = 48.dp)
                ) {
                  Text(
                    text = when (selectedLang) {
                      "EN" -> "11-Step Guide"
                      "AR" -> "١١ خطوة"
                      else -> "১১ ধাপের গাইড"
                    },
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                  )
                }
              }
              if (subSection.showRakatTableLink) {
                OutlinedButton(
                  onClick = onOpenRakats,
                  border = BorderStroke(1.dp, RoyalEmerald),
                  shape = RoundedCornerShape(10.dp),
                  modifier = Modifier
                    .weight(1f)
                    .defaultMinSize(minHeight = 48.dp)
                ) {
                  Text(
                    text = when (selectedLang) {
                      "EN" -> "Rakat Table"
                      "AR" -> "جدول الركعات"
                      else -> "রাকাত তালিকা"
                    },
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = RoyalEmerald,
                    maxLines = 1
                  )
                }
              }
            }
          }
        }
      }
    }

    // Rule & Method Points
    itemsIndexed(subSection.rulePoints) { index, rule ->
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
          containerColor = if (rule.isHighlight) Color(0xFFF8FAFC) else Color.White
        ),
        border = BorderStroke(
          1.dp,
          if (rule.isHighlight) accentColor.copy(alpha = 0.4f) else Color(0xFFE2E8F0)
        ),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("namaz_rule_card_$index")
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Surface(
              shape = CircleShape,
              color = accentColor.copy(alpha = 0.14f),
              modifier = Modifier.size(26.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Text(
                  text = "${index + 1}",
                  style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold, color = accentColor)
                )
              }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = rule.title.get(selectedLang),
              style = TextStyle(fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A)),
              modifier = Modifier.weight(1f)
            )
            rule.badge?.let { badgeText ->
              val isFarzTag = badgeText.en.contains("Farz", ignoreCase = true)
              Spacer(modifier = Modifier.width(6.dp))
              Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isFarzTag) Color(0xFFFEF2F2) else Color(0xFFECFDF5),
                border = BorderStroke(
                  0.8.dp,
                  if (isFarzTag) Color(0xFFFCA5A5) else Color(0xFFA7F3D0)
                )
              ) {
                Text(
                  text = badgeText.get(selectedLang),
                  style = TextStyle(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isFarzTag) Color(0xFFB91C1C) else RoyalEmerald
                  ),
                  maxLines = 1,
                  modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                )
              }
            }
          }
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = rule.detail.get(selectedLang),
            style = TextStyle(fontSize = 13.sp, color = Color(0xFF334155), lineHeight = 19.sp)
          )
        }
      }
    }

    // Arabic + Bengali Pronunciation + Bengali Translation Section Header
    item {
      Text(
        text = when (selectedLang) {
          "EN" -> "Arabic Text, Bengali Pronunciation & Meaning"
          "AR" -> "النص العربي والنطق بالبنغالية والمعنى"
          else -> "আরবি পাঠ, বাংলা উচ্চারণ ও বাংলা অর্থ"
        },
        style = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald),
        modifier = Modifier.padding(top = 4.dp)
      )
    }

    // Arabic Recitation Cards (Always render Arabic, বাংলা উচ্চারণ, and বাংলা অর্থ cleanly!)
    itemsIndexed(subSection.arabicBlocks) { idx, block ->
      NamazArabicRecitationCard(
        block = block,
        selectedLang = selectedLang,
        accentColor = accentColor,
        modifier = Modifier.testTag("namaz_arabic_card_$idx")
      )
    }

    item { Spacer(modifier = Modifier.height(24.dp)) }
  }
}

@Composable
private fun NamazArabicRecitationCard(
  block: NamazArabicBlock,
  selectedLang: String,
  accentColor: Color,
  modifier: Modifier = Modifier
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f)),
    modifier = modifier.fillMaxWidth()
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(
        text = block.label.get(selectedLang),
        style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold, color = accentColor)
      )

      Spacer(modifier = Modifier.height(10.dp))

      // 1. Arabic Text Box
      Surface(
        color = Color(0xFFF8FAFC),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(
          text = block.arabicText,
          style = TextStyle(
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF064E3B),
            fontFamily = FontFamily.Serif,
            lineHeight = 32.sp,
            textAlign = TextAlign.Center
          ),
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp)
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      // 2. Bengali Pronunciation (বাংলা উচ্চারণ)
      Surface(
        color = Color(0xFFEFF6FF),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(0.8.dp, Color(0xFFBFDBFE)),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(10.dp)) {
          Text(
            text = when (selectedLang) {
              "EN" -> "Bengali Pronunciation (বাংলা উচ্চারণ)"
              "AR" -> "النطق بالبنغالية (বাংলা উচ্চারণ)"
              else -> "বাংলা উচ্চারণ"
            },
            style = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D4ED8))
          )
          Spacer(modifier = Modifier.height(3.dp))
          Text(
            text = block.pronunciationBn,
            style = TextStyle(fontSize = 13.sp, color = Color(0xFF1E3A8A), lineHeight = 19.sp)
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      // 3. Bengali Translation (বাংলা অর্থ)
      Surface(
        color = Color(0xFFECFDF5),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(0.8.dp, Color(0xFFA7F3D0)),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(10.dp)) {
          Text(
            text = when (selectedLang) {
              "EN" -> "Bengali Meaning (বাংলা অর্থ)"
              "AR" -> "المعنى بالبنغالية (বাংলা অর্থ)"
              else -> "বাংলা অর্থ"
            },
            style = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF047857))
          )
          Spacer(modifier = Modifier.height(3.dp))
          Text(
            text = block.meaningBn,
            style = TextStyle(fontSize = 13.sp, color = Color(0xFF064E3B), lineHeight = 19.sp)
          )

          if (selectedLang == "EN" || selectedLang == "AR") {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = if (selectedLang == "EN") "English: ${block.meaningEn}" else "الشرح: ${block.meaningAr}",
              style = TextStyle(fontSize = 12.sp, color = Color(0xFF334155), lineHeight = 17.sp)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun NamazStepsDialog(
  selectedLang: String,
  onDismiss: () -> Unit
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      shadowElevation = 10.dp,
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 520.dp)
        .height(540.dp)
    ) {
      Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
          text = when (selectedLang) {
            "EN" -> "11-Step Practical Salah Guide"
            "AR" -> "خطوات الصلاة الأحد عشر"
            else -> "নামাজের ১১টি ধারাবাহিক ধাপ"
          },
          style = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald)
        )
        Spacer(modifier = Modifier.height(10.dp))
        LazyColumn(
          verticalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier.weight(1f)
        ) {
          items(SalatRepository.stepsList) { step ->
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = Color(0xFFF8FAFC),
              border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                Text(
                  text = "${step.stepNumber}. ${
                    when (selectedLang) {
                      "EN" -> step.titleEn
                      "AR" -> step.titleAr
                      else -> step.titleBn
                    }
                  }",
                  style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = step.arabicPhrase,
                  style = TextStyle(fontSize = 15.sp, fontFamily = FontFamily.Serif, color = RoyalEmerald)
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = "বাংলা উচ্চারণ: ${step.pronunciationBn}",
                  style = TextStyle(fontSize = 12.sp, color = Color(0xFF1E3A8A))
                )
                Text(
                  text = "বাংলা অর্থ: ${step.meaningBn}",
                  style = TextStyle(fontSize = 12.sp, color = Color(0xFF047857))
                )
              }
            }
          }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
        ) {
          Text(
            text = when (selectedLang) {
              "EN" -> "Close"
              "AR" -> "إغلاق"
              else -> "বন্ধ করুন"
            },
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}

@Composable
private fun NamazRakatsDialog(
  selectedLang: String,
  onDismiss: () -> Unit
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      shadowElevation = 10.dp,
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 480.dp)
        .height(500.dp)
    ) {
      Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
          text = when (selectedLang) {
            "EN" -> "Daily Rakat Summary Table"
            "AR" -> "جدول الركعات اليومية"
            else -> "দৈনিক নামাজের রাকাত তালিকা"
          },
          style = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald)
        )
        Spacer(modifier = Modifier.height(10.dp))
        LazyColumn(
          verticalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier.weight(1f)
        ) {
          items(SalatRepository.rakatList) { rakat ->
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFFF8FAFC))
                .padding(horizontal = 12.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Text(
                  text = "${rakat.iconEmoji} ${if (selectedLang == "EN") rakat.prayerNameEn else rakat.prayerNameBn}",
                  style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
                )
                val breakdown = buildList {
                  if (rakat.sunnahMuakkadah > 0) add(if (selectedLang == "EN") "Sunnah M: ${rakat.sunnahMuakkadah}" else "সুন্নতে মুয়াক্কাদা: ${rakat.sunnahMuakkadah}")
                  if (rakat.farz > 0) add(if (selectedLang == "EN") "Farz: ${rakat.farz}" else "ফরজ: ${rakat.farz}")
                  if (rakat.witr > 0) add(if (selectedLang == "EN") "Witr: ${rakat.witr}" else "বিতর: ${rakat.witr}")
                  if (rakat.nafl > 0) add(if (selectedLang == "EN") "Nafl: ${rakat.nafl}" else "নফল: ${rakat.nafl}")
                }.joinToString(" | ")
                Text(text = breakdown, style = TextStyle(fontSize = 11.sp, color = Color(0xFF64748B)))
              }
              Surface(color = RoyalEmerald.copy(alpha = 0.12f), shape = RoundedCornerShape(8.dp)) {
                Text(
                  text = if (selectedLang == "EN") "${rakat.totalRakats} Rakats" else "${rakat.totalRakats} রাকাত",
                  style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald),
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
              }
            }
          }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
        ) {
          Text(
            text = when (selectedLang) {
              "EN" -> "Close"
              "AR" -> "إغلاق"
              else -> "বন্ধ করুন"
            },
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}
