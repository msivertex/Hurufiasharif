package com.example

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import com.example.namaz.NamazCurriculumRepository
import com.example.namaz.NamazHubScreen
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h915dp")
class NamazSectionTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun curriculum_hasAllSevenModulesSeparateNaflTahajjudAndFeaturedEid() {
    val cats = NamazCurriculumRepository.categories
    assertEquals(7, cats.size)

    // Module 1: Pobitrota (Niyat, Dua, Preparation & Wudhu)
    assertEquals("cat_pobitrota", cats[0].id)
    assertEquals(listOf("pobitrota_wudhu", "pobitrota_ghusl_tayammum"), cats[0].subSections.map { it.id })
    val wudhuSub = cats[0].subSections.first { it.id == "pobitrota_wudhu" }
    assertEquals(9, wudhuSub.rulePoints.size)
    assertTrue(wudhuSub.rulePoints.any { it.badge?.bn == "ফরজ" })
    assertTrue(wudhuSub.rulePoints.any { it.badge?.bn == "সুন্নাত" })
    assertTrue(wudhuSub.rulePoints.any { it.badge?.bn == "ফরজ + সুন্নাত" })
    assertTrue(
      wudhuSub.arabicBlocks.any {
        it.arabicText.contains("أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ")
      }
    )

    // Module 2: Beginner's Salah Guide (including 4-rakat Farz walkthrough & alternatives)
    assertEquals("cat_beginner", cats[1].id)
    assertEquals(listOf("beginner_essentials", "beginner_four_rakat"), cats[1].subSections.map { it.id })

    // Module 3: 3 praying modes
    val cat3Ids = cats[2].subSections.map { it.id }
    assertEquals(listOf("mode_alone", "mode_congregation", "mode_imamat"), cat3Ids)

    // Module 4: 5 categories keeping Nafl and Tahajjud separate
    val cat4Ids = cats[3].subSections.map { it.id }
    assertEquals(
      listOf("type_farz", "type_sunnah", "type_witr", "type_nafl", "type_tahajjud"),
      cat4Ids
    )
    val nafl = cats[3].subSections.first { it.id == "type_nafl" }
    val tahajjud = cats[3].subSections.first { it.id == "type_tahajjud" }
    assertNotEquals(nafl.title.bn, tahajjud.title.bn)

    // Module 5: Featured Eid Prayer + Janaza + Other Special
    val cat5Ids = cats[4].subSections.map { it.id }
    assertEquals(listOf("special_eid", "special_janaza", "special_other"), cat5Ids)
    assertTrue(cats[4].subSections.first { it.id == "special_eid" }.isFeatured)

    // Module 6: Farz & Wajib (14 Farz & Sahu Sijdah)
    assertEquals("cat_farz_wajib", cats[5].id)
    assertEquals(listOf("pillars_farz", "pillars_wajib"), cats[5].subSections.map { it.id })

    // Module 7: Causes of Invalidating Salah
    assertEquals("cat_invalidators", cats[6].id)
    assertEquals(listOf("pillars_invalidators"), cats[6].subSections.map { it.id })

    // Verify mod_01..mod_07 resolution
    assertEquals("cat_pobitrota", NamazCurriculumRepository.findCategory("mod_01")?.id)
    assertEquals("cat_beginner", NamazCurriculumRepository.findCategory("mod_02")?.id)
    assertEquals("cat_modes", NamazCurriculumRepository.findCategory("mod_03")?.id)
    assertEquals("cat_categories", NamazCurriculumRepository.findCategory("mod_04")?.id)
    assertEquals("cat_special", NamazCurriculumRepository.findCategory("mod_05")?.id)
    assertEquals("cat_farz_wajib", NamazCurriculumRepository.findCategory("mod_06")?.id)
    assertEquals("cat_invalidators", NamazCurriculumRepository.findCategory("mod_07")?.id)

