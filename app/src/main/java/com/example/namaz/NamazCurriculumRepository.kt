package com.example.namaz

object NamazCurriculumRepository {
  val categories: List<NamazCategory> = listOf(
    NamazPobitrotaData.category1Pobitrota,
    NamazEssentialsData.category2Beginner,
    NamazEssentialsData.category3Modes,
    NamazTypesAndSpecialData.category4CategoriesOfSalah,
    NamazTypesAndSpecialData.category5SpecialPrayers,
    NamazEssentialsData.category6FarzWajib,
    NamazEssentialsData.category7Invalidators
  )

  fun findCategory(moduleOrCategoryId: String): NamazCategory? {
    val normalizedId = when (moduleOrCategoryId) {
      "mod_01" -> "cat_pobitrota"
      "mod_02" -> "cat_beginner"
      "mod_03" -> "cat_modes"
      "mod_04" -> "cat_categories"
      "mod_05" -> "cat_special"
      "mod_06" -> "cat_farz_wajib"
      "mod_07" -> "cat_invalidators"
      else -> moduleOrCategoryId
    }
    return categories.firstOrNull { it.id == normalizedId }
  }

  fun findCategoryBySubSection(subSectionId: String): NamazCategory? =
    categories.firstOrNull { cat -> cat.subSections.any { it.id == subSectionId } }

  fun findSubSection(subSectionId: String): NamazSubSection? =
    categories.asSequence().flatMap { it.subSections.asSequence() }.firstOrNull { it.id == subSectionId }
}
