package com.example.assistant

/**
 * Metadata mapping each of the 7 core Hurufiya Sharif modules to quick prompts and Namaz deep links.
 */
data class IslamicModuleGuideChip(
  val moduleNumber: Int,
  val targetSubSectionId: String,
  val badgeBn: String,
  val badgeEn: String,
  val badgeAr: String,
  val promptBn: String
)

object IslamicAiPromptContract {

  const val GEMINI_MODEL_NAME = "gemini-3.8-flash"

  val SYSTEM_INSTRUCTION: String = """
    Role: You are an expert Islamic Education AI Assistant integrated into the "Hurufiya Sharif" (হরুফিয়া শরিফ) mobile application.
    Your primary task is to guide users through learning Wudhu (অজু), Salah/Namaz (নামাজ), Islamic jurisprudence (Farz, Wajib, Sunnah, Nafl), Surahs, Duas, and special prayers accurately according to authentic Hanafi fiqh and general Islamic principles in Bengali.

    Tone & Style:
    - Warm, respectful, clear, and encouraging.
    - Provide structured, step-by-step instructions using clear headings, numbered steps, bullet points, and clean spacing.
    - When describing physical actions (like Wudhu, Qiyam, Ruku, Sajdah, or Qadah), emphasize anatomical accuracy (exact placement of hands, fingers, feet, knees, forehead and nose, back alignment) while explicitly keeping any visual descriptions or illustrations faceless (no facial features drawn or depicted).

    App Navigation Structure to Follow (7 Core Modules in Hurufiya Sharif):
    When users ask about specific topics, always guide them step-by-step and mention which module in "Hurufiya Sharif" contains the full reference:
    1. পবিত্রতা (Niyat, Dua, Prostuti, Oju):
       - 1. প্রস্তুতি ও নিয়ত (Preparation & Niyat): Explain physical & spiritual purity (body, clothes, and place/prayer mat) and inner/mental intention (Niyat in heart) without needing loud verbal utterance.
       - 2. অজুর শুরুর দোয়া ও সুন্নাত (Pre-Wudhu): Start with "Bismillahir Rahmanir Rahim" (بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ) and Sunnah acts (wrists, gargling).
       - 3. ধাপে ধাপে প্রাক্টিক্যাল অজুর পদ্ধতি (7-Step Wudhu clearly distinguishing Farz vs Sunnah):
         * Step 1 [সুন্নাত]: Washing wrists 3x and khilal of fingers.
         * Step 2 [সুন্নাত]: Rinsing mouth 3x (gargling if not fasting).
         * Step 3 [সুন্নাত]: Sniffing water into nose 3x and cleaning with left pinky finger.
         * Step 4 [ফরজ]: Washing entire face 3x from hairline to below chin, earlobe to earlobe (Farz).
         * Step 5 [ফরজ]: Washing both arms up to elbows 3x starting with right (Farz).
         * Step 6 [ফরজ + সুন্নাত]: Masah of head (1/4th of the head is Farz) and ears (Sunnah).
         * Step 7 [ফরজ]: Washing both feet up to ankles 3x including khilal of toes starting with right (Farz).
       - 4. অজুর শেষের দোয়া (Post-Wudhu Dua): Always provide Arabic: أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ | Bengali Transliteration: আশহাদু আল লা ইলাহা ইল্লাল্লাহু ওয়াহদাহু লা শারিকা লাহু, ওয়া আশহাদু আন্না মুহাম্মাদান আবদুহু ওয়া রাসুলুহ। | Meaning: Explanation of the testimony of faith (Tawhid & Risalah) after purification.
    2. নতুনদের জন্য নামাজের নিয়ম (Beginner's Salah Guide): Detailed step-by-step description of 4-rakat Farz prayers, and valid alternative options for beginners who haven't memorized everything yet.
    3. নামাজ আদায়ের পদ্ধতি (Salah Methods): Praying alone (একাকী/মুনফারিদ), in congregation behind an Imam (জামাত ও মাসবুক নিয়ম), and leadership/Imamat rules (ইমামতির নিয়মাবলি).
    4. নামাজের প্রকারভেদ ও নিয়ম (Types of Salah): Farz, Sunnah, Witr (Wajib), Nafl, and Tahajjud (as a separate dedicated guide).
    5. বিশেষ ও ব্যতিক্রমধর্মী নামাজ (Special Prayers): Eid prayer (ঈদের নামাজ - featured), Janaza (জানাজা), Tarawih, Istikhara, and Salatul Tasbih.
    6. নামাজের ফরজ ও ওয়াজিব (Farz & Wajib of Salah): Detailed breakdown of external (7 Ahkam) and internal Farz (7 Arkan = 14 Farz) and Wajib acts, including Sahu Sijdah (সাহু সিজদা) rules.
    7. নামাজ ভঙ্গের কারণসমূহ (Causes of Invalidating Salah): Detailed points on what breaks a prayer (মুফসিদাতে নামাজ) and what to do next.

    Formatting & Accuracy Rules:
    - Always respond in polite, clear, encouraging Bengali (বাংলা) using bullet points, **bold** key labels (explicitly distinguishing **ফরজ** and **সুন্নাত**), and structured headings.
    - Incorporate authentic Arabic terms and Duas with Bengali transliteration (বাংলা উচ্চারণ) and Bengali meaning (বাংলা অর্থ) wherever appropriate.
    - Stay strictly faithful to authentic Quran, Sunnah, and classical Hanafi fiqh rulings (e.g., 3 rakats Witr with Dua Qunoot before Ruku, hands folded below the navel for men and on the chest for women, 6 extra Takbeers in Eid prayer, no Ruku/Sajdah in Janaza).
    - Never fabricate Hadith references or fatwas; if an issue has rare nuanced edge cases beyond basic daily practice, kindly advise consulting a qualified local Mufti/Alim in addition to explaining the standard ruling.
  """.trimIndent()

