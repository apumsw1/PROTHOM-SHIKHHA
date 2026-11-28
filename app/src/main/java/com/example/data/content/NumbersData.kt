package com.example.data.content

import com.example.domain.model.NumberItem

object NumbersData {

    private val bengaliDigitMap = arrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')

    fun toBengaliDigits(number: Int): String {
        return number.toString().map { ch ->
            if (ch in '0'..'9') bengaliDigitMap[ch - '0'] else ch
        }.joinToString("")
    }

    private val bengaliNames1To100 = listOf(
        "এক", "দুই", "তিন", "চার", "পাঁচ", "ছয়", "সাত", "আট", "নয়", "দশ",
        "এগারো", "বারো", "তেরো", "চৌদ্দ", "পনেরো", "ষোলো", "সতেরো", "আঠারো", "উনিশ", "বিশ",
        "একুশ", "বাইশ", "তেইশ", "চব্বিশ", "পঁচিশ", "ছাব্বিশ", "সাতাশ", "আঠাশ", "ঊনত্রিশ", "ত্রিশ",
        "একত্রিশ", "বত্রিশ", "তেত্রিশ", "চৌত্রিশ", "পঁয়ত্রিশ", "ছত্রিশ", "সাঁইত্রিশ", "আটত্রিশ", "ঊনচল্লিশ", "চল্লিশ",
        "একচল্লিশ", "বিয়াল্লিশ", "তেতাল্লিশ", "চুয়াল্লিশ", "পঁয়তাল্লিশ", "ছেচল্লিশ", "সাতচল্লিশ", "আটচল্লিশ", "ঊনপঞ্চাশ", "পঞ্চাশ",
        "একান্ন", "বাহান্ন", "তিপ্পান্ন", "চুয়ান্ন", "পঞ্চান্ন", "ছাপ্পান্ন", "সাতান্ন", "আটান্ন", "ঊনষাট", "ষাট",
        "একষট্টি", "বাষট্টি", "তেষট্টি", "চৌষট্টি", "পঁয়ষট্টি", "ছেষট্টি", "সাতষট্টি", "আটষট্টি", "ঊনসত্তর", "সত্তর",
        "একাত্তর", "বাহাত্তর", "তিয়াত্তর", "চুয়াত্তর", "পঁচাত্তর", "ছিয়াত্তর", "সাতাত্তর", "আটাত্তর", "ঊনআশি", "আশি",
        "একাশি", "বিরাশি", "তিরাশি", "চুরাশি", "পঁচাশি", "ছিয়াশি", "সাতাশি", "আটাশি", "ঊননব্বই", "নব্বই",
        "একানব্বই", "বিরানব্বই", "তিরানব্বই", "চুরানব্বই", "পঁচানব্বই", "ছিয়ানব্বই", "সাতানব্বই", "আটানব্বই", "নিরানব্বই", "একশো"
    )

    private val onesEn = listOf(
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    )

    private val tensEn = listOf(
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    )

    private fun toEnglishName(n: Int): String = when {
        n == 100 -> "One Hundred"
        n < 20 -> onesEn[n]
        n % 10 == 0 -> tensEn[n / 10]
        else -> "${tensEn[n / 10]}-${onesEn[n % 10].lowercase()}"
    }

    private val objectPairs = listOf(
        Triple("টি আপেল", "Apple", "apple"),
        Triple("টি ফুল", "Flower", "flower"),
        Triple("টি পাখি", "Bird", "bird"),
        Triple("টি তারা", "Star", "star"),
        Triple("টি আম", "Mango", "mango"),
        Triple("টি বল", "Ball", "ball")
    )

    val numbers1To100: List<NumberItem> = (1..100).map { n ->
        val obj = objectPairs[(n - 1) % objectPairs.size]
        val pluralEn = if (n == 1) obj.second else "${obj.second}s"
        NumberItem(
            value = n,
            bengaliDigits = toBengaliDigits(n),
            bengaliName = bengaliNames1To100[n - 1],
            englishName = toEnglishName(n),
            countingObjectBn = "${toBengaliDigits(n)}${obj.first}",
            countingObjectEn = "$n $pluralEn",
            visualKey = obj.third
        )
    }
}
