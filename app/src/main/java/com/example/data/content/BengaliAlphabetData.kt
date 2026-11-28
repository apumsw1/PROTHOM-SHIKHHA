package com.example.data.content

import com.example.domain.model.BengaliLetterItem
import com.example.domain.model.BengaliSection

object BengaliAlphabetData {

    val vowels: List<BengaliLetterItem> = listOf(
        BengaliLetterItem("bn_v_1", "অ", "অ (স্বরে অ)", "Ô", "অর্জুন / অজগর", "Arjuna / Python", "অ-তে অর্জুন, সাহসী ও মনোযোগী। অ বাংলা স্বরবর্ণের প্রথম অক্ষর।", BengaliSection.VOWELS, "bow_arrow", "audio_bn_o"),
        BengaliLetterItem("bn_v_2", "আ", "আ (স্বরে আ)", "Aa", "আম", "Mango", "আ-তে পাকা আম, গ্রীষ্মের মিষ্টি ফল।", BengaliSection.VOWELS, "mango", "audio_bn_aa"),
        BengaliLetterItem("bn_v_3", "ই", "ই (হ্রস্ব ই)", "I", "ইঁদুর / ইলিশ", "Mouse / Hilsa", "ই-তে ইলিশ মাছ, বাংলার নদীর রুপালি মাছ।", BengaliSection.VOWELS, "fish", "audio_bn_i"),
        BengaliLetterItem("bn_v_4", "ঈ", "ঈ (দীর্ঘ ঈ)", "Ee", "ঈগল", "Eagle", "ঈ-তে ঈগল পাখি, নীল আকাশে উড়ে যায়।", BengaliSection.VOWELS, "bird", "audio_bn_ee"),
        BengaliLetterItem("bn_v_5", "উ", "উ (হ্রস্ব উ)", "U", "উপনিষদ / উট", "Upanishad / Camel", "উ-তে উপনিষদ, সত্য ও জ্ঞানের প্রাচীন বই।", BengaliSection.VOWELS, "book", "audio_bn_u"),
        BengaliLetterItem("bn_v_6", "ঊ", "ঊ (দীর্ঘ ঊ)", "Oo", "ঊষা", "Dawn", "ঊ-তে ঊষা, ভোরের সোনালি আলো।", BengaliSection.VOWELS, "sun", "audio_bn_oo"),
        BengaliLetterItem("bn_v_7", "ঋ", "ঋ", "Ri", "ঋষি বাল্মীকি", "Sage Valmiki", "ঋ-তে ঋষি বাল্মীকি, যিনি রামায়ণ লিখেছিলেন।", BengaliSection.VOWELS, "sage", "audio_bn_ri"),
        BengaliLetterItem("bn_v_8", "এ", "এ", "E", "একলব্য / একতারা", "Ekalavya / Ektara", "এ-তে একলব্য, নিষ্ঠাবান ও পরিশ্রমী শিক্ষার্থী।", BengaliSection.VOWELS, "bow_arrow", "audio_bn_e"),
        BengaliLetterItem("bn_v_9", "ঐ", "ঐ", "Oi", "ঐরাবত", "Elephant (Airavata)", "ঐ-তে ঐরাবত, সাদা রঙের সুন্দর হাতি।", BengaliSection.VOWELS, "elephant", "audio_bn_oi"),
        BengaliLetterItem("bn_v_10", "ও", "ও", "O", "ওলকপি / ওড়না", "Turnip / Scarf", "ও-তে ওলকপি, মাটির নিচে হওয়া সবজি।", BengaliSection.VOWELS, "vegetable", "audio_bn_o2"),
        BengaliLetterItem("bn_v_11", "ঔ", "ঔ", "Ou", "ঔষধ", "Medicine", "ঔ-তে ঔষধ, অসুস্থ হলে যা আমাদের সুস্থ করে।", BengaliSection.VOWELS, "leaf", "audio_bn_ou")
    )

