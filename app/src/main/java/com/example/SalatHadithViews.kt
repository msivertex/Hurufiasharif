package com.example

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.islamic.DailyPrayerSchedule
import com.example.ui.theme.BackgroundGray
import com.example.ui.theme.RoyalEmerald

/**
 * 1. SALAT RULES & GUIDE FULL-SCREEN VIEW
 */
@Composable
fun SalatGuideScreen(
  selectedLang: String,
  onLanguageChange: (String) -> Unit = {},
  initialSubSectionId: String? = null,
  onOpenAiAssistant: (() -> Unit)? = null,
  onBack: () -> Unit
) {
  com.example.namaz.NamazHubScreen(
    selectedLang = selectedLang,
    onLanguageChange = onLanguageChange,
    initialSubSectionId = initialSubSectionId,
    onOpenAiAssistant = onOpenAiAssistant,
    onBack = onBack
  )
}

/**
 * 2. CATEGORIZED HADITH COLLECTION FULL-SCREEN VIEW
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HadithCollectionScreen(
  selectedLang: String,
  onLanguageChange: (String) -> Unit = {},
  onBack: () -> Unit
) {
  val context = LocalContext.current
  var selectedCategoryKey by remember { mutableStateOf("all") }
  var searchQuery by remember { mutableStateOf("") }

  val categories = listOf(
    "all" to ("সকল হাদিস" to "All Hadiths"),
    "niyyah" to ("ঈমান ও নিয়ত" to "Faith & Intention"),
    "quran" to ("কুরআন শিক্ষা" to "Quran Learning"),
    "salat" to ("সালাত ও তাহারাত" to "Prayer & Purity"),
    "akhlaq" to ("উত্তম চরিত্র" to "Noble Character"),
    "charity" to ("দান ও সদকা" to "Charity & Kindness"),
    "dua" to ("যিকির ও দোয়া" to "Remembrance & Dua")
  )

  val filteredHadiths = remember(selectedCategoryKey, searchQuery) {
    HadithRepository.hadithList.filter { hadith ->
      val matchesCat = selectedCategoryKey == "all" || hadith.categoryKey == selectedCategoryKey
      val matchesSearch = searchQuery.isBlank() ||
        hadith.titleBn.contains(searchQuery, ignoreCase = true) ||
        hadith.titleEn.contains(searchQuery, ignoreCase = true) ||
        hadith.translationBn.contains(searchQuery, ignoreCase = true)
      matchesCat && matchesSearch
    }
  }

  Scaffold(
    containerColor = BackgroundGray,
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = when (selectedLang) {
              "EN" -> "Categorized Hadith Collection"
              "AR" -> "مجموعة الأحاديث النبوية"
              else -> "বিষয়ভিত্তিক সহিহ হাদিস সম্ভার"
            },
            style = TextStyle(
              fontSize = 19.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          )
        },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Back",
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
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .navigationBarsPadding(),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      // Search Bar
      OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        placeholder = {
          Text(
            text = if (selectedLang == "BN") "হাদিস বা বিষয় অনুসন্ধান করুন..." else "Search Hadith by title...",
            fontSize = 13.sp,
            color = Color(0xFF94A3B8)
          )
        },
        leadingIcon = {
          Icon(imageVector = Icons.Default.Search, contentDescription = "Search", tint = Color(0xFF64748B))
        },
        trailingIcon = {
          if (searchQuery.isNotEmpty()) {
            IconButton(onClick = { searchQuery = "" }) {
              Icon(imageVector = Icons.Default.Close, contentDescription = "Clear", tint = Color(0xFF64748B))
            }
          }
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
          focusedContainerColor = Color.White,
          unfocusedContainerColor = Color.White,
          focusedBorderColor = RoyalEmerald,
          unfocusedBorderColor = Color(0xFFE2E8F0)
        ),
        modifier = Modifier
          .fillMaxWidth()
          .widthIn(max = 680.dp)
          .padding(horizontal = 16.dp, vertical = 10.dp)
      )

      // Category filter chips row
      LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        items(categories) { (key, labels) ->
          val isSelected = selectedCategoryKey == key
          val label = if (selectedLang == "BN") labels.first else labels.second
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = if (isSelected) RoyalEmerald else Color.White,
            border = BorderStroke(1.dp, if (isSelected) RoyalEmerald else Color(0xFFCBD5E1)),
            modifier = Modifier.clickable { selectedCategoryKey = key }
          ) {
            Text(
              text = label,
              style = TextStyle(
                fontSize = 12.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) Color.White else Color(0xFF475569)
              ),
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
          .fillMaxSize()
          .widthIn(max = 680.dp)
      ) {
        items(filteredHadiths) { hadith ->
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Surface(
                  color = RoyalEmerald.copy(alpha = 0.12f),
                  shape = RoundedCornerShape(8.dp)
                ) {
                  Text(
                    text = if (selectedLang == "BN") hadith.categoryNameBn else hadith.categoryNameEn,
                    style = TextStyle(
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold,
                      color = RoyalEmerald
                    ),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                  )
                }

                IconButton(
                  onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                      type = "text/plain"
                      putExtra(
                        Intent.EXTRA_TEXT,
                        """
                        📖 ${hadith.titleBn}
                        
                        ${hadith.arabicText}
                        
                        "${hadith.translationBn}"
                        
                        — বর্ণনাকারী: ${hadith.narrator}
                        — সূত্র: ${hadith.sourceReference}
                        
                        হরুফিয়া শরিফ অ্যাপ থেকে সংগৃহীত।
                        """.trimIndent()
                      )
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "শেয়ার করুন"))
                  },
                  modifier = Modifier.size(32.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share",
                    tint = Color(0xFF64748B),
                    modifier = Modifier.size(18.dp)
                  )
                }
              }

              Spacer(modifier = Modifier.height(8.dp))

              Text(
                text = if (selectedLang == "BN") hadith.titleBn else hadith.titleEn,
                style = TextStyle(
                  fontSize = 16.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF0F172A)
                )
              )

              Spacer(modifier = Modifier.height(10.dp))

              // Arabic Text Card
              Surface(
                color = Color(0xFFF8FAFC),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                modifier = Modifier.fillMaxWidth()
              ) {
                Text(
                  text = hadith.arabicText,
                  style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = RoyalEmerald,
                    fontFamily = FontFamily.Serif,
                    lineHeight = 28.sp,
                    textAlign = TextAlign.Center
                  ),
                  modifier = Modifier.padding(14.dp)
                )
              }

              Spacer(modifier = Modifier.height(10.dp))

              Text(
                text = if (selectedLang == "BN") hadith.translationBn else hadith.translationEn,
                style = TextStyle(
                  fontSize = 14.sp,
                  color = Color(0xFF334155),
                  lineHeight = 20.sp
                )
              )

              Spacer(modifier = Modifier.height(8.dp))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(
                  text = "বর্ণনায়: ${hadith.narrator}",
                  style = TextStyle(fontSize = 12.sp, color = Color(0xFF64748B), fontWeight = FontWeight.Medium)
                )
                Text(
                  text = hadith.sourceReference,
                  style = TextStyle(fontSize = 11.sp, color = RoyalEmerald, fontWeight = FontWeight.Bold)
                )
              }
            }
          }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
      }
    }
  }
}

/**
 * 3. DAILY DUA MODAL DIALOG
 */
