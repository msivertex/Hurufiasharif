package com.example

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ApplicationProvider
import com.example.islamic.DynamicPrayerTimesHeroCard
import com.example.islamic.IslamicOfflineRepository
import com.example.islamic.PrayerTimesCalculator
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h915dp")
class PrayerHeroAndTimetableTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  private fun sampleSchedule() = PrayerTimesCalculator.calculate(
    latitude = 23.8103,
    longitude = 90.4125,
    timezoneOffset = 6.0,
    locationName = "Dhaka, Bangladesh"
  )

  @Test
  fun fullTimetableDialog_english_showsSehriIftarCloseAndSingleLineTahajjudTime() {
    val schedule = sampleSchedule()
    var dismissed = false

    composeTestRule.setContent {
      MyApplicationTheme {
        FullTimetableDialog(
          prayerSchedule = schedule,
          selectedLang = "EN",
          onDismiss = { dismissed = true }
        )
      }
    }

    composeTestRule.onNodeWithTag("full_timetable_dialog").assertIsDisplayed()
    composeTestRule.onNodeWithText("Full Prayer Timetable").assertIsDisplayed()
    composeTestRule.onNodeWithText("Sehri").assertIsDisplayed()
    composeTestRule.onNodeWithText("Iftar").assertIsDisplayed()
    composeTestRule.onNodeWithText("Tahajjud / Night Prayer").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("timetable_time_tahajjud").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithText("Close").performScrollTo().assertIsDisplayed()

    // Ensure old Bengali hardcoded labels are not present in English mode
    composeTestRule.onAllNodesWithText("শেষ সেহরি", substring = true).assertCountEquals(0)
    composeTestRule.onAllNodesWithText("ইফতারের সময়", substring = true).assertCountEquals(0)
    composeTestRule.onAllNodesWithText("বন্ধ করুন").assertCountEquals(0)

    composeTestRule.onNodeWithTag("btn_close_timetable").performScrollTo().performClick()
    assertTrue(dismissed)
  }

  @Test
  fun fullTimetableDialog_bengali_localizesSehriIftarAndClose() {
    val schedule = sampleSchedule()

    composeTestRule.setContent {
      MyApplicationTheme {
        FullTimetableDialog(
          prayerSchedule = schedule,
          selectedLang = "BN",
          onDismiss = {}
        )
      }
    }

    composeTestRule.onNodeWithText("সেহরি").assertIsDisplayed()
    composeTestRule.onNodeWithText("ইফতার").assertIsDisplayed()
    composeTestRule.onNodeWithText("বন্ধ করুন").performScrollTo().assertIsDisplayed()
    composeTestRule.onAllNodesWithText("শেষ সেহরি", substring = true).assertCountEquals(0)
    composeTestRule.onAllNodesWithText("ইফতারের সময়", substring = true).assertCountEquals(0)
  }

  @Test
  fun fullTimetableDialog_arabic_showsArabicSehriIftarAndClose() {
    val schedule = sampleSchedule()

    composeTestRule.setContent {
      MyApplicationTheme {
        FullTimetableDialog(
          prayerSchedule = schedule,
          selectedLang = "AR",
          onDismiss = {}
        )
      }
    }

    composeTestRule.onNodeWithText("السحور").assertIsDisplayed()
    composeTestRule.onNodeWithText("الإفطار").assertIsDisplayed()
    composeTestRule.onNodeWithText("إغلاق").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun heroCard_removesMidnightBadgeAndHijriDate_keeps5WaqtStripAndTimetableButton() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val offlineRepo = IslamicOfflineRepository.getInstance(context)
    val schedule = sampleSchedule()
    var openCount = 0

    composeTestRule.mainClock.autoAdvance = false
    composeTestRule.setContent {
      MyApplicationTheme {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          DynamicPrayerTimesHeroCard(
            prayerSchedule = schedule,
            selectedLang = "EN",
            offlineRepo = offlineRepo,
            onOpenFullTimetable = { openCount++ }
          )
        }
      }
    }
    composeTestRule.mainClock.advanceTimeByFrame()

    // Removed Midnight / Tahajjud badge & Hijri date from hero card
    composeTestRule.onAllNodesWithText("Midnight / Tahajjud", substring = true).assertCountEquals(0)
    composeTestRule.onAllNodesWithText(" AH", substring = true).assertCountEquals(0)
    composeTestRule.onAllNodesWithText("হিজরী", substring = true).assertCountEquals(0)

    // Gregorian date pill present
    composeTestRule.onNodeWithTag("hero_gregorian_date_pill").assertIsDisplayed()

    // Interactive 5-Waqt strip & Full Monthly Timetable button both open the modal
    composeTestRule.onNodeWithTag("five_waqt_strip").performScrollTo().assertIsDisplayed().performClick()
    composeTestRule.mainClock.advanceTimeByFrame()
    composeTestRule.onNodeWithTag("btn_view_full_timetable").performScrollTo().assertIsDisplayed().performClick()
    composeTestRule.mainClock.advanceTimeByFrame()
    assertEquals(2, openCount)
  }
}