    val consonants: List<BengaliLetterItem> = listOf(
        BengaliLetterItem("bn_c_1", "ক", "ক", "Kô", "কৃষ্ণ / কলা", "Krishna / Banana", "ক-তে কৃষ্ণ, বাঁশি বাজানো সবার প্রিয় বন্ধু।", BengaliSection.CONSONANTS, "flute", "audio_bn_k"),
        BengaliLetterItem("bn_c_2", "খ", "খ", "Khô", "খরগোশ", "Rabbit", "খ-তে সাদা খরগোশ, লাফিয়ে লাফিয়ে চলে।", BengaliSection.CONSONANTS, "rabbit", "audio_bn_kh"),
        BengaliLetterItem("bn_c_3", "গ", "গ", "Gô", "গীতা / গরু", "Gita / Cow", "গ-তে গীতা, ভালো কাজ ও শান্তির শিক্ষা দেয়।", BengaliSection.CONSONANTS, "book", "audio_bn_g"),
        BengaliLetterItem("bn_c_4", "ঘ", "ঘ", "Ghô", "ঘুড়ি", "Kite", "ঘ-তে রঙিন ঘুড়ি, বাতাসে আকাশে ওড়ে।", BengaliSection.CONSONANTS, "kite", "audio_bn_gh"),
        BengaliLetterItem("bn_c_5", "ঙ", "ঙ", "Ngô", "ব্যাঙ", "Frog", "ঙ ব্যঞ্জনবর্ণ, যেমন সবুজ ব্যাঙ ঘ্যাঙর ঘ্যাঙ ডাকে।", BengaliSection.CONSONANTS, "leaf", "audio_bn_ng"),

        BengaliLetterItem("bn_c_6", "চ", "চ", "Chô", "চাঁদ", "Moon", "চ-তে চাঁদ মামা, রাতের আকাশে মিষ্টি হাসে।", BengaliSection.CONSONANTS, "moon", "audio_bn_ch"),
        BengaliLetterItem("bn_c_7", "ছ", "ছ", "Chhô", "ছাতা", "Umbrella", "ছ-তে রঙিন ছাতা, রোদ আর বৃষ্টি থেকে বাঁচায়।", BengaliSection.CONSONANTS, "umbrella", "audio_bn_chh"),
        BengaliLetterItem("bn_c_8", "জ", "জ", "Jô", "জবা ফুল", "Hibiscus", "জ-তে লাল জবা ফুল, বাগানে ফুটে থাকে।", BengaliSection.CONSONANTS, "flower", "audio_bn_j"),
        BengaliLetterItem("bn_c_9", "ঝ", "ঝ", "Jhô", "ঝর্ণা", "Waterfall", "ঝ-তে পাহাড়ি ঝর্ণা, কলকল শব্দে বয়ে চলে।", BengaliSection.CONSONANTS, "river", "audio_bn_jh"),
        BengaliLetterItem("bn_c_10", "ঞ", "ঞ", "Nyô", "মিঞা / খঞ্জনি", "Tambourine", "ঞ একটি নাসিক্য বর্ণ, যুক্তবর্ণ ও শব্দে ব্যবহৃত হয়।", BengaliSection.CONSONANTS, "star", "audio_bn_ny"),

        BengaliLetterItem("bn_c_11", "ট", "ট", "Ṭô", "টিয়া পাখি", "Parrot", "ট-তে সবুজ টিয়া পাখি, মিষ্টি সুরে কথা বলে।", BengaliSection.CONSONANTS, "bird", "audio_bn_t1"),
        BengaliLetterItem("bn_c_12", "ঠ", "ঠ", "Ṭhô", "ঠেলাগাড়ি", "Handcart", "ঠ-তে ঠেলাগাড়ি, জিনিস বহন করার গাড়ি।", BengaliSection.CONSONANTS, "vehicle", "audio_bn_th1"),
        BengaliLetterItem("bn_c_13", "ড", "ড", "Ḍô", "ডাব", "Green Coconut", "ড-তে কচি ডাব, মিষ্টি জলে ভরা।", BengaliSection.CONSONANTS, "fruit", "audio_bn_d1"),
        BengaliLetterItem("bn_c_14", "ঢ", "ঢ", "Ḍhô", "ঢাক", "Drum", "ঢ-তে উৎসবের ঢাক, তালে তালে বাজে।", BengaliSection.CONSONANTS, "star", "audio_bn_dh1"),
        BengaliLetterItem("bn_c_15", "ণ", "ণ (মূর্ধন্য ণ)", "Ṇô", "হরিণ / বীণা", "Deer / Veena", "ণ থাকে হরিণ ও বীণা শব্দের শেষে।", BengaliSection.CONSONANTS, "deer", "audio_bn_n1"),

        BengaliLetterItem("bn_c_16", "ত", "ত", "Tô", "তারা", "Star", "ত-তে আকাশের তারা, রাতে ঝিকমিক করে।", BengaliSection.CONSONANTS, "star", "audio_bn_t2"),
        BengaliLetterItem("bn_c_17", "থ", "থ", "Thô", "থালা", "Plate", "থ-তে পরিষ্কার থালা, যাতে আমরা খাবার খাই।", BengaliSection.CONSONANTS, "circle", "audio_bn_th2"),
        BengaliLetterItem("bn_c_18", "দ", "দ", "Dô", "দোয়েল", "Magpie Robin", "দ-তে দোয়েল পাখি, সুন্দর শিস দিয়ে গান গায়।", BengaliSection.CONSONANTS, "bird", "audio_bn_d2"),
        BengaliLetterItem("bn_c_19", "ধ", "ধ", "Dhô", "ধান", "Paddy", "ধ-তে সোনালি ধান, যা থেকে চাল হয়।", BengaliSection.CONSONANTS, "leaf", "audio_bn_dh2"),
        BengaliLetterItem("bn_c_20", "ন", "ন (দন্ত্য ন)", "Nô", "নৌকা", "Boat", "ন-তে কাঠের নৌকা, নদীর জলে ভেসে চলে।", BengaliSection.CONSONANTS, "boat", "audio_bn_n2"),

        BengaliLetterItem("bn_c_21", "প", "প", "Pô", "পদ্ম ফুল", "Lotus", "প-তে গোলাপি পদ্ম ফুল, পুকুরের জলে ফোটে।", BengaliSection.CONSONANTS, "flower", "audio_bn_p"),
        BengaliLetterItem("bn_c_22", "ফ", "ফ", "Phô", "ফুল", "Flower", "ফ-তে নানা রঙের ফুল, মিষ্টি গন্ধ ছড়ায়।", BengaliSection.CONSONANTS, "flower", "audio_bn_ph"),
        BengaliLetterItem("bn_c_23", "ব", "ব", "Bô", "বই", "Book", "ব-তে রঙিন ছবির বই, নতুন কিছু শেখায়।", BengaliSection.CONSONANTS, "book", "audio_bn_b"),
        BengaliLetterItem("bn_c_24", "ভ", "ভ", "Bhô", "ভরত", "Bharata", "ভ-তে ভরত, সত্যনিষ্ঠ ও ভালোবাসার প্রতীক।", BengaliSection.CONSONANTS, "crown", "audio_bn_bh"),
        BengaliLetterItem("bn_c_25", "ম", "ম", "Mô", "ময়ূর", "Peacock", "ম-তে পেখম তোলা ময়ূর, বৃষ্টির দিনে নাচে।", BengaliSection.CONSONANTS, "peacock", "audio_bn_m"),

        BengaliLetterItem("bn_c_26", "য", "য (অন্তঃস্থ য)", "Jô", "যজ্ঞ / যদু", "Yajna / Yadu", "য-তে যদু ও যজ্ঞ, প্রাচীন শুভ অনুষ্ঠান।", BengaliSection.CONSONANTS, "lamp", "audio_bn_y"),
        BengaliLetterItem("bn_c_27", "র", "র", "Rô", "রাম", "Rama", "র-তে রাম, যিনি সত্য ও ন্যায়ের পথে চলতেন।", BengaliSection.CONSONANTS, "bow_arrow", "audio_bn_r"),
        BengaliLetterItem("bn_c_28", "ল", "ল", "Lô", "লক্ষ্মী / লাল", "Lakshmi / Red", "ল-তে দেবী লক্ষ্মী ও লাল রঙের পদ্ম।", BengaliSection.CONSONANTS, "flower", "audio_bn_l"),
        BengaliLetterItem("bn_c_29", "শ", "শ (তালব্য শ)", "Shô", "শাপলা", "Water Lily", "শ-তে সাদা শাপলা, আমাদের জলের সুন্দর ফুল।", BengaliSection.CONSONANTS, "flower", "audio_bn_sh1"),
        BengaliLetterItem("bn_c_30", "ষ", "ষ (মূর্ধন্য ষ)", "Shô", "ষাঁড়", "Bull", "ষ-তে শক্তিশালী ষাঁড়, মাঠে ঘাস খায়।", BengaliSection.CONSONANTS, "animal", "audio_bn_sh2"),
        BengaliLetterItem("bn_c_31", "স", "স (দন্ত্য স)", "Sô", "সরস্বতী / সূর্য", "Saraswati / Sun", "স-তে দেবী সরস্বতী, বিদ্যা ও সুরের দেবী।", BengaliSection.CONSONANTS, "sun", "audio_bn_s"),
        BengaliLetterItem("bn_c_32", "হ", "হ", "Hô", "হনুমান / হাতি", "Hanuman / Elephant", "হ-তে হনুমান, সাহসী, জ্ঞানী ও বিশ্বস্ত বন্ধু।", BengaliSection.CONSONANTS, "elephant", "audio_bn_h"),
        BengaliLetterItem("bn_c_33", "ড়", "ড় (ড-এ শূন্য ড়)", "Ṛô", "ঘড়ি / পাহাড়", "Clock / Mountain", "ড় শব্দের মাঝে বা শেষে বসে, যেমন পাহাড়।", BengaliSection.CONSONANTS, "mountain", "audio_bn_r1"),
        BengaliLetterItem("bn_c_34", "ঢ়", "ঢ় (ঢ-এ শূন্য ঢ়)", "Ṛhô", "আষাঢ় / দৃঢ়", "Asharh / Firm", "ঢ়-তে আষাঢ় মাস, যখন ঝমঝম বৃষ্টি নামে।", BengaliSection.CONSONANTS, "rain", "audio_bn_r2"),
        BengaliLetterItem("bn_c_35", "য়", "য় (অন্তঃস্থ য়)", "Yô", "ময়না / পায়রা", "Myna / Pigeon", "য়-তে ময়না ও পায়রা পাখি।", BengaliSection.CONSONANTS, "bird", "audio_bn_y2")
    )