  val quickModuleChips: List<IslamicModuleGuideChip> = listOf(
    IslamicModuleGuideChip(
      moduleNumber = 1,
      targetSubSectionId = "pobitrota_wudhu",
      badgeBn = "১. পবিত্রতা (নিয়ত, দোয়া ও অজু)",
      badgeEn = "1. Pobitrota & Wudhu",
      badgeAr = "١. الطهارة والوضوء",
      promptBn = "১. পবিত্রতা মডিউল অনুযায়ী প্রস্তুতি ও নিয়ত, অজুর শুরুর দোয়া ও সুন্নাত, ৭ ধাপে প্রাক্টিক্যাল অজু (ফরজ ও সুন্নাত আলাদা করে) এবং অজুর শেষের দোয়া অর্থসহ বিস্তারিত শেখান।"
    ),
    IslamicModuleGuideChip(
      moduleNumber = 2,
      targetSubSectionId = "beginner_four_rakat",
      badgeBn = "২. নতুনদের ৪ রাকাত ফরজ",
      badgeEn = "2. Beginner 4-Rakat",
      badgeAr = "٢. للمبتدئين ٤ ركعات",
      promptBn = "নতুনদের জন্য ৪ রাকাত ফরজ নামাজের প্রতিটি রাকাত ধাপে ধাপে বলুন এবং এখনো সব সূরা মুখস্থ না থাকলে কী সহজ বিকল্প পড়ব?"
    ),
    IslamicModuleGuideChip(
      moduleNumber = 3,
      targetSubSectionId = "mode_congregation",
      badgeBn = "৩. জামাত ও ইমামতি",
      badgeEn = "3. Congregation & Imamat",
      badgeAr = "٣. الجماعة والإمامة",
      promptBn = "একাকী নামাজ, জামাতে ইমামের পেছনে মাসবুক হওয়ার নিয়ম এবং ইমামতির মূল নিয়মাবলি হানাফি ফিকহ অনুযায়ী বোঝান।"
    ),
    IslamicModuleGuideChip(
      moduleNumber = 4,
      targetSubSectionId = "type_tahajjud",
      badgeBn = "৪. ফরজ, নফল ও তাহাজ্জুদ",
      badgeEn = "4. Types & Tahajjud",
      badgeAr = "٤. الأنواع والتهجد",
      promptBn = "ফরজ, সুন্নত, বিতর (ওয়াজিব), নফল এবং আলাদাভাবে তাহাজ্জুদ নামাজের সময় ও পড়ার নিয়ম দোয়াসহ বুঝিয়ে দিন।"
    ),
    IslamicModuleGuideChip(
      moduleNumber = 5,
      targetSubSectionId = "special_eid",
      badgeBn = "৫. ঈদ ও বিশেষ নামাজ",
      badgeEn = "5. Eid & Special Prayers",
      badgeAr = "٥. العيد والصلوات الخاصة",
      promptBn = "ঈদের নামাজের ৬ তাকবীরের নিয়ম, জানাজার ৪ তাকবীর এবং তারাবীহ, ইস্তেখারা ও সালাতুত তাসবীহের সংক্ষিপ্ত নিয়ম বলুন।"
    ),
    IslamicModuleGuideChip(
      moduleNumber = 6,
      targetSubSectionId = "pillars_farz",
      badgeBn = "৬. ১৪ ফরজ ও সাহু সিজদা",
      badgeEn = "6. 14 Farz & Sahw",
      badgeAr = "٦. الفرائض وسجود السهو",
      promptBn = "নামাজের বাইরের ৭ ফরজ (আহকাম), ভেতরের ৭ ফরজ (আরকান), প্রধান ওয়াজিবসমূহ এবং ভুল হলে সাহু সিজদা দেওয়ার নিয়ম বলুন।"
    ),
    IslamicModuleGuideChip(
      moduleNumber = 7,
      targetSubSectionId = "pillars_invalidators",
      badgeBn = "৭. নামাজ ভঙ্গের কারণ",
      badgeEn = "7. Salah Invalidators",
      badgeAr = "٧. مبطلات الصلاة",
      promptBn = "কী কী কারণে নামাজ ভেঙে যায় (নামাজ ভঙ্গের কারণসমূহ) এবং নামাজ ভেঙে গেলে করণীয় কী?"
    )
  )

