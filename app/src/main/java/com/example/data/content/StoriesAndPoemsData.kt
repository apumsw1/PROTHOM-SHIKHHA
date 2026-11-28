package com.example.data.content

import com.example.domain.model.AgeGroup
import com.example.domain.model.CulturalStory
import com.example.domain.model.PoemCategory
import com.example.domain.model.PoemItem
import com.example.domain.model.PoemLine
import com.example.domain.model.StoryCollectionType

object StoriesAndPoemsData {

    val stories: List<CulturalStory> = listOf(
        // Ramayana
        CulturalStory(
            id = "st_rama",
            collection = StoryCollectionType.RAMAYANA,
            titleBn = "শ্রীराम ও সত্যের পথ",
            titleEn = "Rama & The Path of Truth",
            sourceNoteBn = "ঐতিহ্যবাহী মহাকাব্য রামায়ণ অবলম্বনে শিশুতোষ রূপান্তর",
            characterNameBn = "রাম, সীতা, লক্ষ্মণ ও ভরত",
            introBn = "অযোধ্যার রাজকুমার রাম ছিলেন অত্যন্ত শান্ত, সত্যবাদী ও সবার প্রতি স্নেহশীল।",
            storyParagraphsBn = listOf(
                "রাজকুমার রাম, তাঁর সহধর্মিণী সীতা এবং স্নেহের ভাই লক্ষ্মণ ও ভরত পরস্পরকে খুব ভালোবাসতেন।",
                "বাবা দশরথের কথা রাখতে রাম হাসিমুখে বনে যেতে রাজি হয়েছিলেন, আর লক্ষ্মণ ও সীতা তাঁর সঙ্গী হয়েছিলেন।",
                "ছোট ভাই ভরত রামের প্রতি শ্রদ্ধা জানিয়ে তাঁর পাদুকা সিংহাসনে রেখে প্রজাদের সেবা করেছিলেন।"
            ),
            moralLessonBn = "সত্য কথা বলা, বাবা-মাকে সম্মান করা এবং ভাই-বোনদের ভালোবাসা আমাদের সবচেয়ে বড় গুণ।",
            visualKey = "bow_arrow",
            minAge = AgeGroup.AGE_2_3
        ),
        CulturalStory(
            id = "st_hanuman",
            collection = StoryCollectionType.RAMAYANA,
            titleBn = "সাহসী ও জ্ঞানী হনুমান",
            titleEn = "Brave & Wise Hanuman",
            sourceNoteBn = "রামায়ণ অবলম্বনে শিশুতোষ গল্প",
            characterNameBn = "হনুমান",
            introBn = "হনুমান ছিলেন অসম্ভব সাহসী, বিনয়ী এবং বিপদের সময় বন্ধুর পাশে দাঁড়ানো একজন বিশ্বস্ত বীর।",
            storyParagraphsBn = listOf(
                "বিশাল সাগর পেরিয়ে লঙ্কায় গিয়ে সীতাকে খুঁজে বের করেছিলেন হনুমান।",
                "লক্ষ্মণ যখন অসুস্থ হয়ে পড়েন, তখন হনুমান হিমালয় থেকে ঔষধি গাছ নিয়ে এসে বন্ধুর জীবন বাঁচান।",
                "এত শক্তি থাকা সত্ত্বেও হনুমান কখনো অহংকার করতেন না, সবসময় মিষ্টি ও বিনয়ী ভাষায় কথা বলতেন।"
            ),
            moralLessonBn = "শক্তি ও বুদ্ধি সবসময় মানুষের উপকার ও বন্ধুকে সাহায্য করার কাজে ব্যবহার করা উচিত।",
            visualKey = "mountain",
            minAge = AgeGroup.AGE_2_3
        ),
        CulturalStory(
            id = "st_valmiki",
            collection = StoryCollectionType.RAMAYANA,
            titleBn = "আদিকবি ঋষি বাল্মীকি",
            titleEn = "Sage Valmiki",
            sourceNoteBn = "সাহিত্যিক ঐতিহ্য — রামায়ণ রচয়িতা পরিচিতি",
            characterNameBn = "ঋষি বাল্মীকি",
            introBn = "ঋষি বাল্মীকি ছিলেন সংস্কৃত ভাষার আদিকবি, যিনি তমসা নদীর তীরে প্রকৃতির মাঝে বসে রামায়ণ রচনা করেন।",
            storyParagraphsBn = listOf(
                "বনের পশুপাখির প্রতি ভালোবাসা আর করুণা থেকেই তাঁর মুখ থেকে প্রথম ছন্দময় শ্লোক বেরিয়ে আসে।",
                "বাল্মীকির আশ্রমে লব ও কুশ পড়াশোনা, গান এবং সুন্দর আদবকেতা শিখেছিলেন।"
            ),
            moralLessonBn = "দয়া, করুণা ও প্রকৃতির প্রতি ভালোবাসা আমাদের মনকে সুন্দর ও সৃজনশীল করে তোলে।",
            visualKey = "sage",
            minAge = AgeGroup.AGE_4_5
        ),

        // Mahabharata
        CulturalStory(
            id = "st_arjuna",
            collection = StoryCollectionType.MAHABHARATA,
            titleBn = "অর্জুনের মনোযোগ ও পাখির চোখ",
            titleEn = "Arjuna's Focus",
            sourceNoteBn = "মহাকাব্য মহাভারত অবলম্বনে শিশুতোষ রূপান্তর",
            characterNameBn = "অর্জুন, যুধিষ্ঠির, ভীম, নকুল ও সহদেব",
            introBn = "পাঁচ ভাই পাণ্ডব ও দ্রৌপদী সত্য ও ন্যায়ের পথে একসাথে চলতেন। অর্জুন ছিলেন অসাধারণ মনোযোগী শিক্ষার্থী।",
            storyParagraphsBn = listOf(
                "একদিন গুরু দ্রোণাচার্য গাছের ডালে একটি কাঠের পাখি রেখে শিষ্যদের জিজ্ঞেস করলেন, তোমরা কী দেখতে পাচ্ছ?",
                "সবাই গাছ, পাতা ও আকাশের কথা বললেও অর্জুন বললেন, আমি শুধু পাখির চোখটাই দেখতে পাচ্ছি।",
                "এই গভীর মনোযোগের কারণেই অর্জুন সবার সেরা ধনুর্ধর হতে পেরেছিলেন।"
            ),
            moralLessonBn = "পড়াশোনা বা খেলায় পুরো মনোযোগ দিলে যেকোনো কঠিন কাজও সহজ হয়ে যায়।",
            visualKey = "bow_arrow",
            minAge = AgeGroup.AGE_2_3
        ),
        CulturalStory(
            id = "st_ekalavya",
            collection = StoryCollectionType.MAHABHARATA,
            titleBn = "একলব্যের নিষ্ঠা ও অধ্যবসায়",
            titleEn = "Ekalavya's Dedication",
            sourceNoteBn = "মহাভারত অবলম্বনে শিশুতোষ রূপান্তর",
            characterNameBn = "একলব্য",
            introBn = "একলব্য বনের মাঝে থেকেও নিজের পরিশ্রম আর একাগ্রতা দিয়ে অসাধারণ দক্ষতা অর্জন করেছিলেন।",
            storyParagraphsBn = listOf(
                "প্রতিদিন ভোরে উঠে তিনি নিয়মিত অনুশীলন করতেন এবং গুরুর প্রতি গভীর শ্রদ্ধা রাখতেন।",
                "তাঁর গল্প আমাদের শেখায় যে ইচ্ছাশক্তি ও নিয়মিত অভ্যাস থাকলে কেউ পিছিয়ে থাকে না।"
            ),
            moralLessonBn = "প্রতিদিন মন দিয়ে অনুশীলন করলে মানুষ নিজের প্রতিভাকে ফুটিয়ে তুলতে পারে।",
            visualKey = "star",
            minAge = AgeGroup.AGE_4_5
        ),
        CulturalStory(
            id = "st_vyasa_bhishma_karna",
            collection = StoryCollectionType.MAHABHARATA,
            titleBn = "ব্যাসদেব, ভীষ্ম, কর্ণ ও দ্রৌপদী",
            titleEn = "Great Figures of Mahabharata",
            sourceNoteBn = "মহাভারত ও সাহিত্যিক ঐতিহ্য পরিচিতি",
            characterNameBn = "ব্যাসদেব, ভীষ্ম, কর্ণ ও দ্রৌপদী",
            introBn = "মহর্ষি ব্যাসদেব মহাভারত রচনা করেছিলেন। ভীষ্ম ছিলেন প্রতিজ্ঞাপালক, কর্ণ ছিলেন দানবীর, আর দ্রৌপদী ছিলেন বুদ্ধিমতী ও তেজস্বী।",
            storyParagraphsBn = listOf(
                "মহাভারতের প্রতিটি চরিত্র আমাদের ভিন্ন ভিন্ন শিক্ষা দেয়—ভীষ্ম শেখান কথা রাখার মূল্য, কর্ণ শেখান উদারতা, আর যুধিষ্ঠির শেখান ধৈর্য।",
                "দ্রৌপদী কঠিন সময়েও সাহস ও বুদ্ধি দিয়ে পরিবারকে একসাথে রেখেছিলেন।"
            ),
            moralLessonBn = "উদারতা, সাহস, ধৈর্য এবং কথা রাখা—এই চারটি গুণ মানুষকে বড় করে।",
            visualKey = "book",
            minAge = AgeGroup.AGE_6_8
        ),

        // Bhagavad Gita
        CulturalStory(
            id = "st_gita_intro",
            collection = StoryCollectionType.BHAGAVAD_GITA,
            titleBn = "শ্রীকৃষ্ণ ও গীতার সহজ কথা",
            titleEn = "Simple Lessons from the Gita",
            sourceNoteBn = "ভগবদ্গীতার মূল ভাবের সরল বাংলা শিশুতোষ ব্যাখ্যা",
            characterNameBn = "শ্রীকৃষ্ণ",
            introBn = "ভগবদ্গীতায় শ্রীকৃষ্ণ বন্ধু অর্জুনকে ভয় কাটিয়ে মন দিয়ে নিজের ভালো কাজ করার উপদেশ দিয়েছিলেন।",
            storyParagraphsBn = listOf(
                "শ্রীকৃষ্ণ বলেছিলেন—কোনো ভালো কাজ করার সময় শুধু পুরস্কারের কথা ভেবো না, কাজটাই সবচেয়ে সুন্দরভাবে করো।",
                "সব জীবের প্রতি দয়া দেখাও, রাগ কোরো না, আর মনকে শান্ত রাখো।"
            ),
            moralLessonBn = "মন দিয়ে নিজের কর্তব্য পালন করা এবং সবার সাথে বন্ধুত্বপূর্ণ থাকা উচিত।",
            visualKey = "flute",
            minAge = AgeGroup.AGE_4_5
        ),

        // Vedas & Upanishads
        CulturalStory(
            id = "st_vedas_upanishad",
            collection = StoryCollectionType.VEDAS_UPANISHADS,
            titleBn = "বেদ ও উপনিষদের জ্ঞানের আলো",
            titleEn = "Light of Vedas & Upanishads",
            sourceNoteBn = "প্রাচীন ভারতীয় জ্ঞানগ্রন্থের সরল বাংলা পরিচিতি",
            characterNameBn = "ঋষি বশিষ্ঠ, বিশ্বামিত্র, নারদ ও অগস্ত্য",
            introBn = "বেদ ও উপনিষদ হলো প্রাচীন ভারতের জ্ঞানের ভাণ্ডার, যেখানে সূর্য, নদী, গাছ ও সত্যের বন্দনা করা হয়েছে।",
            storyParagraphsBn = listOf(
                "উপনিষদে বলা হয়েছে—সত্যং বদ, ধর্মং চর, অর্থাৎ সবসময় সত্য কথা বলো এবং ভালো কাজ করো। (সংস্কৃত ভাবের বাংলা অর্থ)",
                "ঋষি বশিষ্ঠ, বিশ্বামিত্র, নারদ ও অগস্ত্য প্রকৃতির মাঝে বসে শিষ্যদের প্রশ্ন করতে ও চিন্তা করতে শেখাতেন।"
            ),
            moralLessonBn = "প্রশ্ন করতে ভয় না পেয়ে জানার আগ্রহ রাখা এবং প্রকৃতিকে ভালোবাসা উচিত।",
            visualKey = "lamp",
            minAge = AgeGroup.AGE_6_8
        ),

        // Puranas & Cultural Characters
        CulturalStory(
            id = "st_saraswati_ganesha",
            collection = StoryCollectionType.PURANAS_CHARACTERS,
            titleBn = "সরস্বতী, লক্ষ্মী, গণেশ ও শিব-বিষ্ণু-দুর্গা",
            titleEn = "Cultural Icons & Symbols of Wisdom",
            sourceNoteBn = "পুরাণ ও বাঙালি সাংস্কৃতিক ঐতিহ্য পরিচিতি",
            characterNameBn = "সরস্বতী, গণেশ, লক্ষ্মী, শিব, বিষ্ণু, দুর্গা",
            introBn = "বাংলার সংস্কৃতিতে দেবী সরস্বতী বিদ্যা ও সুরের প্রতীক, গণেশ বুদ্ধির প্রতীক, লক্ষ্মী কল্যাণের, দুর্গা শক্তির এবং শিব ও বিষ্ণু শান্তি ও রক্ষার প্রতীক।",
            storyParagraphsBn = listOf(
                "ছোটদের হাতেখড়ি হয় বসন্ত পঞ্চমীতে দেবী সরস্বতীর উৎসবের দিন—সেদিন সবাই বই, খাতা ও সুরের যন্ত্রের প্রতি শ্রদ্ধা জানায়।",
                "গণেশের গল্প থেকে আমরা শিখি, মা-বাবাই আমাদের পৃথিবী—তাঁদের সম্মান করাই সবচেয়ে বড় বুদ্ধি।"
            ),
            moralLessonBn = "বিদ্যা, পরিচ্ছন্নতা, সাহস ও মা-বাবার প্রতি শ্রদ্ধা আমাদের জীবনকে আলোকিত করে।",
            visualKey = "flower",
            minAge = AgeGroup.AGE_2_3
        ),

        // Moral Stories
        CulturalStory(
            id = "st_thirsty_crow",
            collection = StoryCollectionType.MORAL_STORIES,
            titleBn = "তৃষ্ণার্ত কাক ও বুদ্ধির জয়",
            titleEn = "The Thirsty Crow",
            sourceNoteBn = "চিরায়ত লোকগল্প ও নীতিগল্প",
            characterNameBn = "বুদ্ধিমান কাক",
            introBn = "গ্রীষ্মের দুপুরে খুব তেষ্টা পেয়েছিল এক কালো কাকের। সে জল খুঁজতে খুঁজতে একটি কলসি দেখতে পেল।",
            storyParagraphsBn = listOf(
                "কলসির তলায় অল্প একটু জল ছিল, কাকের ঠোঁট সেখানে পৌঁছাচ্ছিল না। তবু সে হাল ছাড়ল না।",
                "কাকটি আশেপাশ থেকে ছোট ছোট নুড়ি পাথর এনে এক-একটি করে কলসিতে ফেলতে লাগল।",
                "ধীরে ধীরে জল ওপরে উঠে এল, আর কাকটি আনন্দে জল খেয়ে উড়ে গেল।"
            ),
            moralLessonBn = "বিপদে ভয় না পেয়ে বুদ্ধি খাটালে ও ধৈর্য ধরলে সমাধান অবশ্যই মেলে।",
            visualKey = "bird",
            minAge = AgeGroup.AGE_2_3
        ),
        CulturalStory(
            id = "st_hare_tortoise",
            collection = StoryCollectionType.MORAL_STORIES,
            titleBn = "খরগোশ ও কচ্ছপের দৌড়",
            titleEn = "The Hare and the Tortoise",
            sourceNoteBn = "চিরায়ত নীতিগল্প",
            characterNameBn = "ধীরস্থির কচ্ছপ",
            introBn = "এক অহংকারী খরগোশ ধীরগতির কচ্ছপকে নিয়ে হাসাহাসি করত। একদিন দুজনের দৌড় প্রতিযোগিতা হলো।",
            storyParagraphsBn = listOf(
                "খরগোশ দ্রুত ছুটে গিয়ে মাঝপথে অহংকার করে গাছের নিচে ঘুমিয়ে পড়ল।",
                "কিন্তু কচ্ছপ একটুও না থেমে ধীরে ধীরে এক পা এক পা করে এগিয়ে গিয়ে সবার আগে জিতে গেল!"
            ),
            moralLessonBn = "অহংকার না করে নিয়মিত ও স্থিরভাবে এগিয়ে গেলে সাফল্য নিশ্চিত।",
            visualKey = "rabbit",
            minAge = AgeGroup.AGE_2_3
        )
    )

