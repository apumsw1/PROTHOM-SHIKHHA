package com.example.domain.model

enum class ElementType {
    HEADING,
    LETTER,
    WORD,
    SENTENCE,
    POEM_LINE,
    CAPTION,
    DECORATIVE_METADATA
}

data class LearningElement(
    val id: String,
    val pageId: String,
    val bengaliText: String?,
    val englishText: String?,
    val elementType: ElementType,
    val pronunciationMetadata: String,
    val audioAssetId: String,
    val imageKey: String? = null,
    val readingOrder: Int,
    val isEnglishPrimary: Boolean = false
) {
    val isReadable: Boolean
        get() = elementType != ElementType.DECORATIVE_METADATA

    fun speakableText(preferEnglish: Boolean = isEnglishPrimary): String {
        return when {
            preferEnglish && !englishText.isNullOrBlank() -> englishText
            !bengaliText.isNullOrBlank() -> bengaliText
            !englishText.isNullOrBlank() -> englishText
            else -> ""
        }
    }
}

data class LearningPage(
    val id: String,
    val chapterId: String,
    val pageNumber: Int,
    val titleBn: String,
    val titleEn: String,
    val illustrationKey: String,
    val drawableCoverResName: String? = null,
    val elements: List<LearningElement>
) {
    val readableElementsInOrder: List<LearningElement>
        get() = elements.filter { it.isReadable }.sortedBy { it.readingOrder }
}

data class LearningChapter(
    val id: String,
    val bookId: String,
    val chapterNumber: Int,
    val titleBn: String,
    val titleEn: String,
    val pages: List<LearningPage>
)

data class LearningBook(
    val id: String,
    val packId: String,
    val titleBn: String,
    val titleEn: String,
    val subtitleBn: String,
    val recommendedAge: AgeGroup,
    val coverKey: String,
    val coverResName: String? = null,
    val chapters: List<LearningChapter>,
    val estimatedSizeMb: Float
) {
    val totalPages: Int
        get() = chapters.sumOf { it.pages.size }
}
