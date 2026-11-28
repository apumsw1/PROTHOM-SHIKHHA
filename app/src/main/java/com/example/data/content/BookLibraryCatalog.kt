package com.example.data.content

import com.example.data.local.DownloadRecordEntity
import com.example.domain.model.AgeGroup
import com.example.domain.model.ElementType
import com.example.domain.model.LearningBook
import com.example.domain.model.LearningChapter
import com.example.domain.model.LearningElement
import com.example.domain.model.LearningPage
import com.example.domain.model.VideoLessonItem
import com.example.domain.model.VideoSceneFrame

object BookLibraryCatalog {

    val books: List<LearningBook> = listOf(
        LearningBook(
            id = "book_bornomala",
            packId = "pack_book_bornomala",
            titleBn = "আমার প্রথম বর্ণমালা",
            titleEn = "My First Bengali Alphabet Book",
            subtitleBn = "স্বরবর্ণ, ব্যঞ্জনবর্ণ ও মিষ্টি শব্দের রঙিন বই",
            recommendedAge = AgeGroup.AGE_2_3,
            coverKey = "book",
            coverResName = "img_app_logo",
            estimatedSizeMb = 4.2f,
            chapters = listOf(
                LearningChapter(
                    id = "ch_sworo",
                    bookId = "book_bornomala",
                    chapterNumber = 1,
                    titleBn = "অধ্যায় ১: স্বরবর্ণের জাদু",
                    titleEn = "Chapter 1: Magic of Vowels",
                    pages = listOf(
                        LearningPage(
                            id = "pg_sworo_1",
                            chapterId = "ch_sworo",
                            pageNumber = 1,
                            titleBn = "অ — অর্জুন ও অজগর",
                            titleEn = "Ô — Arjuna & Python",
                            illustrationKey = "bow_arrow",
                            elements = listOf(
                                LearningElement("el_s1_meta", "pg_sworo_1", "পৃষ্ঠা ১ • স্বরবর্ণ", "Page 1", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_s1_h", "pg_sworo_1", "অ", "Ô", ElementType.LETTER, "স্বরে অ", "audio_bn_o", "bow_arrow", 1),
                                LearningElement("el_s1_w1", "pg_sworo_1", "অর্জুন", "Arjuna", ElementType.WORD, "অর্জুন", "audio_word_arjuna", null, 2),
                                LearningElement("el_s1_s1", "pg_sworo_1", "অ-তে অর্জুন, সাহসী ও মনোযোগী।", "Arjuna is brave and focused.", ElementType.SENTENCE, "অ-তে অর্জুন, সাহসী ও মনোযোগী।", "audio_sent_s1", null, 3),
                                LearningElement("el_s1_c", "pg_sworo_1", "পাখির চোখে লক্ষ্য স্থির করে অর্জুন সবাইকে অবাক করেছিলেন।", "Arjuna amazed everyone with his focus.", ElementType.CAPTION, "", "audio_cap_s1", null, 4)
                            )
                        ),
                        LearningPage(
                            id = "pg_sworo_2",
                            chapterId = "ch_sworo",
                            pageNumber = 2,
                            titleBn = "আ — পাকা আম",
                            titleEn = "Aa — Sweet Mango",
                            illustrationKey = "mango",
                            elements = listOf(
                                LearningElement("el_s2_meta", "pg_sworo_2", "পৃষ্ঠা ২ • স্বরবর্ণ", "Page 2", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_s2_h", "pg_sworo_2", "আ", "Aa", ElementType.LETTER, "স্বরে আ", "audio_bn_aa", "mango", 1),
                                LearningElement("el_s2_w1", "pg_sworo_2", "আম", "Mango", ElementType.WORD, "আম", "audio_word_mango", null, 2),
                                LearningElement("el_s2_s1", "pg_sworo_2", "আ-তে পাকা আম, খেতে ভারী মিষ্টি।", "Mango is sweet and juicy.", ElementType.SENTENCE, "আ-তে পাকা আম, খেতে ভারী মিষ্টি।", "audio_sent_s2", null, 3),
                                LearningElement("el_s2_c", "pg_sworo_2", "জ্যৈষ্ঠ মাসে গাছের ডালে সোনালি আম ঝোলে।", "Golden mangoes hang on summer branches.", ElementType.CAPTION, "", "audio_cap_s2", null, 4)
                            )
                        ),
                        LearningPage(
                            id = "pg_sworo_3",
                            chapterId = "ch_sworo",
                            pageNumber = 3,
                            titleBn = "ই ও ঈ — ইলিশ ও ঈগল",
                            titleEn = "I & Ee — Hilsa & Eagle",
                            illustrationKey = "fish",
                            elements = listOf(
                                LearningElement("el_s3_meta", "pg_sworo_3", "পৃষ্ঠা ৩ • স্বরবর্ণ", "Page 3", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_s3_h", "pg_sworo_3", "ই এবং ঈ", "I and Ee", ElementType.HEADING, "ই এবং ঈ", "audio_bn_i_ee", "fish", 1),
                                LearningElement("el_s3_w1", "pg_sworo_3", "ইলিশ", "Hilsa Fish", ElementType.WORD, "ইলিশ", "audio_word_ilish", null, 2),
                                LearningElement("el_s3_w2", "pg_sworo_3", "ঈগল", "Eagle", ElementType.WORD, "ঈগল", "audio_word_eagle", null, 3),
                                LearningElement("el_s3_s1", "pg_sworo_3", "ই-তে রুপালি ইলিশ নদীতে সাঁতার কাটে, আর ঈ-তে ঈগল নীল আকাশে ওড়ে।", "Hilsa swims in the river and Eagle soars in the sky.", ElementType.SENTENCE, "", "audio_sent_s3", null, 4)
                            )
                        )
                    )
                ),
                LearningChapter(
                    id = "ch_byanjon",
                    bookId = "book_bornomala",
                    chapterNumber = 2,
                    titleBn = "অধ্যায় ২: ব্যঞ্জনবর্ণের মেলা",
                    titleEn = "Chapter 2: Fair of Consonants",
                    pages = listOf(
                        LearningPage(
                            id = "pg_byan_1",
                            chapterId = "ch_byanjon",
                            pageNumber = 4,
                            titleBn = "ক — কৃষ্ণ ও বাঁশি",
                            titleEn = "Kô — Krishna & Flute",
                            illustrationKey = "flute",
                            elements = listOf(
                                LearningElement("el_b1_meta", "pg_byan_1", "পৃষ্ঠা ৪ • ব্যঞ্জনবর্ণ", "Page 4", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_b1_h", "pg_byan_1", "ক", "Kô", ElementType.LETTER, "ক", "audio_bn_k", "flute", 1),
                                LearningElement("el_b1_w1", "pg_byan_1", "কৃষ্ণ", "Krishna", ElementType.WORD, "কৃষ্ণ", "audio_word_krishna", null, 2),
                                LearningElement("el_b1_w2", "pg_byan_1", "বাঁশি", "Flute", ElementType.WORD, "বাঁশি", "audio_word_flute", null, 3),
                                LearningElement("el_b1_s1", "pg_byan_1", "ক-তে কৃষ্ণ, যিনি মিষ্টি সুরে বাঁশি বাজান ও সবার বন্ধু।", "Krishna plays sweet music on his flute.", ElementType.SENTENCE, "", "audio_sent_b1", null, 4)
                            )
                        ),
                        LearningPage(
                            id = "pg_byan_2",
                            chapterId = "ch_byanjon",
                            pageNumber = 5,
                            titleBn = "র ও স — রাম ও সরস্বতী",
                            titleEn = "Rô & Sô — Rama & Saraswati",
                            illustrationKey = "flower",
                            elements = listOf(
                                LearningElement("el_b2_meta", "pg_byan_2", "পৃষ্ঠা ৫ • ব্যঞ্জনবর্ণ", "Page 5", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_b2_h", "pg_byan_2", "র • স", "Rô • Sô", ElementType.HEADING, "র এবং স", "audio_bn_r_s", "flower", 1),
                                LearningElement("el_b2_w1", "pg_byan_2", "রাম", "Rama", ElementType.WORD, "রাম", "audio_word_rama", null, 2),
                                LearningElement("el_b2_w2", "pg_byan_2", "সরস্বতী", "Saraswati", ElementType.WORD, "সরস্বতী", "audio_word_saraswati", null, 3),
                                LearningElement("el_b2_s1", "pg_byan_2", "র-তে রাম সত্যের পথে চলেন, আর স-তে সরস্বতী বিদ্যা ও গানের আলো দেন।", "Rama walks in truth and Saraswati blesses learning.", ElementType.SENTENCE, "", "audio_sent_b2", null, 4)
                            )
                        )
                    )
                )
            )
        ),
        LearningBook(
            id = "book_rhymes_numbers",
            packId = "pack_book_rhymes",
            titleBn = "চাঁদ মামা ও সংখ্যার ছড়া",
            titleEn = "Uncle Moon & Counting Rhymes",
            subtitleBn = "রাতের তারা, মিষ্টি ছড়া আর গুনে গুনে শেখা",
            recommendedAge = AgeGroup.AGE_2_3,
            coverKey = "moon",
            coverResName = "img_rhymes_numbers",
            estimatedSizeMb = 5.6f,
            chapters = listOf(
                LearningChapter(
                    id = "ch_moon_rhyme",
                    bookId = "book_rhymes_numbers",
                    chapterNumber = 1,
                    titleBn = "অধ্যায় ১: আয় আয় চাঁদ মামা",
                    titleEn = "Chapter 1: Come Uncle Moon",
                    pages = listOf(
                        LearningPage(
                            id = "pg_moon_1",
                            chapterId = "ch_moon_1",
                            pageNumber = 1,
                            titleBn = "চাঁদ মামার ছড়া",
                            titleEn = "Uncle Moon Rhyme",
                            illustrationKey = "moon",
                            drawableCoverResName = "img_rhymes_numbers",
                            elements = listOf(
                                LearningElement("el_m1_meta", "pg_moon_1", "পৃষ্ঠা ১ • ছড়ার আসর", "Page 1", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_m1_h", "pg_moon_1", "আয় আয় চাঁদ মামা", "Come Uncle Moon", ElementType.HEADING, "", "audio_p1_h", null, 1),
                                LearningElement("el_m1_l1", "pg_moon_1", "আয় আয় চাঁদ মামা, টিপ দিয়ে যা,", "Come Uncle Moon, put a mark,", ElementType.POEM_LINE, "", "audio_p1_l1", null, 2),
                                LearningElement("el_m1_l2", "pg_moon_1", "চাঁদের কপালে চাঁদ টিপ দিয়ে যা।", "Touch the brow with moonlight bright.", ElementType.POEM_LINE, "", "audio_p1_l2", null, 3),
                                LearningElement("el_m1_l3", "pg_moon_1", "মাছ কাটলে মুড়ো দেবো, ধান ভানলে কুঁড়ো দেবো।", "We will share our best harvest with you.", ElementType.POEM_LINE, "", "audio_p1_l3", null, 4)
                            )
                        ),
                        LearningPage(
                            id = "pg_moon_2",
                            chapterId = "ch_moon_1",
                            pageNumber = 2,
                            titleBn = "এসো গুণি ১ থেকে ৫",
                            titleEn = "Let's Count 1 to 5",
                            illustrationKey = "apple",
                            elements = listOf(
                                LearningElement("el_m2_meta", "pg_moon_2", "পৃষ্ঠা ২ • সংখ্যা গণনা", "Page 2", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_m2_h", "pg_moon_2", "গুনে গুনে শিখি", "Let's Count Together", ElementType.HEADING, "", "audio_m2_h", null, 1),
                                LearningElement("el_m2_w1", "pg_moon_2", "১টি আপেল • ২টি ফুল • ৩টি পাখি", "1 Apple • 2 Flowers • 3 Birds", ElementType.SENTENCE, "", "audio_m2_s1", null, 2),
                                LearningElement("el_m2_w2", "pg_moon_2", "৪টি তারা • ৫টি হলুদ আম", "4 Stars • 5 Yellow Mangoes", ElementType.SENTENCE, "", "audio_m2_s2", null, 3)
                            )
                        )
                    )
                )
            )
        ),
        LearningBook(
            id = "book_heritage_stories",
            packId = "pack_book_stories",
            titleBn = "গল্পে গল্পে ভারত ও বাংলা",
            titleEn = "Tales of Wisdom & Heritage",
            subtitleBn = "রামায়ণ, মহাভারত ও নীতিগল্পের সচিত্র সংগ্রহ",
            recommendedAge = AgeGroup.AGE_4_5,
            coverKey = "sage",
            coverResName = "img_story_heritage",
            estimatedSizeMb = 7.4f,
            chapters = listOf(
                LearningChapter(
                    id = "ch_wisdom_1",
                    bookId = "book_heritage_stories",
                    chapterNumber = 1,
                    titleBn = "অধ্যায় ১: অরণ্য আশ্রমের গল্প",
                    titleEn = "Chapter 1: Tales of the Forest Ashram",
                    pages = listOf(
                        LearningPage(
                            id = "pg_her_1",
                            chapterId = "ch_wisdom_1",
                            pageNumber = 1,
                            titleBn = "ঋষি বাল্মীকির আশ্রম",
                            titleEn = "Sage Valmiki's Ashram",
                            illustrationKey = "sage",
                            drawableCoverResName = "img_story_heritage",
                            elements = listOf(
                                LearningElement("el_h1_meta", "pg_her_1", "পৃষ্ঠা ১ • সাংস্কৃতিক গল্প", "Page 1", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_h1_h", "pg_her_1", "ঋষি বাল্মীকি ও প্রকৃতি", "Sage Valmiki & Nature", ElementType.HEADING, "", "audio_h1_h", null, 1),
                                LearningElement("el_h1_s1", "pg_her_1", "তমসা নদীর তীরে সুন্দর বনে ছিল ঋষি বাল্মীকির শান্ত আশ্রম।", "Sage Valmiki lived in a peaceful forest ashram by the Tamasa river.", ElementType.SENTENCE, "", "audio_h1_s1", null, 2),
                                LearningElement("el_h1_s2", "pg_her_1", "হরিণ, ময়ূর আর পাখিরা সেখানে নির্ভয়ে খেলা করত।", "Deer, peacocks, and birds played safely there.", ElementType.SENTENCE, "", "audio_h1_s2", null, 3)
                            )
                        ),
                        LearningPage(
                            id = "pg_her_2",
                            chapterId = "ch_wisdom_1",
                            pageNumber = 2,
                            titleBn = "অর্জুনের একাগ্রতা",
                            titleEn = "Arjuna's Concentration",
                            illustrationKey = "bow_arrow",
                            elements = listOf(
                                LearningElement("el_h2_meta", "pg_her_2", "পৃষ্ঠা ২ • মহাভারতের গল্প", "Page 2", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_h2_h", "pg_her_2", "শুধু পাখির চোখ!", "Only the Bird's Eye!", ElementType.HEADING, "", "audio_h2_h", null, 1),
                                LearningElement("el_h2_s1", "pg_her_2", "অর্জুন ধনুক তুলে বললেন, গুরুদেব, আমি শুধু পাখির চোখটাই দেখছি।", "Arjuna said, Teacher, I see only the bird's eye.", ElementType.SENTENCE, "", "audio_h2_s1", null, 2),
                                LearningElement("el_h2_c", "pg_her_2", "শিক্ষা: মন দিয়ে পড়লে সব কাজেই সাফল্য আসে।", "Lesson: Focus leads to mastery.", ElementType.CAPTION, "", "audio_h2_c", null, 3)
                            )
                        )
                    )
                )
            )
        ),
        LearningBook(
            id = "book_english_wonder",
            packId = "pack_book_english",
            titleBn = "ইংরেজি বর্ণ ও শব্দের ঝুড়ি",
            titleEn = "A–Z English Discovery Book",
            subtitleBn = "A থেকে Z পর্যন্ত মজার শব্দ, বাংলা অর্থ ও উচ্চারণ",
            recommendedAge = AgeGroup.AGE_4_5,
            coverKey = "star",
            coverResName = "img_welcome_children",
            estimatedSizeMb = 4.8f,
            chapters = listOf(
                LearningChapter(
                    id = "ch_eng_1",
                    bookId = "book_english_wonder",
                    chapterNumber = 1,
                    titleBn = "Chapter 1: A to E Friends",
                    titleEn = "Chapter 1: A to E Friends",
                    pages = listOf(
                        LearningPage(
                            id = "pg_en_1",
                            chapterId = "ch_eng_1",
                            pageNumber = 1,
                            titleBn = "A — Arjuna & Apple",
                            titleEn = "A — Arjuna & Apple",
                            illustrationKey = "apple",
                            elements = listOf(
                                LearningElement("el_e1_meta", "pg_en_1", "Page 1 • English Alphabet", "Page 1", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_e1_h", "pg_en_1", "A a", "A", ElementType.LETTER, "Ay", "audio_en_a", null, 1, isEnglishPrimary = true),
                                LearningElement("el_e1_w1", "pg_en_1", "অর্জুন", "Arjuna", ElementType.WORD, "Arjuna", "audio_en_arjuna", null, 2, isEnglishPrimary = true),
                                LearningElement("el_e1_w2", "pg_en_1", "আপেল", "Apple", ElementType.WORD, "Apple", "audio_en_apple", null, 3, isEnglishPrimary = true),
                                LearningElement("el_e1_s1", "pg_en_1", "A-তে Arjuna ও লাল রঙের মিষ্টি Apple।", "A is for Arjuna and a crisp red Apple.", ElementType.SENTENCE, "", "audio_en_s1", null, 4, isEnglishPrimary = false)
                            )
                        ),
                        LearningPage(
                            id = "pg_en_2",
                            chapterId = "ch_eng_1",
                            pageNumber = 2,
                            titleBn = "K & L — Krishna & Lotus",
                            titleEn = "K & L — Krishna & Lotus",
                            illustrationKey = "flower",
                            elements = listOf(
                                LearningElement("el_e2_meta", "pg_en_2", "Page 2 • English Alphabet", "Page 2", ElementType.DECORATIVE_METADATA, "", "", null, 0),
                                LearningElement("el_e2_h", "pg_en_2", "K k • L l", "K and L", ElementType.HEADING, "", "audio_en_kl", null, 1, isEnglishPrimary = true),
                                LearningElement("el_e2_w1", "pg_en_2", "কৃষ্ণ", "Krishna", ElementType.WORD, "Krishna", "audio_en_krishna", null, 2, isEnglishPrimary = true),
                                LearningElement("el_e2_w2", "pg_en_2", "পদ্ম ফুল", "Lotus", ElementType.WORD, "Lotus", "audio_en_lotus", null, 3, isEnglishPrimary = true),
                                LearningElement("el_e2_s1", "pg_en_2", "K is for Krishna who plays the flute, and L is for the pink Lotus.", "K is for Krishna, L is for Lotus.", ElementType.SENTENCE, "", "audio_en_s2", null, 4, isEnglishPrimary = true)
                            )
                        )
                    )
                )
            )
        )
    )

    val videoLessons: List<VideoLessonItem> = listOf(
        VideoLessonItem(
            id = "vid_bengali_vowels",
            packId = "pack_video_vowels",
            categoryTitleBn = "বাংলা বর্ণমালা",
            titleBn = "স্বরবর্ণের রঙিন গান (অ–ঔ)",
            titleEn = "Colorful Bengali Vowels Song",
            descriptionBn = "অ্যানিমেটেড ছবি ও সুরেলা উচ্চারণে অ থেকে ঔ পর্যন্ত শেখো।",
            durationSeconds = 36,
            scenes = listOf(
                VideoSceneFrame("স্বরে অ — অর্জুন", "অ-তে অর্জুন, সাহসী ও মনোযোগী", "Ô for Arjuna", "bow_arrow", "অ", "স্বরে অ। অ-তে অর্জুন।"),
                VideoSceneFrame("স্বরে আ — পাকা আম", "আ-তে পাকা আম, গ্রীষ্মের মিষ্টি ফল", "Aa for Mango", "mango", "আ", "স্বরে আ। আ-তে পাকা আম।"),
                VideoSceneFrame("হ্রস্ব ই — ইলিশ মাছ", "ই-তে ইলিশ, নদীর রুপালি মাছ", "I for Hilsa", "fish", "ই", "হ্রস্ব ই। ই-তে ইলিশ মাছ।"),
                VideoSceneFrame("ঋ — ঋষি বাল্মীকি", "ঋ-তে ঋষি বাল্মীকি, বনের শান্ত কবি", "Ri for Valmiki", "sage", "ঋ", "ঋ-তে ঋষি বাল্মীকি।")
            )
        ),
        VideoLessonItem(
            id = "vid_counting_1_10",
            packId = "pack_video_numbers",
            categoryTitleBn = "সংখ্যা শিক্ষা",
            titleBn = "গুনে গুনে ১ থেকে ৫ শেখা",
            titleEn = "Counting 1 to 5 Animation",
            descriptionBn = "আপেল, ফুল, পাখি আর তারা গুনে সংখ্যা শেখার অ্যানিমেটেড পাঠ।",
            durationSeconds = 32,
            scenes = listOf(
                VideoSceneFrame("১ — এক (One)", "১টি লাল আপেল", "1 Red Apple", "apple", "১", "এক। ১টি লাল আপেল।"),
                VideoSceneFrame("২ — দুই (Two)", "২টি সুন্দর পদ্ম ফুল", "2 Pink Flowers", "flower", "২", "দুই। ২টি সুন্দর ফুল।"),
                VideoSceneFrame("৩ — তিন (Three)", "৩টি গানের পাখি", "3 Singing Birds", "bird", "৩", "তিন। ৩টি মিষ্টি পাখি।"),
                VideoSceneFrame("৪ ও ৫ — চার ও পাঁচ", "৪টি তারা আর ৫টি আম", "4 Stars & 5 Mangoes", "star", "৫", "চারটি তারা, আর পাঁচটি মিষ্টি আম।")
            )
        ),
        VideoLessonItem(
            id = "vid_colors_shapes",
            packId = "pack_video_colors",
            categoryTitleBn = "রং ও আকৃতি",
            titleBn = "রংধনু আর মজার আকৃতি",
            titleEn = "Rainbow Colors & Shapes",
            descriptionBn = "বৃত্ত, ত্রিভুজ, বর্গ আর রংধনুর সাত রঙের গল্প।",
            durationSeconds = 28,
            scenes = listOf(
                VideoSceneFrame("গোল বৃত্ত (Circle)", "চাঁদ আর সূর্যের মতো গোল বৃত্ত", "Round like the Sun", "shape_circle", "●", "এটা হলো গোল বৃত্ত।"),
                VideoSceneFrame("তিন কোণা ত্রিভুজ (Triangle)", "পাহাড়ের চূড়ার মতো ত্রিভুজ", "Three-sided Triangle", "shape_triangle", "▲", "তিনটি বাহু নিয়ে তৈরি ত্রিভুজ।"),
                VideoSceneFrame("রংধনুর সাত রং", "লাল, কমলা, হলুদ, সবুজ, নীল, বেগুনি!", "Seven colors of Rainbow", "rainbow", "🌈", "বৃষ্টির পর আকাশে ওঠে সাত রঙের রংধনু।")
            )
        ),
        VideoLessonItem(
            id = "vid_english_abc",
            packId = "pack_video_english",
            categoryTitleBn = "English Alphabet",
            titleBn = "A to E Story Parade",
            titleEn = "A to E Story Parade",
            descriptionBn = "Arjuna, Bharata, Cat, Deer ও Ekalavya-র সাথে ইংরেজি বর্ণ শেখা।",
            durationSeconds = 32,
            scenes = listOf(
                VideoSceneFrame("A a — Arjuna", "A is for Arjuna & Apple", "A for Arjuna", "bow_arrow", "A", "A is for Arjuna and Apple.", isEnglish = true),
                VideoSceneFrame("B b — Bharata", "B is for Bharata & Book", "B for Book", "book", "B", "B is for Bharata and Book.", isEnglish = true),
                VideoSceneFrame("D d — Draupadi & Deer", "D is for Draupadi & Deer", "D for Deer", "deer", "D", "D is for Draupadi and Deer.", isEnglish = true),
                VideoSceneFrame("E e — Ekalavya & Elephant", "E is for Ekalavya & Elephant", "E for Elephant", "elephant", "E", "E is for Ekalavya and Elephant.", isEnglish = true)
            )
        )
    )

    val initialDownloadPacks: List<DownloadRecordEntity> = listOf(
        DownloadRecordEntity("pack_core_bengali", "বাংলা বর্ণ ও ধ্বনি প্যাক", "Bengali Alphabet & Neural Voice Pack", "AUDIO", 6_200_000L, 6_200_000L, "COMPLETED", 1, "bundled/bn_core.pak", "sha256:bn_core_v1"),
        DownloadRecordEntity("pack_core_english", "ইংরেজি বর্ণ ও ধ্বনি প্যাক", "English A-Z & Bilingual Voice Pack", "AUDIO", 4_800_000L, 4_800_000L, "COMPLETED", 1, "bundled/en_core.pak", "sha256:en_core_v1"),
        DownloadRecordEntity("pack_book_bornomala", "বই: আমার প্রথম বর্ণমালা", "Book: My First Alphabet", "BOOK", 4_200_000L, 4_200_000L, "COMPLETED", 1, "bundled/book_bornomala.pak", "sha256:bk1_v1"),
        DownloadRecordEntity("pack_book_rhymes", "বই: চাঁদ মামা ও সংখ্যার ছড়া", "Book: Uncle Moon & Counting", "BOOK", 5_600_000L, 0L, "NOT_DOWNLOADED", 1, "", "sha256:bk2_v1"),
        DownloadRecordEntity("pack_book_stories", "বই: গল্পে গল্পে ভারত ও বাংলা", "Book: Heritage Stories", "BOOK", 7_400_000L, 0L, "NOT_DOWNLOADED", 1, "", "sha256:bk3_v1"),
        DownloadRecordEntity("pack_book_english", "বই: ইংরেজি বর্ণ ও শব্দের ঝুড়ি", "Book: A-Z Discovery", "BOOK", 4_800_000L, 0L, "NOT_DOWNLOADED", 1, "", "sha256:bk4_v1"),
        DownloadRecordEntity("pack_video_vowels", "ভিডিও: স্বরবর্ণের রঙিন গান", "Video: Bengali Vowels Song", "VIDEO", 9_500_000L, 9_500_000L, "COMPLETED", 1, "bundled/vid_vowels.pak", "sha256:v1_v1"),
        DownloadRecordEntity("pack_video_numbers", "ভিডিও: ১ থেকে ৫ গণনা", "Video: Counting 1 to 5", "VIDEO", 8_200_000L, 0L, "NOT_DOWNLOADED", 1, "", "sha256:v2_v1"),
        DownloadRecordEntity("pack_video_colors", "ভিডিও: রংধনু আর আকৃতি", "Video: Rainbow & Shapes", "VIDEO", 7_100_000L, 0L, "NOT_DOWNLOADED", 1, "", "sha256:v3_v1"),
        DownloadRecordEntity("pack_video_english", "ভিডিও: A to E Story Parade", "Video: English Alphabet Parade", "VIDEO", 8_600_000L, 0L, "NOT_DOWNLOADED", 1, "", "sha256:v4_v1")
    )
}
