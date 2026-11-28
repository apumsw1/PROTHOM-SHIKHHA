package com.example.domain.model

import androidx.compose.ui.graphics.Color

enum class AgeGroup(
    val id: String,
    val bengaliLabel: String,
    val englishLabel: String,
    val descriptionBn: String
) {
    AGE_2_3("2-3", "২–৩ বছর", "2–3 years", "বড় ছবি, সহজ শব্দ ও মজার ধ্বনি"),
    AGE_4_5("4-5", "৪–৫ বছর", "4–5 years", "বর্ণ, সংখ্যা, ছড়া ও সহজ গণনা"),
    AGE_6_8("6-8", "৬–৮ বছর", "6–8 years", "যুক্তবর্ণ, গল্প, গণিত ও চ্যালেঞ্জ কুইজ");

    companion object {
        fun fromId(id: String): AgeGroup = entries.find { it.id == id } ?: AGE_4_5
    }
}

enum class LearningLanguage(
    val id: String,
    val labelBn: String,
    val labelEn: String
) {
    BENGALI("bn", "বাংলা", "Bengali"),
    ENGLISH("en", "English", "English"),
    BILINGUAL("both", "বাংলা + English", "Bilingual");

    fun showBengali(): Boolean = this == BENGALI || this == BILINGUAL
    fun showEnglish(): Boolean = this == ENGLISH || this == BILINGUAL

    companion object {
        fun fromId(id: String): LearningLanguage = entries.find { it.id == id } ?: BILINGUAL
    }
}

enum class BengaliSection(val titleBn: String, val titleEn: String) {
    VOWELS("স্বরবর্ণ", "Vowels"),
    CONSONANTS("ব্যঞ্জনবর্ণ", "Consonants"),
    EXTRA_SIGNS("অতিরিক্ত চিহ্ন", "Additional Signs"),
    VOWEL_SIGNS("কার-চিহ্ন", "Vowel Signs"),
    PHONETIC_COMBOS("ফলা ও যুক্তবর্ণ", "Combos & Conjuncts")
}

data class BengaliLetterItem(
    val id: String,
    val character: String,
    val pronunciationBn: String,
    val phoneticsEn: String,
    val exampleWordBn: String,
    val exampleMeaningEn: String,
    val explanationBn: String,
    val section: BengaliSection,
    val visualKey: String,
    val audioId: String
)

data class EnglishLetterItem(
    val id: String,
    val capital: String,
    val small: String,
    val pronunciationEn: String,
    val pronunciationBn: String,
    val exampleWordEn: String,
    val exampleWordBn: String,
    val explanationBn: String,
    val visualKey: String,
    val audioEnId: String,
    val audioBnId: String
)

data class NumberItem(
    val value: Int,
    val bengaliDigits: String,
    val bengaliName: String,
    val englishName: String,
    val countingObjectBn: String,
    val countingObjectEn: String,
    val visualKey: String
)

enum class WorldCategory(
    val id: String,
    val titleBn: String,
    val titleEn: String
) {
    COLORS("colors", "রং", "Colors"),
    SHAPES("shapes", "আকৃতি", "Shapes"),
    FRUITS("fruits", "ফল", "Fruits"),
    FLOWERS("flowers", "ফুল", "Flowers"),
    VEGETABLES("vegetables", "সবজি", "Vegetables"),
    ANIMALS("animals", "প্রাণী", "Animals"),
    BIRDS("birds", "পাখি", "Birds"),
    INSECTS("insects", "পোকামাকড়", "Insects"),
    VEHICLES("vehicles", "যানবাহন", "Vehicles"),
    HOUSEHOLD("household", "ঘরের জিনিস", "Household"),
    BODY_PARTS("body", "শরীরের অঙ্গ", "Body Parts"),
    NATURE_WEATHER("nature", "প্রকৃতি ও আবহাওয়া", "Nature & Weather")
}

data class WorldItem(
    val id: String,
    val category: WorldCategory,
    val nameBn: String,
    val nameEn: String,
    val explanationBn: String,
    val visualKey: String,
    val colorValue: Color? = null
)

enum class StoryCollectionType(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val subtitleBn: String
) {
    RAMAYANA("ramayana", "রামায়ণ", "Ramayana", "সত্য, ভক্তি ও আদর্শের গল্প"),
    MAHABHARATA("mahabharata", "মহাভারত", "Mahabharata", "বীরত্ব, মৈত্রী ও জ্ঞানের গল্প"),
    BHAGAVAD_GITA("gita", "ভগবদ্গীতা", "Bhagavad Gita", "শ্রীকৃষ্ণের সহজ ও শান্তির উপদেশ"),
    VEDAS_UPANISHADS("vedas", "বেদ ও উপনিষদ পরিচিতি", "Vedas & Upanishads", "প্রাচীন জ্ঞান ও প্রকৃতি-প্রেম"),
    PURANAS_CHARACTERS("puranas", "পুরাণ ও চরিত্র পরিচিতি", "Puranas & Characters", "দেব-দেবী, ঋষি ও মহাকাব্যের চরিত্র"),
    MORAL_STORIES("moral", "নীতিগল্প", "Moral Stories", "ছোটদের বুদ্ধি ও ভালো অভ্যাসের গল্প")
}