    // Verify EVERY sub-section has Arabic text, Bengali pronunciation & Bengali meaning
    cats.flatMap { it.subSections }.forEach { sub ->
      assertTrue("Missing arabicBlocks for ${sub.id}", sub.arabicBlocks.isNotEmpty())
      sub.arabicBlocks.forEach { block ->
        assertTrue(block.arabicText.isNotBlank())
        assertTrue(block.pronunciationBn.isNotBlank())
        assertTrue(block.meaningBn.isNotBlank())
        assertTrue(block.meaningEn.isNotBlank())
        assertTrue(block.meaningAr.isNotBlank())
      }
    }
  }

  @Test
  fun namazHub_rendersSevenMainModulesAndLoadsSubOptionsOnClick() {
    composeTestRule.setContent {
      MyApplicationTheme {
        NamazHubScreen(
          selectedLang = "BN",
          onLanguageChange = {},
          onBack = {}
        )
      }
    }

    // Top green hero banner card & quick utility buttons must not exist
    composeTestRule.onNodeWithText("৭ মডিউলে পূর্ণাঙ্গ পবিত্রতা ও নামাজ শিক্ষা").assertDoesNotExist()
    composeTestRule.onNodeWithTag("btn_open_11_steps").assertDoesNotExist()
    composeTestRule.onNodeWithTag("btn_open_rakat_table").assertDoesNotExist()
    composeTestRule.onNodeWithTag("btn_namaz_open_ai").assertDoesNotExist()

    // Main screen starts directly from Module 1..7 cards cleanly without premature sub-option clutter
    composeTestRule.onNodeWithTag("namaz_category_cat_pobitrota").assertIsDisplayed()
    composeTestRule.onNodeWithText("১. পবিত্রতা").assertIsDisplayed()
    composeTestRule.onNodeWithText("অজু, দোয়া ও প্রস্তুতি").assertIsDisplayed()

    // Scroll to Module 4 (Categories of Salah) and click it to load its 5 sub-options
    composeTestRule.onNodeWithTag("namaz_category_list")
      .performScrollToNode(hasTestTag("namaz_category_cat_categories"))
    composeTestRule.onNodeWithText("৪. নামাজের প্রকারভেদ ও নিয়ম").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_category_cat_categories").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("namaz_sub_options_list").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_sub_type_farz").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_sub_type_sunnah").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_sub_type_witr").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_sub_type_nafl").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_sub_type_tahajjud").performScrollTo().assertIsDisplayed()

    // Open Tahajjud detail, then back to sub-options, then back to 7 main modules
    composeTestRule.onNodeWithTag("namaz_sub_type_tahajjud").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("namaz_detail_view").assertIsDisplayed()

    composeTestRule.onNodeWithTag("namaz_back_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("namaz_sub_options_list").assertIsDisplayed()

    composeTestRule.onNodeWithTag("namaz_back_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("namaz_category_list").assertIsDisplayed()

    // Now open Module 5 Featured Eid Prayer via click -> Featured Eid -> Detail
    composeTestRule.onNodeWithTag("namaz_category_list")
      .performScrollToNode(hasTestTag("namaz_category_cat_special"))
    composeTestRule.onNodeWithTag("namaz_category_cat_special").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("namaz_sub_special_eid").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("namaz_detail_view").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_detail_view")
      .performScrollToNode(hasTestTag("namaz_arabic_card_0"))
    composeTestRule.onNodeWithTag("namaz_arabic_card_0").assertIsDisplayed()
    composeTestRule.onAllNodesWithText("বাংলা উচ্চারণ", substring = true).onFirst().assertIsDisplayed()
    composeTestRule.onAllNodesWithText("বাংলা অর্থ", substring = true).onFirst().assertIsDisplayed()
  }

  @Test
  fun namazHub_adaptsLabelsInEnglishAndArabic() {
    composeTestRule.setContent {
      MyApplicationTheme {
        NamazHubScreen(
          selectedLang = "EN",
          onLanguageChange = {},
          onBack = {}
        )
      }
    }
    composeTestRule.onNodeWithText("Namaz (Salah) Academy").assertIsDisplayed()
    composeTestRule.onNodeWithText("1. Pobitrota (Purity)").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_category_list")
      .performScrollToNode(hasTestTag("namaz_category_cat_categories"))
    composeTestRule.onNodeWithTag("namaz_category_cat_categories").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("namaz_sub_type_tahajjud").performScrollTo()
    composeTestRule.onNodeWithText("Tahajjud Prayer").assertIsDisplayed()
  }

  @Test
  fun namazHub_arabicMode_rendersArabicCategoryHeaders() {
    composeTestRule.setContent {
      MyApplicationTheme {
        NamazHubScreen(
          selectedLang = "AR",
          onLanguageChange = {},
          onBack = {}
        )
      }
    }
    composeTestRule.onNodeWithText("قسم تعليم الصلاة وأحكامها").assertIsDisplayed()
    composeTestRule.onNodeWithText("١. الطهارة").assertIsDisplayed()
  }

  @Test
  fun namazHub_opensPobitrotaWudhuWithBadgesAndPostWudhuShahadah() {
    composeTestRule.setContent {
      MyApplicationTheme {
        NamazHubScreen(
          selectedLang = "BN",
          onLanguageChange = {},
          onBack = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("namaz_category_cat_pobitrota").performClick()
    composeTestRule.waitForIdle()

    // Module 1 inner view: NO duplicate module header card ("১. পবিত্রতা" appears only once in TopAppBar)
    composeTestRule.onAllNodesWithText("১. পবিত্রতা").assertCountEquals(1)
    // Strictly 2 separate sub-cards: Card A (Wudhu) and Card B (Ghusl & Tayammum)
    composeTestRule.onNodeWithTag("namaz_sub_pobitrota_wudhu").assertIsDisplayed()
    composeTestRule.onNodeWithText("নিয়ত, দোয়া, প্রস্তুতি ও ৭ ধাপে অজু").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_sub_pobitrota_ghusl_tayammum").assertIsDisplayed()
    composeTestRule.onNodeWithText("ফরজ গোসল ও তায়াম্মুমের নিয়ম").assertIsDisplayed()

    // Click Card A: ONLY Wudhu steps, Niyat & Duas — NO Ghusl/Tayammum mixing
    composeTestRule.onNodeWithTag("namaz_sub_pobitrota_wudhu").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("namaz_detail_view").assertIsDisplayed()
    composeTestRule.onNodeWithText("ফরজ গোসল ও তায়াম্মুমের নিয়ম").assertDoesNotExist()
    composeTestRule.onNodeWithText("গোসল", substring = true).assertDoesNotExist()
    composeTestRule.onNodeWithText("তায়াম্মুম", substring = true).assertDoesNotExist()
    composeTestRule.onAllNodesWithText("সুন্নাত").onFirst().assertIsDisplayed()

    composeTestRule.onNodeWithTag("namaz_detail_view")
      .performScrollToNode(hasTestTag("namaz_rule_card_5"))
    composeTestRule.onNodeWithTag("namaz_rule_card_5").assertIsDisplayed()
    composeTestRule.onAllNodesWithText("ফরজ").onFirst().assertIsDisplayed()

    composeTestRule.onNodeWithTag("namaz_detail_view")
      .performScrollToNode(hasTestTag("namaz_arabic_card_1"))
    composeTestRule.onNodeWithTag("namaz_arabic_card_1").assertIsDisplayed()
    composeTestRule.onNodeWithText(
      "আশহাদু আল লা ইলাহা ইল্লাল্লাহু ওয়াহদাহু লা শারিকা লাহু",
      substring = true
    ).assertIsDisplayed()

    // Back to Module 1 two-card inner view, then click Card B (Ghusl & Tayammum ONLY)
    composeTestRule.onNodeWithTag("namaz_back_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("namaz_sub_pobitrota_ghusl_tayammum").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("namaz_detail_view").assertIsDisplayed()
    composeTestRule.onNodeWithText("নিয়ত, দোয়া, প্রস্তুতি ও ৭ ধাপে অজু").assertDoesNotExist()
    composeTestRule.onNodeWithText("অজু", substring = true).assertDoesNotExist()
    composeTestRule.onNodeWithText("গোসলের ৩টি ফরজ").assertIsDisplayed()
    composeTestRule.onNodeWithText("তায়াম্মুম আদায়ের নিয়ম (৩ ফরজ)").assertIsDisplayed()
  }

  @Test
  fun namazHub_module2BeginnerShowsTwoCardsAndIsolatesContent() {
    composeTestRule.setContent {
      MyApplicationTheme {
        NamazHubScreen(
          selectedLang = "BN",
          onLanguageChange = {},
          onBack = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("namaz_category_cat_beginner").performClick()
    composeTestRule.waitForIdle()

    // No duplicate top header card ("২. নতুনদের জন্য নামাজের নিয়ম" appears only once in TopAppBar)
    composeTestRule.onAllNodesWithText("২. নতুনদের জন্য নামাজের নিয়ম").assertCountEquals(1)
    // Strictly TWO distinct sub-cards
    composeTestRule.onNodeWithTag("namaz_sub_beginner_essentials").assertIsDisplayed()
    composeTestRule.onNodeWithText("নামাজ শুরুর ন্যূনতম আবশ্যক শিক্ষা").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_sub_beginner_four_rakat").assertIsDisplayed()
    composeTestRule.onNodeWithText("৪ রাকাত ফরজের পূর্ণ বিবরণ ও সহজ বিকল্প").assertIsDisplayed()

    // Click Card 1: ONLY purity/clothes, Qibla, Fatiha+short surah, 4 core postures
    composeTestRule.onNodeWithTag("namaz_sub_beginner_essentials").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("namaz_detail_view").assertIsDisplayed()
    composeTestRule.onNodeWithText("৪ রাকাত ফরজের পূর্ণ বিবরণ ও সহজ বিকল্প").assertDoesNotExist()
    composeTestRule.onNodeWithText("২. তাকবীরে তাহরীমা, হাত বাঁধা, ছানা ও তাসমিয়া").assertDoesNotExist()
    composeTestRule.onNodeWithText("১. পবিত্রতা ও পোশাকের ন্যূনতম নিয়ম").assertIsDisplayed()
    composeTestRule.onNodeWithText("২. কিবলার দিক (কাবামুখী হওয়া)").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_detail_view")
      .performScrollToNode(hasTestTag("namaz_rule_card_3"))
    composeTestRule.onNodeWithText("৪. দাঁড়ানো, রুকু, সিজদা ও বৈঠকের সংক্ষিপ্ত পরিচিতি").assertIsDisplayed()

    // Back to Module 2 two-card inner view, then click Card 2 (4-Rakat Farz & Easy Alternatives)
    composeTestRule.onNodeWithTag("namaz_back_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("namaz_sub_beginner_four_rakat").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("namaz_detail_view").assertIsDisplayed()
    composeTestRule.onNodeWithText("নামাজ শুরুর ন্যূনতম আবশ্যক শিক্ষা").assertDoesNotExist()
    composeTestRule.onNodeWithText("১. প্রস্তুতি ও নিয়ত").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_detail_view")
      .performScrollToNode(hasTestTag("namaz_rule_card_2"))
    composeTestRule.onNodeWithText("৩. ১ম রাকাত: ফাতিহা, সূরা ইখলাস, রুকু ও দুই সিজদা").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_detail_view")
      .performScrollToNode(hasTestTag("namaz_rule_card_3"))
    composeTestRule.onNodeWithText("৪. ২য় রাকাত: ফাতিহা, সূরা কাউসার ও প্রথম বৈঠক").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_detail_view")
      .performScrollToNode(hasTestTag("namaz_rule_card_6"))
    composeTestRule.onNodeWithText("৭. শেষ বৈঠক, তাশাহহুদ, দরূদ, দোয়া মাছুরা ও সালাম").assertIsDisplayed()
    composeTestRule.onNodeWithTag("namaz_detail_view")
      .performScrollToNode(hasTestTag("namaz_rule_card_7"))
    composeTestRule.onNodeWithText("৮. বড় দোয়া মুখস্থ না থাকলে নতুনদের জন্য সহজ বিকল্প").assertIsDisplayed()
  }
}
