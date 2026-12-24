package com.example

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.RoyalEmerald

/**
 * Supported application interface languages.
 */
enum class AppLanguageOption(
  val code: String,
  val compactLabel: String,
  val nativeLabel: String,
  val subtitle: String,
  val flagEmoji: String
) {
  ENGLISH(
    code = "EN",
    compactLabel = "EN",
    nativeLabel = "English",
    subtitle = "Global",
    flagEmoji = "🇬🇧"
  ),
  ARABIC(
    code = "AR",
    compactLabel = "عربي",
    nativeLabel = "العربية",
    subtitle = "قرآني",
    flagEmoji = "🇸🇦"
  ),
  BENGALI(
    code = "BN",
    compactLabel = "বাংলা",
    nativeLabel = "বাংলা",
    subtitle = "বাংলাদেশ",
    flagEmoji = "🇧🇩"
  );

  companion object {
    fun fromCode(code: String): AppLanguageOption {
      return when (code.uppercase()) {
        "AR" -> ARABIC
        "BN" -> BENGALI
        else -> ENGLISH
      }
    }
  }
}

/**
 * Persistent TopAppBar Language Toggle Pill & Dropdown.
 * Designed to live cleanly inside TopAppBar actions across the entire application
 * so users can switch between English, Arabic, and Bengali from any screen.
 */
@Composable
fun PersistentLanguageTopBarToggle(
  selectedLang: String,
  onLanguageChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  containerTint: Color = Color.White.copy(alpha = 0.16f),
  menuContainerColor: Color = Color(0xFF064E3B),
  triggerTestTag: String = "language_dropdown_trigger"
) {
  val context = LocalContext.current
  var expanded by remember { mutableStateOf(false) }
  val activeOption = AppLanguageOption.fromCode(selectedLang)

  Box(modifier = modifier) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = containerTint,
      border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
      modifier = Modifier
        .minimumInteractiveComponentSize()
        .clip(RoundedCornerShape(20.dp))
        .clickable { expanded = true }
        .testTag(triggerTestTag)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
      ) {
        Icon(
          imageVector = Icons.Default.Language,
          contentDescription = when (selectedLang) {
            "AR" -> "تغيير اللغة"
            "BN" -> "ভাষা পরিবর্তন"
            else -> "Change Language"
          },
          tint = Color.White,
          modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
          text = activeOption.compactLabel,
          style = TextStyle(
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 12.5.sp
          ),
          maxLines = 1
        )
        Icon(
          imageVector = Icons.Default.ArrowDropDown,
          contentDescription = null,
          tint = Color.White.copy(alpha = 0.9f),
          modifier = Modifier.size(16.dp)
        )
      }
    }

    DropdownMenu(
      expanded = expanded,
      onDismissRequest = { expanded = false },
      modifier = Modifier
        .background(menuContainerColor)
        .testTag("language_dropdown_menu")
    ) {
      AppLanguageOption.entries.forEach { option ->
        val isSelected = activeOption == option
        DropdownMenuItem(
          text = {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 40.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = option.flagEmoji, fontSize = 16.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                  Text(
                    text = option.nativeLabel,
                    style = TextStyle(
                      color = Color.White,
                      fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold,
                      fontSize = 14.sp
                    )
                  )
                  Text(
                    text = "${option.code} • ${option.subtitle}",
                    style = TextStyle(
                      color = Color.White.copy(alpha = 0.72f),
                      fontSize = 10.5.sp
                    )
                  )
                }
              }
              if (isSelected) {
                Spacer(modifier = Modifier.width(12.dp))
                Icon(
                  imageVector = Icons.Default.CheckCircle,
                  contentDescription = "Selected",
                  tint = Color(0xFF86EFAC),
                  modifier = Modifier.size(18.dp)
                )
              }
            }
          },
          onClick = {
            AuthSessionManager.saveSelectedLanguage(context, option.code)
            onLanguageChange(option.code)
            expanded = false
          },
          modifier = Modifier
            .background(
              if (isSelected) Color.White.copy(alpha = 0.14f) else Color.Transparent
            )
            .testTag("lang_option_${option.code}")
        )
      }
    }
  }
}

/**
 * Persistent 3-Way Segmented Language Toggle Bar (English | العربية | বাংলা).
 * Suitable for inline persistent display in Settings/Profile, Navigation Drawer,
 * Auth/Onboarding screen, and Preferences dialogs.
 */
