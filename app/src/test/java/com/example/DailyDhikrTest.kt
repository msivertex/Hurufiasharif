package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.Calendar

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h915dp")
class DailyDhikrTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun repository_containsQuranicAndMasnoonDuasAndRotatesByDay() {
    val entries = DailyDhikrRepository.entries
    assertTrue(entries.size >= 8)
    assertTrue(entries.any { it.sourceType == DhikrSourceType.QURANIC })
    assertTrue(entries.any { it.sourceType == DhikrSourceType.MASNOON })

    entries.forEach { entry ->
      assertTrue(entry.arabicText.isNotBlank())
      assertTrue(entry.titleEn.isNotBlank() && entry.titleBn.isNotBlank() && entry.titleAr.isNotBlank())
      assertTrue(entry.transliterationEn.isNotBlank() && entry.pronunciationBn.isNotBlank())
      assertTrue(entry.translationEn.isNotBlank() && entry.translationBn.isNotBlank() && entry.translationAr.isNotBlank())
    }

    val day1 = Calendar.getInstance().apply { set(2026, Calendar.NOVEMBER, 16) }
    val day2 = Calendar.getInstance().apply { set(2026, Calendar.NOVEMBER, 17) }
    val idx1 = DailyDhikrRepository.getDailyIndex(day1)
    val idx2 = DailyDhikrRepository.getDailyIndex(day2)
    assertNotEquals(idx1, idx2)
    assertEquals(entries[idx1].id, DailyDhikrRepository.getDailyEntry(day1).id)
  }

  @Test
  fun dailyDhikrCard_rendersAudioButtonsInEnBnArAndCyclesDuas() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val soundManager = SoundManager.getInstance(context)

    composeTestRule.setContent {
      MyApplicationTheme {
        DailyDhikrCard(
          selectedLang = "EN",
          soundManager = soundManager
        )
      }
    }

    composeTestRule.onNodeWithTag("daily_dhikr_card").assertIsDisplayed()
    composeTestRule.onNodeWithText("Daily Dhikr").assertIsDisplayed()
    composeTestRule.onNodeWithTag("daily_dhikr_arabic").assertIsDisplayed()
    composeTestRule.onNodeWithText("Audio Pronunciation").assertIsDisplayed()

    // All 3 language audio pronunciation chips are visible and clickable
    composeTestRule.onNodeWithTag("btn_dhikr_audio_ar").assertIsDisplayed().performClick()
    composeTestRule.onNodeWithTag("btn_dhikr_audio_bn").assertIsDisplayed().performClick()
    composeTestRule.onNodeWithTag("btn_dhikr_audio_en").assertIsDisplayed().performClick()
    soundManager.stopAudio()

    // Next Dua cycle button works smoothly
    composeTestRule.onNodeWithTag("btn_daily_dhikr_next").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("daily_dhikr_arabic").assertIsDisplayed()
  }

  @Test
  fun dailyDhikrCard_bengaliAndArabicLabelsAdaptDynamically() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val soundManager = SoundManager.getInstance(context)

    composeTestRule.setContent {
      MyApplicationTheme {
        DailyDhikrCard(
          selectedLang = "BN",
          soundManager = soundManager
        )
      }
    }

    composeTestRule.onNodeWithText("দৈনিক যিকির").assertIsDisplayed()
    composeTestRule.onNodeWithText("অডিও উচ্চারণ শুনুন").assertIsDisplayed()
  }

  @Test
  fun dailyDhikrCard_arabicUiAdaptsCleanly() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val soundManager = SoundManager.getInstance(context)

    composeTestRule.setContent {
      MyApplicationTheme {
        DailyDhikrCard(
          selectedLang = "AR",
          soundManager = soundManager
        )
      }
    }

    composeTestRule.onNodeWithText("الذكر اليومي").assertIsDisplayed()
    composeTestRule.onNodeWithText("النطق الصوتي").assertIsDisplayed()
  }
}
