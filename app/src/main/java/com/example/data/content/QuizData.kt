package com.example.data.content

import com.example.domain.model.AgeGroup
import com.example.domain.model.QuizOption
import com.example.domain.model.QuizQuestionItem
import com.example.domain.model.QuizQuestionType

object QuizData {

    val allQuestions: List<QuizQuestionItem> = listOf(
        // Age 2-3 (Beginner)
        QuizQuestionItem(
            id = "q_1",
            type = QuizQuestionType.LETTER_RECOGNITION,
            difficulty = AgeGroup.AGE_2_3,
            promptBn = "বাংলা স্বরবর্ণের প্রথম অক্ষর কোনটি?",
            promptEn = "Which is the first Bengali vowel?",
            audioCueText = "বাংলা স্বরবর্ণের প্রথম অক্ষর কোনটি?",
            options = listOf(
                QuizOption("a", "অ", "Ô"),
                QuizOption("b", "আ", "Aa"),
                QuizOption("c", "ক", "Kô"),
                QuizOption("d", "ম", "Mô")
            ),
            correctOptionId = "a",
            explanationBn = "সঠিক! 'অ' হলো বাংলা স্বরবর্ণের প্রথম বর্ণ — অ-তে অর্জুন।"
        ),
        QuizQuestionItem(
            id = "q_2",
            type = QuizQuestionType.IMAGE_SELECTION,
            difficulty = AgeGroup.AGE_2_3,
            promptBn = "কোন ছবিটি 'আম' (Mango) বোঝায়?",
            promptEn = "Which picture shows Mango (আম)?",
            audioCueText = "কোন ছবিটি আম বোঝায়?",
            options = listOf(
                QuizOption("a", "চাঁদ", "Moon", "moon"),
                QuizOption("b", "আম", "Mango", "mango"),
                QuizOption("c", "মাছ", "Fish", "fish"),
                QuizOption("d", "ছাতা", "Umbrella", "umbrella")
            ),
            correctOptionId = "b",
            explanationBn = "দারুণ! আ-তে পাকা আম, গ্রীষ্মের মিষ্টি ফল।"
        ),
        QuizQuestionItem(
            id = "q_3",
            type = QuizQuestionType.NUMBER_RECOGNITION,
            difficulty = AgeGroup.AGE_2_3,
            promptBn = "'পাঁচ' (Five) সংখ্যাটি কোনটি?",
            promptEn = "Which number is Five (পাঁচ)?",
            audioCueText = "পাঁচ সংখ্যাটি কোনটি?",
            options = listOf(
                QuizOption("a", "২", "2"),
                QuizOption("b", "৪", "4"),
                QuizOption("c", "৫", "5"),
                QuizOption("d", "৮", "8")
            ),
            correctOptionId = "c",
            explanationBn = "চমৎকার! ৫ হলো পাঁচ (Five)।"
        ),
        QuizQuestionItem(
            id = "q_4",
            type = QuizQuestionType.AUDIO_IDENTIFICATION,
            difficulty = AgeGroup.AGE_2_3,
            promptBn = "শব্দটি শোনো এবং সঠিক ইংরেজি অক্ষর বেছে নাও:",
            promptEn = "Listen and pick the matching English letter:",
            audioCueText = "K is for Krishna",
            audioIsEnglish = true,
            options = listOf(
                QuizOption("a", "A", "a"),
                QuizOption("b", "K", "k"),
                QuizOption("c", "R", "r"),
                QuizOption("d", "S", "s")
            ),
            correctOptionId = "b",
            explanationBn = "খুব ভালো! K is for Krishna (কৃষ্ণ)।"
        ),

        // Age 4-5 (Intermediate)
        QuizQuestionItem(
            id = "q_5",
            type = QuizQuestionType.WORD_MATCHING,
            difficulty = AgeGroup.AGE_4_5,
            promptBn = "'ক' দিয়ে কোন নাম বা শব্দটি শুরু হয়?",
            promptEn = "Which word starts with ক?",
            audioCueText = "ক দিয়ে কোন শব্দটি শুরু হয়?",
            options = listOf(
                QuizOption("a", "রাম", "Rama"),
                QuizOption("b", "কৃষ্ণ", "Krishna"),
                QuizOption("c", "লক্ষ্মী", "Lakshmi"),
                QuizOption("d", "হনুমান", "Hanuman")
            ),
            correctOptionId = "b",
            explanationBn = "সঠিক উত্তর! ক-তে কৃষ্ণ।"
        ),
        QuizQuestionItem(
            id = "q_6",
            type = QuizQuestionType.MULTIPLE_CHOICE,
            difficulty = AgeGroup.AGE_4_5,
            promptBn = "২টি আপেল আর ১টি আপেল একসাথে কয়টি হয়?",
            promptEn = "What is 2 apples + 1 apple?",
            audioCueText = "দুই আর এক যোগ করলে কত হয়?",
            options = listOf(
                QuizOption("a", "২টি", "2"),
                QuizOption("b", "৩টি", "3"),
                QuizOption("c", "৪টি", "4"),
                QuizOption("d", "৫টি", "5")
            ),
            correctOptionId = "b",
            explanationBn = "একদম ঠিক! ২ + ১ = ৩ (তিনটি আপেল)।"
        ),
        QuizQuestionItem(
            id = "q_7",
            type = QuizQuestionType.STORY_COMPREHENSION,
            difficulty = AgeGroup.AGE_4_5,
            promptBn = "তৃষ্ণার্ত কাক কলসির জল ওপরে তোলার জন্য কী ফেলেছিল?",
            promptEn = "What did the thirsty crow drop into the pot?",
            audioCueText = "তৃষ্ণার্ত কাক কলসির ভেতর কী ফেলেছিল?",
            options = listOf(
                QuizOption("a", "পাতা", "Leaves"),
                QuizOption("b", "নুড়ি পাথর", "Pebbles"),
                QuizOption("c", "কাঠি", "Sticks"),
                QuizOption("d", "ফুল", "Flowers")
            ),
            correctOptionId = "b",
            explanationBn = "শাবাশ! বুদ্ধিমান কাক ছোট নুড়ি পাথর ফেলে জল ওপরে তুলেছিল।"
        ),
        QuizQuestionItem(
            id = "q_8",
            type = QuizQuestionType.LETTER_RECOGNITION,
            difficulty = AgeGroup.AGE_4_5,
            promptBn = "'V' অক্ষরটি কোন ঋষির নামের প্রথম অক্ষর?",
            promptEn = "Which sage's name starts with V?",
            audioCueText = "Valmiki",
            audioIsEnglish = true,
            options = listOf(
                QuizOption("a", "Valmiki (বাল্মীকি)", "Valmiki"),
                QuizOption("b", "Arjuna (অর্জুন)", "Arjuna"),
                QuizOption("c", "Bharata (ভরত)", "Bharata"),
                QuizOption("d", "Narada (নারদ)", "Narada")
            ),
            correctOptionId = "a",
            explanationBn = "সঠিক! V-তে Valmiki (ঋষি বাল্মীকি)।"
        ),

        // Age 6-8 (Advanced)
        QuizQuestionItem(
            id = "q_9",
            type = QuizQuestionType.MULTIPLE_CHOICE,
            difficulty = AgeGroup.AGE_6_8,
            promptBn = "'শিক্ষা' শব্দে থাকা 'ক্ষ' যুক্তবর্ণটি কোন দুটি বর্ণ মিলে তৈরি?",
            promptEn = "Which two letters form the conjunct ক্ষ?",
            audioCueText = "ক্ষ যুক্তবর্ণটি কোন দুটি বর্ণ মিলে তৈরি?",
            options = listOf(
                QuizOption("a", "ক + ষ", "Kô + Shô"),
                QuizOption("b", "জ + ঞ", "Jô + Nyô"),
                QuizOption("c", "ন + ত", "Nô + Tô"),
                QuizOption("d", "স + ত", "Sô + Tô")
            ),
            correctOptionId = "a",
            explanationBn = "অসাধারণ! ক এবং ষ মিলে তৈরি হয় যুক্তবর্ণ 'ক্ষ'।"
        ),
        QuizQuestionItem(
            id = "q_10",
            type = QuizQuestionType.STORY_COMPREHENSION,
            difficulty = AgeGroup.AGE_6_8,
            promptBn = "গুরু দ্রোণাচার্যের পরীক্ষায় অর্জুন গাছের ডালে কেবল কী দেখেছিলেন?",
            promptEn = "What did Arjuna focus on during Drona's test?",
            audioCueText = "অর্জুন শুধু কী দেখতে পাচ্ছিলেন?",
            options = listOf(
                QuizOption("a", "সবুজ পাতা", "Green leaves"),
                QuizOption("b", "পাখির চোখ", "The bird's eye"),
                QuizOption("c", "নীল আকাশ", "Blue sky"),
                QuizOption("d", "গাছের ডাল", "Tree branch")
            ),
            correctOptionId = "b",
            explanationBn = "চমৎকার! একাগ্র মনোযোগের কারণে অর্জুন কেবল পাখির চোখই দেখতে পেয়েছিলেন।"
        ),
        QuizQuestionItem(
            id = "q_11",
            type = QuizQuestionType.NUMBER_RECOGNITION,
            difficulty = AgeGroup.AGE_6_8,
            promptBn = "বাংলা '২৫' সংখ্যাটির সঠিক বানান কোনটি?",
            promptEn = "How is ২৫ (25) spelled in Bengali?",
            audioCueText = "পঁচিশ সংখ্যাটি কোনটি?",
            options = listOf(
                QuizOption("a", "একুশ", "21"),
                QuizOption("b", "পঁচিশ", "25"),
                QuizOption("c", "পঁয়ত্রিশ", "35"),
                QuizOption("d", "পঞ্চাশ", "50")
            ),
            correctOptionId = "b",
            explanationBn = "সঠিক! ২৫ = পঁচিশ (Twenty-five)।"
        ),
        QuizQuestionItem(
            id = "q_12",
            type = QuizQuestionType.MULTIPLE_CHOICE,
            difficulty = AgeGroup.AGE_6_8,
            promptBn = "৭টি তারা থেকে ৩টি তারা সরে গেলে কয়টি তারা থাকে? (৭ - ৩ = ?)",
            promptEn = "What is 7 - 3?",
            audioCueText = "সাত থেকে তিন বাদ দিলে কত হয়?",
            options = listOf(
                QuizOption("a", "৩টি", "3"),
                QuizOption("b", "৪টি", "4"),
                QuizOption("c", "৫টি", "5"),
                QuizOption("d", "১০টি", "10")
            ),
            correctOptionId = "b",
            explanationBn = "দারুণ হিসাব! ৭ - ৩ = ৪ (চারটি)।"
        )
    )

    fun questionsForAge(ageGroup: AgeGroup): List<QuizQuestionItem> {
        return when (ageGroup) {
            AgeGroup.AGE_2_3 -> allQuestions.filter { it.difficulty == AgeGroup.AGE_2_3 } + allQuestions.filter { it.difficulty == AgeGroup.AGE_4_5 }.take(2)
            AgeGroup.AGE_4_5 -> allQuestions.filter { it.difficulty == AgeGroup.AGE_4_5 } + allQuestions.filter { it.difficulty == AgeGroup.AGE_2_3 }.take(2)
            AgeGroup.AGE_6_8 -> allQuestions.filter { it.difficulty == AgeGroup.AGE_6_8 } + allQuestions.filter { it.difficulty == AgeGroup.AGE_4_5 }.take(2)
        }
    }
}
