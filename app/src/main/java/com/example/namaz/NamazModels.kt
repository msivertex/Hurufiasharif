package com.example.namaz

/**
 * Strongly-typed trilingual string holder supporting English (EN), Bengali (BN), and Arabic (AR).
 */
data class NamazLocalizedText(
  val en: String,
  val bn: String,
  val ar: String
) {
  fun get(lang: String): String = when (lang) {
    "EN" -> en
    "AR" -> ar
    else -> bn
  }
}

/**
 * Authentic Arabic phrase/dua card with Bengali pronunciation (বাংলা উচ্চারণ)
 * and Bengali translation (বাংলা অর্থ), plus localized English/Arabic explanations.
 */
data class NamazArabicBlock(
  val label: NamazLocalizedText,
  val arabicText: String,
  val pronunciationBn: String,
  val meaningBn: String,
  val meaningEn: String,
  val meaningAr: String
)

/**
 * Structured rule, step, or guideline entry inside a Namaz sub-section.
 */
data class NamazRulePoint(
  val title: NamazLocalizedText,
  val detail: NamazLocalizedText,
  val isHighlight: Boolean = false,
  val badge: NamazLocalizedText? = null
)

/**
 * Individual selectable sub-section within a Namaz category.
 */
data class NamazSubSection(
  val id: String,
  val categoryId: String,
  val title: NamazLocalizedText,
  val subtitle: NamazLocalizedText,
  val iconEmoji: String,
  val badge: NamazLocalizedText? = null,
  val isFeatured: Boolean = false,
  val showStepByStepLink: Boolean = false,
  val showRakatTableLink: Boolean = false,
  val summary: NamazLocalizedText,
  val rulePoints: List<NamazRulePoint>,
  val arabicBlocks: List<NamazArabicBlock>
)

/**
 * Top-level Namaz category displayed as a scrollable Category Card in the Namaz hub.
 */
data class NamazCategory(
  val id: String,
  val numberBadge: String,
  val title: NamazLocalizedText,
  val subtitle: NamazLocalizedText,
  val iconEmoji: String,
  val accentColorHex: Long,
  val subSections: List<NamazSubSection>
)