    val poems: List<PoemItem> = listOf(
        PoemItem(
            id = "poem_chad_mama",
            category = PoemCategory.BENGALI_CLASSICS,
            titleBn = "আয় আয় চাঁদ মামা",
            titleEn = "Come Uncle Moon",
            authorOrSource = "প্রচলিত বাংলা লোকছড়া (Public Domain)",
            visualKey = "moon",
            lines = listOf(
                PoemLine("p1_l1", "আয় আয় চাঁদ মামা, টিপ দিয়ে যা,", "চাঁদ মামাকে কপালে আদরের টিপ দিতে ডাকা হচ্ছে।", "Come Uncle Moon, put a gentle mark on the forehead."),
                PoemLine("p1_l2", "চাঁদের কপালে চাঁদ টিপ দিয়ে যা।", "চাঁদের মতো সুন্দর আলোয় কপাল ভরে দাও।", "Moon, place a bright blessing on the moon-like brow."),
                PoemLine("p1_l3", "মাছ কাটলে মুড়ো দেবো,", "মাছ রান্না হলে তোমাকে আদর করে অংশ দেবো।", "We will share our best meal with you."),
                PoemLine("p1_l4", "ধান ভানলে কুঁড়ো দেবো,", "ধান ভাঙা হলে তোমার জন্য খাবারের ভাগ রাখবো।", "When we husk paddy, we will save treats for you."),
                PoemLine("p1_l5", "কালো গরুর দুধ দেবো,", "খাঁটি দুধ দেবো তোমার জন্য।", "We will offer fresh milk for you."),
                PoemLine("p1_l6", "দুধ খাবার বাটি দেবো,", "সুন্দর বাটিতে করে দুধ খেতে দেবো।", "We will bring a lovely bowl for the milk."),
                PoemLine("p1_l7", "চাঁদের কপালে চাঁদ টিপ দিয়ে যা।", "মিষ্টি চাঁদ মামা, স্নেহের টিপ দিয়ে যাও।", "Come Uncle Moon, bless us with a gentle touch.")
            )
        ),
        PoemItem(
            id = "poem_am_pata",
            category = PoemCategory.BENGALI_CLASSICS,
            titleBn = "আম পাতা জোড়া জোড়া",
            titleEn = "Mango Leaves in Pairs",
            authorOrSource = "প্রচলিত বাংলা লোকছড়া (Public Domain)",
            visualKey = "mango",
            lines = listOf(
                PoemLine("p2_l1", "আম পাতা জোড়া জোড়া,", "জোড়া জোড়া সবুজ আম পাতার মজার ছড়া।", "Pairs of fresh green mango leaves."),
                PoemLine("p2_l2", "মারবো চাবুক চড়বো ঘোড়া।", "ছোট্ট শিশু খেলার ঘোড়ায় চড়ার কল্পনা করছে।", "Playing happily on a pretend little pony."),
                PoemLine("p2_l3", "ওরে বুবু সরে দাঁড়া,", "বোনকে মজার খেলা দেখার জন্য একটু সরতে বলছে।", "Step aside gently, dear sister,"),
                PoemLine("p2_l4", "আসছে আমার পাগলা ঘোড়া।", "খেলার আনন্দ নিয়ে ছুটে আসছে খেলার ঘোড়া।", "Here comes my joyful playful horse!")
            )
        ),
        PoemItem(
            id = "poem_bornomala_rhyme",
            category = PoemCategory.EDUCATIONAL,
            titleBn = "বর্ণমালার গানের ভেলা (মৌলিক ছড়া)",
            titleEn = "Song of the Bengali Letters",
            authorOrSource = "প্রথম শিক্ষা মৌলিক শিক্ষামূলক ছড়া",
            visualKey = "book",
            lines = listOf(
                PoemLine("p3_l1", "অ-আ-ই-ঈ ভোরের আলো,", "স্বরবর্ণ দিয়ে নতুন দিনের পড়া শুরু হয়।", "Vowels shine bright like the morning sun."),
                PoemLine("p3_l2", "বইয়ের পাতায় মনটা ভালো।", "বই পড়লে মন আনন্দে ভরে ওঠে।", "Reading a storybook fills the heart with joy."),
                PoemLine("p3_l3", "ক-খ-গ-ঘ সুরের তালে,", "ব্যঞ্জনবর্ণগুলো গানের তালে তালে শিখি।", "Consonants dance along in sweet rhythm."),
                PoemLine("p3_l4", "পড়বো মোরা সকাল-বিকালে।", "আনন্দের সাথে প্রতিদিন একটু একটু করে শিখবো।", "We love to learn every morning and evening."),
                PoemLine("p3_l5", "এক-দুই-তিন গুনে চলি,", "সংখ্যা গুনে আমরা হিসাব করতে শিখি।", "One, two, three — we count with glee."),
                PoemLine("p3_l6", "মিষ্টি ভাষায় সত্য বলি।", "সুন্দর ভাষায় কথা বলা ও সত্য বলা আমাদের লক্ষ্য।", "Speaking kindly and truthfully sets us free.")
            )
        ),
        PoemItem(
            id = "poem_twinkle",
            category = PoemCategory.ENGLISH_RHYMES,
            titleBn = "টুইংকল টুইংকল লিটল স্টার",
            titleEn = "Twinkle, Twinkle, Little Star",
            authorOrSource = "Jane Taylor (Public Domain)",
            visualKey = "star",
            lines = listOf(
                PoemLine("p4_l1", "Twinkle, twinkle, little star,", "ঝিকমিক ঝিকমিক ছোট্ট তারা,", "Little star shining gently.", isEnglish = true),
                PoemLine("p4_l2", "How I wonder what you are!", "অবাক হয়ে ভাবি তুমি কে গো!", "I wonder what bright thing you are!", isEnglish = true),
                PoemLine("p4_l3", "Up above the world so high,", "পৃথিবীর অনেক ওপরে নীল আকাশে,", "High above the world in the sky,", isEnglish = true),
                PoemLine("p4_l4", "Like a diamond in the sky.", "হিরের মতো ঝলমল করো আকাশে।", "Sparkling like a diamond on high.", isEnglish = true)
            )
        ),
        PoemItem(
            id = "poem_rain_rain",
            category = PoemCategory.ENGLISH_RHYMES,
            titleBn = "রেইন রেইন গো অ্যাওয়ে",
            titleEn = "Rain, Rain, Go Away",
            authorOrSource = "Traditional English Rhyme (Public Domain)",
            visualKey = "rain",
            lines = listOf(
                PoemLine("p5_l1", "Rain, rain, go away,", "বৃষ্টি এখন একটু থামো,", "Rain, please pause for a while,", isEnglish = true),
                PoemLine("p5_l2", "Come again another day.", "আরেক দিন এসো হেসে।", "Come back another sunny day.", isEnglish = true),
                PoemLine("p5_l3", "Little children want to play,", "ছোট্ট শিশুরা খেলতে চায়,", "Little kids want to go outside and play,", isEnglish = true),
                PoemLine("p5_l4", "Rain, rain, go away.", "তাই বৃষ্টি আজ একটু থামো।", "So let the sunshine brighten our day.", isEnglish = true)
            )
        )
    )
}