    val extraSigns: List<BengaliLetterItem> = listOf(
        BengaliLetterItem("bn_x_1", "ৎ", "ৎ (খণ্ড ত)", "t", "শরৎ / উৎসব", "Autumn / Festival", "খণ্ড ত-তে শরৎকাল, আকাশে সাদা মেঘ ভাসে।", BengaliSection.EXTRA_SIGNS, "cloud", "audio_bn_khandata"),
        BengaliLetterItem("bn_x_2", "ং", "ং (অনুস্বার)", "ng", "হংস / বাংলা", "Swan / Bangla", "অনুস্বার দিয়ে লেখা হয় হংস ও বাংলা।", BengaliSection.EXTRA_SIGNS, "bird", "audio_bn_anusvara"),
        BengaliLetterItem("bn_x_3", "ঃ", "ঃ (বিসর্গ)", "h", "দুঃখ / প্রাতঃ", "Morning", "বিসর্গ শব্দের উচ্চারণে হালকা নিঃশ্বাসের ধ্বনি আনে।", BengaliSection.EXTRA_SIGNS, "sun", "audio_bn_visarga"),
        BengaliLetterItem("bn_x_4", "ঁ", "ঁ (চন্দ্রবিন্দু)", "nasal", "চাঁদ / বাঁশি", "Moon / Flute", "চন্দ্রবিন্দু বর্ণের মাথায় বসে নাকের সুর আনে, যেমন চাঁদ।", BengaliSection.EXTRA_SIGNS, "moon", "audio_bn_chandrabindu")
    )