data class CulturalStory(
    val id: String,
    val collection: StoryCollectionType,
    val titleBn: String,
    val titleEn: String,
    val sourceNoteBn: String,
    val characterNameBn: String,
    val introBn: String,
    val storyParagraphsBn: List<String>,
    val moralLessonBn: String,
    val visualKey: String,
    val minAge: AgeGroup = AgeGroup.AGE_2_3
)

enum class PoemCategory(val titleBn: String, val titleEn: String) {
    BENGALI_CLASSICS("ছোটদের ছড়া", "Bengali Classics"),
    EDUCATIONAL("শিক্ষামূলক ছড়া", "Educational Rhymes"),
    ENGLISH_RHYMES("English Rhymes", "English Nursery Rhymes")
}

data class PoemLine(
    val id: String,
    val text: String,
    val meaningBn: String,
    val meaningEn: String,
    val isEnglish: Boolean = false
)

data class PoemItem(
    val id: String,
    val category: PoemCategory,
    val titleBn: String,
    val titleEn: String,
    val authorOrSource: String,
    val lines: List<PoemLine>,
    val visualKey: String
)

enum class QuizQuestionType {
    MULTIPLE_CHOICE,
    IMAGE_SELECTION,
    AUDIO_IDENTIFICATION,
    LETTER_RECOGNITION,
    NUMBER_RECOGNITION,
    WORD_MATCHING,
    STORY_COMPREHENSION
}

data class QuizOption(
    val id: String,
    val labelBn: String,
    val labelEn: String,
    val visualKey: String? = null
)

data class QuizQuestionItem(
    val id: String,
    val type: QuizQuestionType,
    val difficulty: AgeGroup,
    val promptBn: String,
    val promptEn: String,
    val audioCueText: String? = null,
    val audioIsEnglish: Boolean = false,
    val options: List<QuizOption>,
    val correctOptionId: String,
    val explanationBn: String
)

enum class GameId(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val descriptionBn: String
) {
    BENGALI_LETTER_MATCH("bn_match", "বাংলা বর্ণ মিলানো", "Bengali Letter Match", "সঠিক বাংলা বর্ণের সাথে ছবি ও শব্দ মেলাও"),
    ENGLISH_LETTER_MATCH("en_match", "ইংরেজি বর্ণ মিলানো", "English Letter Match", "বড় ও ছোট হাতের বর্ণ মেলাও"),
    PICTURE_WORD_MATCH("pic_word", "ছবি ও শব্দ মিলানো", "Picture-to-Word Match", "ছবি দেখে সঠিক শব্দ বেছে নাও"),
    NUMBER_MATCH("num_match", "সংখ্যা মিলানো", "Number Match", "বাংলা সংখ্যা ও ইংরেজি সংখ্যা মেলাও"),
    COUNT_OBJECTS("count_obj", "গুনে বলো", "Count the Objects", "ছবির জিনিস গুনে সঠিক সংখ্যা বেছে নাও"),
    MEMORY_CARDS("memory", "স্মৃতির খেলা", "Memory Cards", "জোড়া কার্ড খুঁজে বের করো"),
    ALPHABET_TRACING("trace_alpha", "বর্ণ লেখা (হাতেখড়ি)", "Alphabet Tracing", "দাগের ওপর হাত বুলিয়ে বর্ণ লেখো"),
    NUMBER_TRACING("trace_num", "সংখ্যা লেখা", "Number Tracing", "দাগের ওপর হাত বুলিয়ে সংখ্যা লেখো"),
    PICTURE_JIGSAW("jigsaw", "ছবির ধাঁধা", "Picture Jigsaw", "টুকরো সাজিয়ে সম্পূর্ণ ছবি তৈরি করো"),
    LISTEN_SELECT("listen_select", "শোনো ও খুঁজে নাও", "Listen & Select", "উচ্চারণ শুনে সঠিক উত্তর বেছে নাও"),
    FIND_LETTER("find_letter", "সঠিক বর্ণ খোঁজো", "Find the Letter", "বর্ণের ভিড়ে লুকানো বর্ণটি খুঁজে বের করো"),
    STORY_QUIZ_GAME("story_game", "গল্পের খেলা", "Story Quiz Adventure", "গল্প ও চরিত্রের মজার প্রশ্নের উত্তর দাও")
}

data class VideoLessonItem(
    val id: String,
    val packId: String,
    val categoryTitleBn: String,
    val titleBn: String,
    val titleEn: String,
    val descriptionBn: String,
    val durationSeconds: Int,
    val scenes: List<VideoSceneFrame>
)

data class VideoSceneFrame(
    val titleBn: String,
    val captionBn: String,
    val captionEn: String,
    val visualKey: String,
    val highlightSymbol: String,
    val narrationText: String,
    val isEnglish: Boolean = false
)
