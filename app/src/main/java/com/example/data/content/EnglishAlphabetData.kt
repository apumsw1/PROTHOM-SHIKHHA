package com.example.data.content

import com.example.domain.model.EnglishLetterItem

object EnglishAlphabetData {

    val letters: List<EnglishLetterItem> = listOf(
        EnglishLetterItem("en_a", "A", "a", "Ay", "এ", "Arjuna (অর্জুন)", "অর্জুন ও আপেল", "A-তে Arjuna (অর্জুন) এবং Apple (আপেল)।", "bow_arrow", "audio_en_a", "audio_bn_en_a"),
        EnglishLetterItem("en_b", "B", "b", "Bee", "বি", "Bharata (ভরত)", "ভরত ও বই", "B-তে Bharata (ভরত) এবং Book (বই)।", "book", "audio_en_b", "audio_bn_en_b"),
        EnglishLetterItem("en_c", "C", "c", "See", "সি", "Chitrangada (চিত্রাঙ্গদা)", "চিত্রাঙ্গদা ও চাঁদ", "C-তে Chitrangada (চিত্রাঙ্গদা) ও Cat (বিড়াল)।", "cat", "audio_en_c", "audio_bn_en_c"),
        EnglishLetterItem("en_d", "D", "d", "Dee", "ডি", "Draupadi (দ্রৌপদী)", "দ্রৌপদী ও হরিণ", "D-তে Draupadi (দ্রৌপদী) ও Deer (হরিণ)।", "deer", "audio_en_d", "audio_bn_en_d"),
        EnglishLetterItem("en_e", "E", "e", "Ee", "ই", "Ekalavya (একলব্য)", "একলব্য ও হাতি", "E-তে Ekalavya (একলব্য) ও Elephant (হাতি)।", "elephant", "audio_en_e", "audio_bn_en_e"),
        EnglishLetterItem("en_f", "F", "f", "Ef", "এফ", "Flute (বাঁশি)", "বাঁশি ও ফুল", "F-তে Flute (বাঁশি) ও Flower (ফুল)।", "flute", "audio_en_f", "audio_bn_en_f"),
        EnglishLetterItem("en_g", "G", "g", "Jee", "জি", "Gita (গীতা)", "গীতা ও আঙুর", "G-তে Gita (গীতা) ও Grapes (আঙুর)।", "book", "audio_en_g", "audio_bn_en_g"),
        EnglishLetterItem("en_h", "H", "h", "Aitch", "এইচ", "Hanuman (হনুমান)", "হনুমান ও ঘর", "H-তে Hanuman (হনুমান) ও Home (বাড়ি)।", "house", "audio_en_h", "audio_bn_en_h"),
        EnglishLetterItem("en_i", "I", "i", "Eye", "আই", "India (ভারতবর্ষ)", "ভারতবর্ষ ও প্রদীপ", "I-তে India (ভারত) ও Inkpot (দোয়াত)।", "lamp", "audio_en_i", "audio_bn_en_i"),
        EnglishLetterItem("en_j", "J", "j", "Jay", "জে", "Jatayu (জটায়ু)", "জটায়ু ও জুস", "J-তে Jatayu (জটায়ু পাখি) ও Joy (আনন্দ)।", "bird", "audio_en_j", "audio_bn_en_j"),
        EnglishLetterItem("en_k", "K", "k", "Kay", "কে", "Krishna (কৃষ্ণ)", "কৃষ্ণ ও ঘুড়ি", "K-তে Krishna (কৃষ্ণ) ও Kite (ঘুড়ি)।", "kite", "audio_en_k", "audio_bn_en_k"),
        EnglishLetterItem("en_l", "L", "l", "El", "এল", "Lakshmi (লক্ষ্মী)", "লক্ষ্মী ও পদ্ম", "L-তে Lakshmi (লক্ষ্মী) ও Lotus (পদ্ম ফুল)।", "flower", "audio_en_l", "audio_bn_en_l"),
        EnglishLetterItem("en_m", "M", "m", "Em", "এম", "Mango (আম)", "আম ও চাঁদ", "M-তে Mango (আম) ও Moon (চাঁদ)।", "mango", "audio_en_m", "audio_bn_en_m"),
        EnglishLetterItem("en_n", "N", "n", "En", "এন", "Narada (নারদ)", "নারদ ও নদী", "N-তে Narada (ঋষি নারদ) ও Nest (পাখির বাসা)।", "river", "audio_en_n", "audio_bn_en_n"),
        EnglishLetterItem("en_o", "O", "o", "Oh", "ও", "Orange (কমলা)", "কমলা ও পেঁচা", "O-তে Orange (কমলা) ও Ocean (সমুদ্র)।", "fruit", "audio_en_o", "audio_bn_en_o"),
        EnglishLetterItem("en_p", "P", "p", "Pee", "পি", "Peacock (ময়ূর)", "ময়ূর ও কলম", "P-তে Peacock (ময়ূর) ও Pen (কলম)।", "peacock", "audio_en_p", "audio_bn_en_p"),
        EnglishLetterItem("en_q", "Q", "q", "Kyoo", "কিউ", "Queen (রানি)", "রানি ও প্রশ্ন", "Q-তে Queen (রানি) ও Quiet (শান্ত)।", "crown", "audio_en_q", "audio_bn_en_q"),
        EnglishLetterItem("en_r", "R", "r", "Ar", "আর", "Rama (রাম)", "রাম ও রংধনু", "R-তে Rama (রাম) ও Rainbow (রংধনু)।", "rainbow", "audio_en_r", "audio_bn_en_r"),
        EnglishLetterItem("en_s", "S", "s", "Ess", "এস", "Saraswati (সরস্বতী)", "সরস্বতী ও সূর্য", "S-তে Saraswati (সরস্বতী) ও Sun (সূর্য)।", "sun", "audio_en_s", "audio_bn_en_s"),
        EnglishLetterItem("en_t", "T", "t", "Tee", "টি", "Tiger (বাঘ)", "বাঘ ও গাছ", "T-তে Tiger (বাঘ) ও Tree (গাছ)।", "tiger", "audio_en_t", "audio_bn_en_t"),
        EnglishLetterItem("en_u", "U", "u", "Yoo", "ইউ", "Upanishad (উপনিষদ)", "উপনিষদ ও ছাতা", "U-তে Upanishad (উপনিষদ) ও Umbrella (ছাতা)।", "umbrella", "audio_en_u", "audio_bn_en_u"),
        EnglishLetterItem("en_v", "V", "v", "Vee", "ভি", "Valmiki (বাল্মীকি)", "বাল্মীকি ও বীণা", "V-তে Valmiki (ঋষি বাল্মীকি) ও Veena (বীণা)।", "sage", "audio_en_v", "audio_bn_en_v"),
        EnglishLetterItem("en_w", "W", "w", "Double-u", "ডব্লিউ", "Water (জল)", "জল ও ঘড়ি", "W-তে Water (জল) ও World (পৃথিবী)।", "river", "audio_en_w", "audio_bn_en_w"),
        EnglishLetterItem("en_x", "X", "x", "Ex", "এক্স", "Xylophone (জাইলোফোন)", "বাদ্যযন্ত্র জাইলোফোন", "X-তে Xylophone (মিষ্টি সুরের বাদ্যযন্ত্র)।", "star", "audio_en_x", "audio_bn_en_x"),
        EnglishLetterItem("en_y", "Y", "y", "Why", "ওয়াই", "Yudhishthira (যুধিষ্ঠির)", "যুধিষ্ঠির ও যোগ", "Y-তে Yudhishthira (যুধিষ্ঠির) ও Yoga (যোগব্যায়াম)।", "leaf", "audio_en_y", "audio_bn_en_y"),
        EnglishLetterItem("en_z", "Z", "z", "Zee / Zed", "জেড", "Zebra (জেব্রা)", "জেব্রা ও চিড়িয়াখানা", "Z-তে Zebra (সাদা-কালো ডোরাকাটা জেব্রা)।", "animal", "audio_en_z", "audio_bn_en_z")
    )
}