    val vowelSigns: List<BengaliLetterItem> = listOf(
        BengaliLetterItem("bn_k_1", "া", "আ-কার (া)", "aa", "কা — কাক / বাবা", "Crow / Father", "ক + া = কা। আ-কার বর্ণের ডান দিকে বসে।", BengaliSection.VOWEL_SIGNS, "bird", "audio_bn_akar"),
        BengaliLetterItem("bn_k_2", "ি", "হ্রস্ব ই-কার (ি)", "i", "কি — কিতাব / পাখি", "Book / Bird", "ক + ি = কি। ই-কার বর্ণের বাম দিকে বসে।", BengaliSection.VOWEL_SIGNS, "book", "audio_bn_ikar"),
        BengaliLetterItem("bn_k_3", "ী", "দীর্ঘ ঈ-কার (ী)", "ee", "কী — গীতা / নদী", "Gita / River", "গ + ী = গী। ঈ-কার বর্ণের ডান দিকে বসে।", BengaliSection.VOWEL_SIGNS, "river", "audio_bn_eekar"),
        BengaliLetterItem("bn_k_4", "ু", "হ্রস্ব উ-কার (ু)", "u", "কু — কুকুর / ফুল", "Dog / Flower", "ফ + ু = ফু। উ-কার বর্ণের নিচে বসে।", BengaliSection.VOWEL_SIGNS, "flower", "audio_bn_ukar"),
        BengaliLetterItem("bn_k_5", "ূ", "দীর্ঘ ঊ-কার (ূ)", "oo", "কূ — সূর্য / ময়ূর", "Sun / Peacock", "স + ূ = সূ। ঊ-কার বর্ণের নিচে বসে।", BengaliSection.VOWEL_SIGNS, "sun", "audio_bn_ookar"),
        BengaliLetterItem("bn_k_6", "ৃ", "ঋ-কার (ৃ)", "ri", "কৃ — কৃষ্ণ / পৃথিবী", "Krishna / Earth", "ক + ৃ = কৃ। ঋ-কার বর্ণের নিচে বসে।", BengaliSection.VOWEL_SIGNS, "flute", "audio_bn_rikar"),
        BengaliLetterItem("bn_k_7", "ে", "এ-কার (ে)", "e", "কে — খেলা / মেয়ে", "Play / Girl", "খ + ে = খে। এ-কার বর্ণের বাম দিকে বসে।", BengaliSection.VOWEL_SIGNS, "star", "audio_bn_ekar"),
        BengaliLetterItem("bn_k_8", "ৈ", "ঐ-কার (ৈ)", "oi", "কৈ — বৈশাখ / দৈত্য", "Boishakh", "ব + ৈ = বৈ। ঐ-কার বর্ণের বাম দিকে বসে।", BengaliSection.VOWEL_SIGNS, "flower", "audio_bn_oikar"),
        BengaliLetterItem("bn_k_9", "ো", "ও-কার (ো)", "o", "কো — খোকন / গোলাপ", "Boy / Rose", "গ + ো = গো। ও-কার বর্ণের দুই পাশে বসে।", BengaliSection.VOWEL_SIGNS, "flower", "audio_bn_okar"),
        BengaliLetterItem("bn_k_10", "ৌ", "ঔ-কার (ৌ)", "ou", "কৌ — নৌকা / গৌরব", "Boat / Pride", "ন + ৌ = নৌ। ঔ-কার বর্ণের দুই পাশে বসে।", BengaliSection.VOWEL_SIGNS, "boat", "audio_bn_oukar")
    )

