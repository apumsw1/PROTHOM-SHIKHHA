package com.example

import com.example.audio.PagePreloadManager
import com.example.data.content.BengaliAlphabetData
import com.example.data.content.BookLibraryCatalog
import com.example.data.content.EnglishAlphabetData
import com.example.data.content.NumbersData
import com.example.data.content.QuizData
import com.example.data.content.StoriesAndPoemsData
import com.example.domain.model.AgeGroup
import com.example.domain.model.ElementType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ProthomShikkhaUnitTest {

    @Test
    fun `bengali alphabet completeness check`() {
        assertEquals(11, BengaliAlphabetData.vowels.size)
        assertEquals(35, BengaliAlphabetData.consonants.size)
        assertEquals(4, BengaliAlphabetData.extraSigns.size)
        assertEquals(10, BengaliAlphabetData.vowelSigns.size)
        assertTrue(BengaliAlphabetData.phoneticCombos.isNotEmpty())
    }

    @Test
    fun `english alphabet covers all 26 letters A to Z`() {
        assertEquals(26, EnglishAlphabetData.letters.size)
        assertEquals("A", EnglishAlphabetData.letters.first().capital)
        assertEquals("Z", EnglishAlphabetData.letters.last().capital)
    }

    @Test
    fun `numbers 1 to 100 are complete and accurate`() {
        val nums = NumbersData.numbers1To100
        assertEquals(100, nums.size)
        assertEquals("১", nums.first().bengaliDigits)
        assertEquals("এক", nums.first().bengaliName)
        assertEquals("One", nums.first().englishName)
        assertEquals("১০০", nums.last().bengaliDigits)
        assertEquals("একশো", nums.last().bengaliName)
        assertEquals("One Hundred", nums.last().englishName)
    }

    @Test
    fun `book page narration excludes decorative metadata and preserves reading order`() {
        val firstBook = BookLibraryCatalog.books.first()
        val firstPage = firstBook.chapters.first().pages.first()
        val readable = firstPage.readableElementsInOrder

        assertTrue(readable.isNotEmpty())
        assertFalse(readable.any { it.elementType == ElementType.DECORATIVE_METADATA })
        val orders = readable.map { it.readingOrder }
        assertEquals(orders.sorted(), orders)
    }

    @Test
    fun `page preload manager prepares segments and bounds memory cache`() {
        val allPages = BookLibraryCatalog.books.flatMap { b -> b.chapters.flatMap { it.pages } }
        val preloader = PagePreloadManager(maxEntries = 3)

        allPages.take(5).forEach { page ->
            val segs = preloader.getSegmentsForPage(page)
            assertTrue(segs.isNotEmpty())
        }
        assertTrue(preloader.cachedCount() <= 3)
    }

    @Test
    fun `age adaptive quiz and stories and poems are populated`() {
        AgeGroup.entries.forEach { age ->
            val questions = QuizData.questionsForAge(age)
            assertTrue(questions.isNotEmpty())
        }
        assertTrue(StoriesAndPoemsData.stories.size >= 10)
        assertTrue(StoriesAndPoemsData.poems.size >= 5)
    }
}
