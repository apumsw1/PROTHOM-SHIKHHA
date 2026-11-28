package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.domain.model.WorldCategory
import com.example.domain.model.WorldItem

object WorldVocabularyData {

    val items: List<WorldItem> = listOf(
        // Colors
        WorldItem("col_red", WorldCategory.COLORS, "লাল", "Red", "টকটকে লাল আপেল ও জবা ফুলের রং।", "color_swatch", Color(0xFFE53935)),
        WorldItem("col_blue", WorldCategory.COLORS, "নীল", "Blue", "পরিষ্কার আকাশ আর গভীর সমুদ্রের রং।", "color_swatch", Color(0xFF1E88E5)),
        WorldItem("col_green", WorldCategory.COLORS, "সবুজ", "Green", "গাছের পাতা আর সুন্দর মাঠের রং।", "color_swatch", Color(0xFF43A047)),
        WorldItem("col_yellow", WorldCategory.COLORS, "হলুদ", "Yellow", "পাকা আম, কলা আর গাঁদা ফুলের রং।", "color_swatch", Color(0xFFFDD835)),
        WorldItem("col_orange", WorldCategory.COLORS, "কমলা", "Orange", "মিষ্টি কমলালেবু আর বিকেলের রোদের রং।", "color_swatch", Color(0xFFFB8C00)),
        WorldItem("col_purple", WorldCategory.COLORS, "বেগুনি", "Purple", "তাজা বেগুন আর বুনো ফুলের রং।", "color_swatch", Color(0xFF8E24AA)),
        WorldItem("col_white", WorldCategory.COLORS, "সাদা", "White", "শাপলা ফুল, দুধ আর পেঁজা মেঘের রং।", "color_swatch", Color(0xFFF5F5F5)),
        WorldItem("col_black", WorldCategory.COLORS, "কালো", "Black", "রাতের আকাশ আর কাক পাখির রং।", "color_swatch", Color(0xFF212121)),

        // Shapes
        WorldItem("shp_circle", WorldCategory.SHAPES, "বৃত্ত", "Circle", "গোল চাঁদ ও চাকার মতো আকৃতি।", "shape_circle"),
        WorldItem("shp_square", WorldCategory.SHAPES, "বর্গ", "Square", "চারটি সমান বাহু নিয়ে তৈরি বর্গ।", "shape_square"),
        WorldItem("shp_triangle", WorldCategory.SHAPES, "ত্রিভুজ", "Triangle", "তিনটি কোণ ও তিনটি বাহু নিয়ে ত্রিভুজ।", "shape_triangle"),
        WorldItem("shp_rectangle", WorldCategory.SHAPES, "আয়তক্ষেত্র", "Rectangle", "বই বা দরজার মতো চারকোণা আকৃতি।", "shape_rectangle"),
        WorldItem("shp_star", WorldCategory.SHAPES, "তারা", "Star", "রাতের আকাশে ঝলমলে তারা।", "star"),
        WorldItem("shp_heart", WorldCategory.SHAPES, "হৃদয়", "Heart", "ভালোবাসা ও স্নেহের প্রতীক।", "shape_heart"),
        WorldItem("shp_oval", WorldCategory.SHAPES, "ডিম্বাকার", "Oval", "ডিমের মতো লম্বাটে গোল আকৃতি।", "shape_oval"),

        // Fruits
        WorldItem("frt_mango", WorldCategory.FRUITS, "আম", "Mango", "আম আমাদের ফলের রাজা, খেতে খুব মিষ্টি।", "mango"),
        WorldItem("frt_apple", WorldCategory.FRUITS, "আপেল", "Apple", "লাল রঙের পুষ্টিকর ও সুস্বাদু ফল।", "apple"),
        WorldItem("frt_banana", WorldCategory.FRUITS, "কলা", "Banana", "হলুদ রঙের কলা শক্তি জোগায়।", "banana"),
        WorldItem("frt_orange", WorldCategory.FRUITS, "কমলা", "Orange", "ভিটামিন সি সমৃদ্ধ রসালো ফল।", "fruit"),
        WorldItem("frt_grapes", WorldCategory.FRUITS, "আঙুর", "Grapes", "থোকায় থোকায় ঝুলে থাকা মিষ্টি ফল।", "grapes"),
        WorldItem("frt_watermelon", WorldCategory.FRUITS, "তরমুজ", "Watermelon", "বাইরে সবুজ, ভেতরে লাল ও ঠান্ডা জলে ভরা।", "watermelon"),

        // Flowers
        WorldItem("flw_lotus", WorldCategory.FLOWERS, "পদ্ম", "Lotus", "পুকুরের জলে ফোটে পবিত্র গোলাপি পদ্ম।", "flower"),
        WorldItem("flw_waterlily", WorldCategory.FLOWERS, "শাপলা", "Water Lily", "শাপলা বাংলার জলের সুন্দর ফুল।", "flower"),
        WorldItem("flw_hibiscus", WorldCategory.FLOWERS, "জবা", "Hibiscus", "টকটকে লাল রঙের পাঁচ পাপড়ির ফুল।", "flower"),
        WorldItem("flw_marigold", WorldCategory.FLOWERS, "গাঁদা", "Marigold", "উৎসবে সাজানোর সোনালি হলুদ ফুল।", "flower"),

        // Vegetables
        WorldItem("veg_potato", WorldCategory.VEGETABLES, "আলু", "Potato", "সবাই ভালোবাসে এমন পুষ্টিকর সবজি।", "vegetable"),
        WorldItem("veg_tomato", WorldCategory.VEGETABLES, "টমেটো", "Tomato", "লাল রঙের রসালো ও ভিটামিনভরা সবজি।", "apple"),
        WorldItem("veg_carrot", WorldCategory.VEGETABLES, "গাজর", "Carrot", "চোখের জন্য উপকারী কমলা সবজি।", "carrot"),
        WorldItem("veg_brinjal", WorldCategory.VEGETABLES, "বেগুন", "Brinjal", "বেগুনি রঙের চকচকে সবজি।", "vegetable"),

        // Animals
        WorldItem("ani_tiger", WorldCategory.ANIMALS, "বাঘ", "Tiger", "সুন্দরবনের ডোরাকাটা রয়্যাল বেঙ্গল টাইগার।", "tiger"),
        WorldItem("ani_elephant", WorldCategory.ANIMALS, "হাতি", "Elephant", "লম্বা শুঁড়ওয়ালা শান্ত ও বড় প্রাণী।", "elephant"),
        WorldItem("ani_deer", WorldCategory.ANIMALS, "হরিণ", "Deer", "ফুটফুটে দাগের চঞ্চল বনের হরিণ।", "deer"),
        WorldItem("ani_rabbit", WorldCategory.ANIMALS, "খরগোশ", "Rabbit", "নরম তুলোর মতো সাদা খরগোশ।", "rabbit"),
        WorldItem("ani_cat", WorldCategory.ANIMALS, "বিড়াল", "Cat", "মিউ মিউ ডাকা আদুরে বিড়াল।", "cat"),

        // Birds
        WorldItem("brd_magpie", WorldCategory.BIRDS, "দোয়েল", "Magpie Robin", "সাদা-কালো রঙের সুমধুর গানের পাখি।", "bird"),
        WorldItem("brd_peacock", WorldCategory.BIRDS, "ময়ূর", "Peacock", "রঙিন পেখম মেলে নাচে সুন্দর ময়ূর।", "peacock"),
        WorldItem("brd_parrot", WorldCategory.BIRDS, "টিয়া", "Parrot", "সবুজ পালক আর লাল ঠোঁটের মিষ্টি পাখি।", "bird"),
        WorldItem("brd_kingfisher", WorldCategory.BIRDS, "মাছরাঙা", "Kingfisher", "নীল রঙের চটপটে মাছ শিকারি পাখি।", "bird"),

        // Insects
        WorldItem("ins_butterfly", WorldCategory.INSECTS, "প্রজাপতি", "Butterfly", "রঙিন ডানা মেলে ফুলে ফুলে ওড়ে।", "butterfly"),
        WorldItem("ins_bee", WorldCategory.INSECTS, "মৌমাছি", "Honeybee", "ফুল থেকে মধু সংগ্রহ করে মৌমাছি।", "bee"),
        WorldItem("ins_firefly", WorldCategory.INSECTS, "জোনাকি", "Firefly", "রাতের অন্ধকারে আলো জ্বালে ছোট্ট জোনাকি।", "star"),

        // Vehicles
        WorldItem("veh_boat", WorldCategory.VEHICLES, "নৌকা", "Boat", "পাল তুলে নদীর বুকে চলে নৌকা।", "boat"),
        WorldItem("veh_train", WorldCategory.VEHICLES, "রেলগাড়ি", "Train", "ঝিকঝিক শব্দে লাইনের ওপর ছোটে ট্রেন।", "vehicle"),
        WorldItem("veh_airplane", WorldCategory.VEHICLES, "উড়োজাহাজ", "Airplane", "আকাশের মেঘ ছুঁয়ে উড়ে যায়।", "vehicle"),
        WorldItem("veh_bicycle", WorldCategory.VEHICLES, "সাইকেল", "Bicycle", "দুই চাকার মজার পরিবেশবান্ধব যান।", "vehicle"),

        // Household
        WorldItem("hou_book", WorldCategory.HOUSEHOLD, "বই", "Book", "বই আমাদের সবচেয়ে ভালো বন্ধু।", "book"),
        WorldItem("hou_lamp", WorldCategory.HOUSEHOLD, "প্রদীপ", "Lamp", "অন্ধকার দূর করে আলো ছড়ায় প্রদীপ।", "lamp"),
        WorldItem("hou_umbrella", WorldCategory.HOUSEHOLD, "ছাতা", "Umbrella", "বৃষ্টি ও কড়া রোদে মাথার ওপর থাকে ছাতা।", "umbrella"),
        WorldItem("hou_clock", WorldCategory.HOUSEHOLD, "ঘড়ি", "Clock", "ঘড়ি আমাদের সঠিক সময় জানিয়ে দেয়।", "circle"),

        // Body Parts
        WorldItem("bod_eye", WorldCategory.BODY_PARTS, "চোখ", "Eye", "চোখ দিয়ে আমরা সুন্দর পৃথিবী দেখি।", "eye"),
        WorldItem("bod_ear", WorldCategory.BODY_PARTS, "কান", "Ear", "কান দিয়ে আমরা মিষ্টি কথা ও গান শুনি।", "ear"),
        WorldItem("bod_hand", WorldCategory.BODY_PARTS, "হাত", "Hand", "হাত দিয়ে আমরা লিখি, আঁকি ও কাজ করি।", "hand"),
        WorldItem("bod_leg", WorldCategory.BODY_PARTS, "পা", "Leg", "পা দিয়ে আমরা হাঁটি, দৌড়াই ও খেলি।", "leg"),

        // Nature & Weather
        WorldItem("nat_sun", WorldCategory.NATURE_WEATHER, "সূর্য", "Sun", "সকালে পুব আকাশে ওঠে উজ্জ্বল সূর্য।", "sun"),
        WorldItem("nat_moon", WorldCategory.NATURE_WEATHER, "চাঁদ", "Moon", "রাতের আকাশে স্নিগ্ধ আলো দেয় চাঁদ।", "moon"),
        WorldItem("nat_rainbow", WorldCategory.NATURE_WEATHER, "রংধনু", "Rainbow", "বৃষ্টির পর আকাশে ওঠে সাত রঙের রংধনু।", "rainbow"),
        WorldItem("nat_rain", WorldCategory.NATURE_WEATHER, "বৃষ্টি", "Rain", "আকাশের মেঘ থেকে ঝরে পড়ে ঝমঝম বৃষ্টি।", "rain")
    )
}