    val phoneticCombos: List<BengaliLetterItem> = listOf(
        BengaliLetterItem("bn_p_1", "্য", "য-ফলা (্য)", "ya", "বিদ্যা / সূর্য", "Knowledge / Sun", "দ + য-ফলা = দ্য (বিদ্যা)। বর্ণের পাশে য-ফলা বসে।", BengaliSection.PHONETIC_COMBOS, "book", "audio_bn_japhala"),
        BengaliLetterItem("bn_p_2", "্র", "র-ফলা (্র)", "ra", "প্রথম / গ্রাম", "First / Village", "প + র-ফলা = প্র (প্রথম শিক্ষা)।", BengaliSection.PHONETIC_COMBOS, "star", "audio_bn_raphala"),
        BengaliLetterItem("bn_p_3", "্ব", "ব-ফলা (্ব)", "wa/ba", "স্বর / বিশ্ব", "Voice / World", "স + ব-ফলা = স্ব (স্বরবর্ণ)।", BengaliSection.PHONETIC_COMBOS, "sun", "audio_bn_baphala"),
        BengaliLetterItem("bn_p_4", "র্", "রেফ (র্)", "r-", "সূর্য / কর্ম", "Sun / Work", "র + য = র্য (সূর্য)। রেফ বর্ণের মাথায় বসে।", BengaliSection.PHONETIC_COMBOS, "sun", "audio_bn_reph"),
        BengaliLetterItem("bn_p_5", "্ম", "ম-ফলা (্ম)", "ma", "পদ্ম / স্মৃতি", "Lotus / Memory", "দ + ম = দ্ম (পদ্ম ফুল)।", BengaliSection.PHONETIC_COMBOS, "flower", "audio_bn_maphala"),
        BengaliLetterItem("bn_p_6", "্ন", "ন-ফলা (্ন)", "na", "প্রশ্ন / অন্ন", "Question / Food", "শ + ন = শ্ন (প্রশ্ন)।", BengaliSection.PHONETIC_COMBOS, "book", "audio_bn_naphala"),
        BengaliLetterItem("bn_p_7", "্ল", "ল-ফলা (্ল)", "la", "ক্লান্ত / অম্ল", "Acid / Tired", "ক + ল = ক্ল। ল-ফলা বর্ণের নিচে বসে।", BengaliSection.PHONETIC_COMBOS, "leaf", "audio_bn_laphala"),
        BengaliLetterItem("bn_p_8", "ক্ষ", "যুক্তবর্ণ ক্ষ (ক + ষ)", "kkh", "শিক্ষা / পক্ষী", "Education / Bird", "ক এবং ষ মিলে তৈরি হয় ক্ষ, যেমন প্রথম শিক্ষা।", BengaliSection.PHONETIC_COMBOS, "book", "audio_bn_kkh"),
        BengaliLetterItem("bn_p_9", "জ্ঞ", "যুক্তবর্ণ জ্ঞ (জ + ঞ)", "gg", "জ্ঞান / বিজ্ঞান", "Knowledge / Science", "জ এবং ঞ মিলে তৈরি হয় জ্ঞ, যেমন জ্ঞান।", BengaliSection.PHONETIC_COMBOS, "lamp", "audio_bn_gg"),
        BengaliLetterItem("bn_p_10", "ন্ত", "যুক্তবর্ণ ন্ত (ন + ত)", "nt", "শান্তি / বসন্ত", "Peace / Spring", "ন এবং ত মিলে তৈরি হয় ন্ত, যেমন শান্তি।", BengaliSection.PHONETIC_COMBOS, "flower", "audio_bn_nt"),
        BengaliLetterItem("bn_p_11", "ন্দ", "যুক্তবর্ণ ন্দ (ন + দ)", "nd", "আনন্দ / সুন্দর", "Joy / Beautiful", "ন এবং দ মিলে তৈরি হয় ন্দ, যেমন আনন্দ।", BengaliSection.PHONETIC_COMBOS, "star", "audio_bn_nd"),
        BengaliLetterItem("bn_p_12", "স্ত", "যুক্তবর্ণ স্ত (স + ত)", "st", "নমস্তে / হস্ত", "Namaste / Hand", "স এবং ত মিলে তৈরি হয় স্ত।", BengaliSection.PHONETIC_COMBOS, "sun", "audio_bn_st")
    )

    val allLetters: List<BengaliLetterItem> = vowels + consonants + extraSigns + vowelSigns + phoneticCombos
}