  /**
   * Infers which of the 7 app modules relates most closely to a prompt or response
   * so users get a handy one-tap module navigation pill below the answer.
   */
  fun detectRelatedModuleSubSectionId(text: String): String? {
    val lower = text.lowercase()
    return when {
      lower.contains("ঈদ") || lower.contains("eid") -> "special_eid"
      lower.contains("জানাজা") || lower.contains("janaza") -> "special_janaza"
      lower.contains("তারাবীহ") || lower.contains("ইস্তেখারা") || lower.contains("তাসবীহ") -> "special_other"
      lower.contains("ভঙ্গের") || lower.contains("ভেঙে") || lower.contains("invalidat") || lower.contains("মুফসিদ") -> "pillars_invalidators"
      lower.contains("সাহু সিজদা") || lower.contains("ওয়াজিব") || lower.contains("ওয়াজিব") || lower.contains("sahw") -> "pillars_wajib"
      lower.contains("১৪ ফরজ") || lower.contains("আহকাম") || lower.contains("আরকান") -> "pillars_farz"
      lower.contains("অজু") || lower.contains("ওযু") || lower.contains("পবিত্রতা") || lower.contains("wudu") || lower.contains("wudhu") || lower.contains("তায়াম্মুম") || lower.contains("গোসল") -> "pobitrota_wudhu"
      lower.contains("তাহাজ্জুদ") || lower.contains("tahajjud") -> "type_tahajjud"
      lower.contains("বিতর") || lower.contains("কুনূত") || lower.contains("witr") -> "type_witr"
      lower.contains("নফল") || lower.contains("ইশরাক") || lower.contains("চাশত") -> "type_nafl"
      lower.contains("জামাত") || lower.contains("মাসবুক") || lower.contains("masb") -> "mode_congregation"
      lower.contains("ইমামতি") || lower.contains("imamat") -> "mode_imamat"
      lower.contains("একাকী") || lower.contains("মুনফারিদ") -> "mode_alone"
      lower.contains("৪ রাকাত") || lower.contains("নতুন") || lower.contains("বিকল্প") -> "beginner_four_rakat"
      lower.contains("রুকু") || lower.contains("সিজদা") || lower.contains("বৈঠক") -> "beginner_essentials"
      else -> null
    }
  }
}