@Composable
fun DailyDuaDialog(
  dua: DailyDuaItem,
  selectedLang: String,
  onDismiss: () -> Unit
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      shadowElevation = 12.dp,
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 480.dp)
    ) {
      Column(
        modifier = Modifier
          .padding(20.dp)
          .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "🤲", fontSize = 24.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (selectedLang == "BN") dua.titleBn else dua.titleEn,
              style = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald)
            )
          }
          IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
            Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = Color(0xFF64748B))
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Surface(
          color = Color(0xFFF1F5F9),
          shape = RoundedCornerShape(12.dp),
          border = BorderStroke(1.dp, RoyalEmerald.copy(alpha = 0.2f)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = dua.arabicText,
            style = TextStyle(
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = RoyalEmerald,
              fontFamily = FontFamily.Serif,
              textAlign = TextAlign.Center,
              lineHeight = 30.sp
            ),
            modifier = Modifier.padding(16.dp)
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
          text = "উচ্চারণ: ${dua.pronunciationBn}",
          style = TextStyle(fontSize = 13.sp, color = Color(0xFF475569), fontWeight = FontWeight.Medium)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
          text = "অর্থ: ${dua.translationBn}",
          style = TextStyle(fontSize = 14.sp, color = Color(0xFF1E293B), lineHeight = 20.sp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
          color = Color(0xFFECFDF5),
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = "ফজিলত: ${dua.virtue}",
            style = TextStyle(fontSize = 12.sp, color = Color(0xFF047857), lineHeight = 17.sp),
            modifier = Modifier.padding(10.dp)
          )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("ঠিক আছে", fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}

/**
 * 4. VIRTUOUS DEED MODAL DIALOG
 */
@Composable
fun VirtuousDeedDialog(
  deed: VirtuousDeedItem,
  selectedLang: String,
  onDismiss: () -> Unit
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      shadowElevation = 12.dp,
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 480.dp)
    ) {
      Column(
        modifier = Modifier
          .padding(20.dp)
          .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = deed.iconEmoji, fontSize = 24.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (selectedLang == "BN") deed.titleBn else deed.titleEn,
              style = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald)
            )
          }
          IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
            Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = Color(0xFF64748B))
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = deed.descriptionBn,
          style = TextStyle(fontSize = 14.sp, color = Color(0xFF1E293B), lineHeight = 20.sp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Surface(
          color = Color(0xFFF8FAFC),
          shape = RoundedCornerShape(10.dp),
          border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text(
              text = "হাদিসের প্রমাণ:",
              style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = deed.hadithProofBn,
              style = TextStyle(fontSize = 13.sp, color = Color(0xFF475569), lineHeight = 18.sp)
            )
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
          color = Color(0xFFECFDF5),
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = "পুরস্কার: ${deed.rewardBn}",
            style = TextStyle(fontSize = 12.sp, color = Color(0xFF047857), lineHeight = 17.sp),
            modifier = Modifier.padding(10.dp)
          )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("আমল করার নিয়ত করলাম", fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}

private fun localizeTimetableDigits(input: String, lang: String): String {
  val digits = when (lang) {
    "BN" -> charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
    "AR" -> charArrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
    else -> return input
  }
  val sb = StringBuilder(input.length)
  for (c in input) {
    if (c in '0'..'9') sb.append(digits[c - '0']) else sb.append(c)
  }
  return sb.toString()
}

/**
 * 5. FULL PRAYER TIMETABLE MODAL DIALOG
 */
@Composable
fun FullTimetableDialog(
  prayerSchedule: DailyPrayerSchedule,
  selectedLang: String,
  onDismiss: () -> Unit
) {
  val closeLabel = when (selectedLang) {
    "BN" -> "বন্ধ করুন"
    "AR" -> "إغلاق"
    else -> "Close"
  }
  val sehriLabel = when (selectedLang) {
    "BN" -> "সেহরি"
    "AR" -> "السحور"
    else -> "Sehri"
  }
  val iftarLabel = when (selectedLang) {
    "BN" -> "ইফতার"
    "AR" -> "الإفطار"
    else -> "Iftar"
  }

  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = Color.White,
      shadowElevation = 12.dp,
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 480.dp)
        .testTag("full_timetable_dialog")
    ) {
      Column(
        modifier = Modifier
          .padding(20.dp)
          .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f).padding(end = 8.dp)
          ) {
            Text(text = "🕌", fontSize = 24.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Column {
              Text(
                text = when (selectedLang) {
                  "BN" -> "পূর্ণাঙ্গ নামাজের সময়সূচি"
                  "AR" -> "جدول مواقيت الصلاة الكامل"
                  else -> "Full Prayer Timetable"
                },
                style = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.Bold, color = RoyalEmerald),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Text(
                text = prayerSchedule.locationName,
                style = TextStyle(fontSize = 12.sp, color = Color(0xFF64748B)),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
          IconButton(
            onClick = onDismiss,
            modifier = Modifier
              .size(48.dp)
              .testTag("btn_close_timetable_icon")
          ) {
            Icon(
              imageVector = Icons.Default.Close,
              contentDescription = closeLabel,
              tint = Color(0xFF64748B)
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Sehri and Iftar Highlight Cards
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Surface(
            color = Color(0xFFEFF6FF),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFFBFDBFE)),
            modifier = Modifier
              .weight(1f)
              .testTag("timetable_sehri_card")
          ) {
            Column(
              modifier = Modifier.padding(10.dp),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
              ) {
                Text(text = "🌙", fontSize = 12.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = sehriLabel,
                  fontSize = 13.sp,
                  color = Color(0xFF1E40AF),
                  fontWeight = FontWeight.Bold,
                  maxLines = 1,
                  softWrap = false
                )
              }
              Spacer(modifier = Modifier.height(3.dp))
              Text(
                text = localizeTimetableDigits(prayerSchedule.sahriEndFormatted, selectedLang),
                style = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E3A8A)),
                maxLines = 1,
                softWrap = false
              )
            }
          }

          Surface(
            color = Color(0xFFFFF7ED),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFFFED7AA)),
            modifier = Modifier
              .weight(1f)
              .testTag("timetable_iftar_card")
          ) {
            Column(
              modifier = Modifier.padding(10.dp),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
              ) {
                Text(text = "🌇", fontSize = 12.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = iftarLabel,
                  fontSize = 13.sp,
                  color = Color(0xFFC2410C),
                  fontWeight = FontWeight.Bold,
                  maxLines = 1,
                  softWrap = false
                )
              }
              Spacer(modifier = Modifier.height(3.dp))
              Text(
                text = localizeTimetableDigits(prayerSchedule.iftarFormatted, selectedLang),
                style = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF9A3412)),
                maxLines = 1,
                softWrap = false
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // All 5 waqts + Sunrise + Tahajjud
        for (entry in prayerSchedule.allPrayers()) {
          val isCurrent = entry.id == prayerSchedule.currentPrayer.id
          val isNext = entry.id == prayerSchedule.nextPrayer.id

          Row(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(10.dp))
              .background(
                if (isCurrent) RoyalEmerald.copy(alpha = 0.12f)
                else if (isNext) Color(0xFFF1F5F9)
                else Color.White
              )
              .border(
                1.dp,
                if (isCurrent) RoyalEmerald else Color(0xFFE2E8F0),
                RoundedCornerShape(10.dp)
              )
              .padding(horizontal = 12.dp, vertical = 10.dp)
              .testTag("timetable_row_${entry.id}"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
            ) {
              Text(text = entry.iconEmoji, fontSize = 20.sp)
              Spacer(modifier = Modifier.width(10.dp))
              Column {
                Text(
                  text = when (selectedLang) {
                    "BN" -> entry.nameBn
                    "AR" -> entry.nameAr
                    else -> entry.nameEn
                  },
                  style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = if (isCurrent || isNext) FontWeight.Bold else FontWeight.Medium,
                    color = if (isCurrent) RoyalEmerald else Color(0xFF1E293B)
                  ),
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                if (isCurrent) {
                  Text(
                    text = when (selectedLang) {
                      "BN" -> "চলমান ওয়াক্ত"
                      "AR" -> "الوقت الحالي"
                      else -> "Current Waqt"
                    },
                    style = TextStyle(fontSize = 10.sp, color = RoyalEmerald, fontWeight = FontWeight.Bold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                } else if (isNext) {
                  Text(
                    text = when (selectedLang) {
                      "BN" -> "পরবর্তী ওয়াক্ত"
                      "AR" -> "الصلاة القادمة"
                      else -> "Next Prayer"
                    },
                    style = TextStyle(fontSize = 10.sp, color = Color(0xFF2563EB), fontWeight = FontWeight.Bold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }
              }
            }

            Text(
              text = localizeTimetableDigits(entry.timeFormatted, selectedLang),
              style = TextStyle(
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold,
                color = if (isCurrent) RoyalEmerald else Color(0xFF1E293B)
              ),
              maxLines = 1,
              softWrap = false,
              textAlign = TextAlign.End,
              modifier = Modifier.testTag("timetable_time_${entry.id}")
            )
          }
          Spacer(modifier = Modifier.height(6.dp))
        }

        Spacer(modifier = Modifier.height(14.dp))

        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 48.dp)
            .testTag("btn_close_timetable")
        ) {
          Text(
            text = closeLabel,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            softWrap = false
          )
        }
      }
    }
  }
}
