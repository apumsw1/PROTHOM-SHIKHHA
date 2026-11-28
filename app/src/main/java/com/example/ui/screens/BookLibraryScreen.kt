package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.BookLibraryCatalog
import com.example.data.local.DownloadRecordEntity
import com.example.domain.model.LearningBook
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockLight
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronPrimary
import com.example.ui.viewmodel.MainAppUiState

@Composable
fun BookLibraryScreen(
    uiState: MainAppUiState,
    onBack: () -> Unit,
    onOpenBook: (bookId: String, chapterIndex: Int, pageIndex: Int) -> Unit,
    onDownloadBook: (DownloadRecordEntity) -> Unit
) {
    val books = BookLibraryCatalog.books
    val downloadMap = uiState.downloads.associateBy { it.packId }
    val posMap = uiState.readingPositions.associateBy { it.bookId }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "ডিজিটাল বইয়ের তাক",
                subtitleEn = if (uiState.language.showEnglish()) "Digital Book Library" else null,
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .fillMaxSize()
                .testTag("book_library_screen")
        ) {
            // Bookmarks quick shelf
            if (uiState.bookmarks.isNotEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.Bookmark, contentDescription = null, tint = SaffronPrimary)
                                Spacer(Modifier.width(8.dp))
                                Text("সংরক্ষিত বুকমার্ক • Bookmarks", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                            uiState.bookmarks.take(4).forEach { bm ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.background,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onOpenBook(bm.bookId, bm.chapterIndex, bm.pageIndex) }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(bm.pageTitleBn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                        Text("পৃষ্ঠা ${bm.pageIndex + 1} →", style = MaterialTheme.typography.labelMedium, color = SaffronPrimary)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            items(books, key = { it.id }) { book ->
                val record = downloadMap[book.packId]
                val pos = posMap[book.id]
                val flatPages = book.chapters.flatMap { it.pages }
                val currentFlatIndex = if (pos != null) {
                    var offset = 0
                    for (cIdx in 0 until pos.chapterIndex.coerceAtMost(book.chapters.size)) {
                        offset += book.chapters[cIdx].pages.size
                    }
                    (offset + pos.pageIndex).coerceIn(0, (flatPages.size - 1).coerceAtLeast(0))
                } else 0
                val progressFraction = if (pos != null && flatPages.isNotEmpty()) {
                    ((currentFlatIndex + 1).toFloat() / flatPages.size.toFloat()).coerceIn(0f, 1f)
                } else 0f

                BookCatalogCard(
                    book = book,
                    downloadRecord = record,
                    progressFraction = progressFraction,
                    hasLastPosition = pos != null,
                    showEnglish = uiState.language.showEnglish(),
                    onRead = {
                        if (pos != null) {
                            onOpenBook(book.id, pos.chapterIndex, pos.pageIndex)
                        } else {
                            onOpenBook(book.id, 0, 0)
                        }
                    },
                    onDownload = {
                        record?.let { onDownloadBook(it) }
                    }
                )
            }
        }
    }
}

@Composable
private fun BookCatalogCard(
    book: LearningBook,
    downloadRecord: DownloadRecordEntity?,
    progressFraction: Float,
    hasLastPosition: Boolean,
    showEnglish: Boolean,
    onRead: () -> Unit,
    onDownload: () -> Unit
) {
    val isOfflineReady = downloadRecord?.status == "COMPLETED"
    val isDownloading = downloadRecord?.status == "DOWNLOADING"

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("book_card_${book.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.Top) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.size(96.dp)
                ) {
                    val coverRes = when (book.coverResName) {
                        "img_app_logo" -> R.drawable.img_app_logo
                        "img_rhymes_numbers" -> R.drawable.img_rhymes_numbers
                        "img_story_heritage" -> R.drawable.img_story_heritage
                        "img_welcome_children" -> R.drawable.img_welcome_children
                        else -> null
                    }
                    if (coverRes != null) {
                        Image(
                            painter = painterResource(id = coverRes),
                            contentDescription = book.titleBn,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(18.dp))
                        )
                    } else {
                        StorybookIllustration(visualKey = book.coverKey, modifier = Modifier.fillMaxSize().padding(12.dp))
                    }
                }

                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(book.titleBn, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    if (showEnglish) {
                        Text(book.titleEn, style = MaterialTheme.typography.labelLarge, color = PeacockTeal)
                    }
                    Text(book.subtitleBn, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
                        Surface(shape = RoundedCornerShape(50), color = PeacockLight) {
                            Text(
                                text = "${book.recommendedAge.bengaliLabel} • ${book.chapters.size} অধ্যায়",
                                style = MaterialTheme.typography.labelMedium,
                                color = PeacockTeal,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isOfflineReady) LeafGreen.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (isOfflineReady) Icons.Rounded.CloudDone else Icons.Rounded.Download,
                                    contentDescription = null,
                                    tint = if (isOfflineReady) LeafGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = if (isOfflineReady) "Offline Ready" else "${book.estimatedSizeMb} MB",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isOfflineReady) LeafGreen else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            if (progressFraction > 0f) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("পড়ার অগ্রগতি", style = MaterialTheme.typography.labelMedium)
                        Text("${(progressFraction * 100).toInt()}%", style = MaterialTheme.typography.labelMedium, color = SaffronPrimary)
                    }
                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                        color = SaffronPrimary
                    )
                }
            }

            if (isDownloading && downloadRecord != null) {
                val dlFrac = (downloadRecord.downloadedBytes.toFloat() / downloadRecord.totalBytes.coerceAtLeast(1L).toFloat()).coerceIn(0f, 1f)
                LinearProgressIndicator(
                    progress = { dlFrac },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = PeacockTeal
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = onRead,
                    colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f).testTag("read_book_${book.id}")
                ) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (hasLastPosition) "পড়া চালিয়ে যাও" else "বই খুলো")
                }

                if (!isOfflineReady && downloadRecord != null) {
                    OutlinedButton(
                        onClick = onDownload,
                        enabled = !isDownloading,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.testTag("download_book_${book.id}")
                    ) {
                        Icon(
                            imageVector = if (isDownloading) Icons.Rounded.CheckCircle else Icons.Rounded.Download,
                            contentDescription = "Download offline pack",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(if (isDownloading) "নামছে..." else "অফলাইন")
                    }
                }
            }
        }
    }
}