@Composable
fun PersistentLanguageSegmentedBar(
  selectedLang: String,
  onLanguageChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  compact: Boolean = false,
  isDark: Boolean = false,
  testTagPrefix: String = "lang_toggle"
) {
  val context = LocalContext.current
  val activeOption = AppLanguageOption.fromCode(selectedLang)

  val trackColor = if (isDark) Color(0xFF0F172A) else Color(0xFFF1F5F9)
  val trackBorder = if (isDark) Color(0xFF334155) else Color(0xFFE2E8F0)

  Surface(
    shape = RoundedCornerShape(14.dp),
    color = trackColor,
    border = BorderStroke(1.dp, trackBorder),
    modifier = modifier
      .fillMaxWidth()
      .testTag("persistent_language_segmented_bar")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(4.dp),
      horizontalArrangement = Arrangement.spacedBy(4.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      AppLanguageOption.entries.forEach { option ->
        val isSelected = activeOption == option

        val bgColor by animateColorAsState(
          targetValue = when {
            isSelected -> RoyalEmerald
            isDark -> Color(0xFF1E293B)
            else -> Color.White
          },
          animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
          label = "lang_seg_bg_${option.code}"
        )

        val borderColor by animateColorAsState(
          targetValue = when {
            isSelected -> RoyalEmerald
            isDark -> Color(0xFF334155)
            else -> Color(0xFFE2E8F0)
          },
          animationSpec = tween(durationMillis = 180),
          label = "lang_seg_border_${option.code}"
        )

        val titleColor by animateColorAsState(
          targetValue = when {
            isSelected -> Color.White
            isDark -> Color(0xFFE2E8F0)
            else -> Color(0xFF0F172A)
          },
          animationSpec = tween(durationMillis = 180),
          label = "lang_seg_title_${option.code}"
        )

        val subColor by animateColorAsState(
          targetValue = when {
            isSelected -> Color(0xFFD1FAE5)
            isDark -> Color(0xFF94A3B8)
            else -> Color(0xFF64748B)
          },
          animationSpec = tween(durationMillis = 180),
          label = "lang_seg_sub_${option.code}"
        )

        Surface(
          shape = RoundedCornerShape(10.dp),
          color = bgColor,
          border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, borderColor),
          shadowElevation = if (isSelected) 3.dp else 0.dp,
          modifier = Modifier
            .weight(1f)
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable {
              AuthSessionManager.saveSelectedLanguage(context, option.code)
              onLanguageChange(option.code)
            }
            .testTag("${testTagPrefix}_${option.code}")
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(
                horizontal = if (compact) 4.dp else 8.dp,
                vertical = if (compact) 6.dp else 9.dp
              ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.Center
            ) {
              if (!compact) {
                Text(text = option.flagEmoji, fontSize = 13.sp)
                Spacer(modifier = Modifier.width(4.dp))
              }
              Text(
                text = option.nativeLabel,
                style = TextStyle(
                  fontSize = if (compact) 12.sp else 13.sp,
                  fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold,
                  color = titleColor
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
              )
            }

            Spacer(modifier = Modifier.height(2.dp))

            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.Center
            ) {
              if (isSelected) {
                Box(
                  modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF86EFAC))
                )
                Spacer(modifier = Modifier.width(4.dp))
              }
              Text(
                text = if (compact) option.code else "${option.code} • ${option.subtitle}",
                style = TextStyle(
                  fontSize = if (compact) 9.5.sp else 10.sp,
                  fontWeight = FontWeight.Medium,
                  color = subColor
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
        }
      }
    }
  }
}

/**
 * Compact header card wrapper for the Navigation Drawer or Onboarding screen
 * presenting the persistent language toggle with an icon and localized title.
 */
@Composable
fun PersistentLanguageCardPanel(
  selectedLang: String,
  onLanguageChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  isDark: Boolean = false,
  compact: Boolean = false,
  testTagPrefix: String = "lang_toggle"
) {
  val cardBg = if (isDark) Color(0xFF162032) else Color.White
  val borderColor = if (isDark) Color(0xFF283548) else Color(0xFFE2E8F0)

  Surface(
    shape = RoundedCornerShape(16.dp),
    color = cardBg,
    border = BorderStroke(1.dp, borderColor),
    shadowElevation = if (compact) 1.dp else 2.dp,
    modifier = modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(if (compact) 10.dp else 14.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
      ) {
        Box(
          modifier = Modifier
            .size(if (compact) 28.dp else 34.dp)
            .clip(CircleShape)
            .background(
              Brush.linearGradient(
                listOf(RoyalEmerald.copy(alpha = 0.16f), Color(0xFF10B981).copy(alpha = 0.14f))
              )
            ),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.Language,
            contentDescription = null,
            tint = if (isDark) Color(0xFF34D399) else RoyalEmerald,
            modifier = Modifier.size(if (compact) 16.dp else 19.dp)
          )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = when (selectedLang) {
              "AR" -> "لغة التطبيق (Language)"
              "BN" -> "অ্যাপের ভাষা (Language)"
              else -> "App Language"
            },
            style = TextStyle(
              fontSize = if (compact) 12.5.sp else 14.sp,
              fontWeight = FontWeight.Bold,
              color = if (isDark) Color.White else Color(0xFF0F172A)
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
          if (!compact) {
            Text(
              text = when (selectedLang) {
                "AR" -> "التبديل الفوري بين الإنجليزية والعربية والبنغالية"
                "BN" -> "ইংরেজি, আরবি ও বাংলা ভাষায় তাৎক্ষণিক পরিবর্তন"
                else -> "Switch dynamically between English, Arabic & Bengali"
              },
              style = TextStyle(
                fontSize = 11.sp,
                color = if (isDark) Color(0xFF94A3B8) else Color(0xFF64748B)
              ),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(if (compact) 8.dp else 12.dp))

      PersistentLanguageSegmentedBar(
        selectedLang = selectedLang,
        onLanguageChange = onLanguageChange,
        compact = compact,
        isDark = isDark,
        testTagPrefix = testTagPrefix
      )
    }
  }
}
