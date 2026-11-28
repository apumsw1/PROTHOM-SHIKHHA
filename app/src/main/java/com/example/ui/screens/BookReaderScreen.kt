package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.NarrationSegment
import com.example.audio.PreloadStatus
import com.example.audio.VoicePlaybackMode
import com.example.audio.VoiceUiState
import com.example.data.content.BookLibraryCatalog
import com.example.domain.model.ElementType
import com.example.domain.model.LearningElement
import com.example.domain.model.LearningPage
import com.example.ui.components.StorybookIllustration
import com.example.ui.theme.BengaliFontFamily
import com.example.ui.theme.CreamPaper
import com.example.ui.theme.PeacockLight
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState
import kotlin.math.abs

@Composable
fun BookReaderScreen(
    bookId: String,
    initialChapterIndex: Int,
    initialPageIndex: Int,
    uiState: MainAppUiState,
    voiceState: VoiceUiState,
    preloadStatus: PreloadStatus,
    onBack: () -> Unit,
    onPreparePages: (com.example.domain.model.LearningBook, List<LearningPage>, Int) -> Unit,
    onSpeakTouchElement: (elementId: String, text: String, isEnglish: Boolean, audioId: String) -> Unit,
    onStartPageNarration: (List<NarrationSegment>) -> Unit,
    onPauseNarration: () -> Unit,
    onResumeNarration: () -> Unit,
    onReplayVoice: () -> Unit,
    onStopVoice: () -> Unit,
    onToggleBookmark: (bookId: String, chIdx: Int, pgIdx: Int, titleBn: String, currentlyBookmarked: Boolean) -> Unit,
    onSaveReadingPosition: (bookId: String, chIdx: Int, pgIdx: Int) -> Unit
) {
    val book = remember(bookId) {
        BookLibraryCatalog.books.find { it.id == bookId } ?: BookLibraryCatalog.books.first()
    }
    val flatEntries = remember(book) {
        book.chapters.flatMapIndexed { cIdx, ch ->
            ch.pages.mapIndexed { pIdx, pg -> Triple(cIdx, pIdx, pg) }
        }
    }
    val flatPages = remember(flatEntries) { flatEntries.map { it.third } }

    val startFlatIndex = remember(bookId, initialChapterIndex, initialPageIndex) {
        val idx = flatEntries.indexOfFirst { it.first == initialChapterIndex && it.second == initialPageIndex }
        if (idx >= 0) idx else 0
    }

    var currentFlatIndex by remember { mutableIntStateOf(startFlatIndex) }
    var isFullScreen by remember { mutableStateOf(false) }
    var showChapterMenu by remember { mutableStateOf(false) }
    var dragAccumulator by remember { mutableFloatStateOf(0f) }
    var flipDirection by remember { mutableIntStateOf(1) }

    val currentEntry = flatEntries.getOrNull(currentFlatIndex) ?: flatEntries.first()
    val currentChapterIndex = currentEntry.first
    val currentPageIndex = currentEntry.second
    val currentPage = currentEntry.third
    val currentChapter = book.chapters[currentChapterIndex]

    val bookmarkId = "${book.id}_${currentChapterIndex}_${currentPageIndex}"
    val isBookmarked = uiState.bookmarks.any { it.bookmarkId == bookmarkId }

    // Preload current + next page and persist reading position, NEVER auto-narrating on page open!
    LaunchedEffect(currentFlatIndex) {
        onStopVoice()
        onPreparePages(book, flatPages, currentFlatIndex)
        onSaveReadingPosition(book.id, currentChapterIndex, currentPageIndex)
    }

    DisposableEffect(Unit) {
        onDispose {
            onStopVoice()
        }
    }

    fun goNext() {
        if (currentFlatIndex < flatPages.lastIndex) {
            flipDirection = 1
            currentFlatIndex++
        }
    }

    fun goPrev() {
        if (currentFlatIndex > 0) {
            flipDirection = -1
            currentFlatIndex--
        }
    }

    // 3D Page-turn drag tilt feedback
    val dragTilt by animateFloatAsState(
        targetValue = (dragAccumulator / 14f).coerceIn(-18f, 18f),
        animationSpec = tween(120),
        label = "drag_tilt"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmButtercup)
            .safeDrawingPadding()
            .testTag("book_reader_screen")
    ) {
        // Top Bar (hidden in full-screen reading mode except compact exit bar)
        if (!isFullScreen) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = {
                        onStopVoice()
                        onBack()
                    },
                    modifier = Modifier.minimumInteractiveComponentSize().testTag("reader_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                }

                Box(modifier = Modifier.weight(1f)) {
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { showChapterMenu = true }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = book.titleBn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            text = "${currentChapter.titleBn} ▼",
                            style = MaterialTheme.typography.labelMedium,
                            color = PeacockTeal,
                            maxLines = 1
                        )
                    }

                    DropdownMenu(
                        expanded = showChapterMenu,
                        onDismissRequest = { showChapterMenu = false }
                    ) {
                        book.chapters.forEachIndexed { cIdx, ch ->
                            DropdownMenuItem(
                                text = { Text(ch.titleBn) },
                                onClick = {
                                    showChapterMenu = false
                                    val target = flatEntries.indexOfFirst { it.first == cIdx }
                                    if (target >= 0) currentFlatIndex = target
                                }
                            )
                        }
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            onToggleBookmark(book.id, currentChapterIndex, currentPageIndex, currentPage.titleBn, isBookmarked)
                        },
                        modifier = Modifier.minimumInteractiveComponentSize().testTag("reader_bookmark_button")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = stringResource(R.string.cd_bookmark),
                            tint = if (isBookmarked) SaffronPrimary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = { isFullScreen = true },
                        modifier = Modifier.minimumInteractiveComponentSize().testTag("reader_fullscreen_button")
                    ) {
                        Icon(Icons.Rounded.Fullscreen, contentDescription = "Full screen")
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.End
            ) {
                FilledTonalIconButton(onClick = { isFullScreen = false }) {
                    Icon(Icons.Rounded.FullscreenExit, contentDescription = "Exit full screen")
                }
            }
        }

        // Interactive 3D Page Canvas
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp)
                .pointerInput(currentFlatIndex) {
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (dragAccumulator < -90f) goNext()
                            else if (dragAccumulator > 90f) goPrev()
                            dragAccumulator = 0f
                        },
                        onDragCancel = { dragAccumulator = 0f },
                        onHorizontalDrag = { _, dragAmount ->
                            dragAccumulator += dragAmount
                        }
                    )
                }
        ) {
            AnimatedContent(
                targetState = currentPage,
                transitionSpec = {
                    fadeIn(tween(260)) togetherWith fadeOut(tween(200))
                },
                label = "page_flip_content"
            ) { page ->
                val pageEnterTilt by animateFloatAsState(
                    targetValue = if (abs(dragTilt) > 1f) dragTilt else 0f,
                    animationSpec = tween(220),
                    label = "3d_page_turn"
                )
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = CreamPaper,
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                    shadowElevation = 8.dp,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            rotationY = pageEnterTilt
                            cameraDistance = 14f * density
                            transformOrigin = TransformOrigin(if (flipDirection >= 0) 0f else 1f, 0.5f)
                        }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Decorative Page Header + Preload badge (NOT spoken in Mode B!)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "পৃষ্ঠা ${currentFlatIndex + 1} / ${flatPages.size}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Surface(shape = RoundedCornerShape(50), color = PeacockLight) {
                                Text(
                                    text = if (preloadStatus.nextPageReady) "⚡ পরবর্তী পাতা প্রস্তুত" else "Touch words to hear",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PeacockTeal,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                )
                            }
                        }

                        // Page Illustration
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = WarmButtercup,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(165.dp)
                        ) {
                            val coverRes = when (page.drawableCoverResName) {
                                "img_rhymes_numbers" -> R.drawable.img_rhymes_numbers
                                "img_story_heritage" -> R.drawable.img_story_heritage
                                "img_welcome_children" -> R.drawable.img_welcome_children
                                else -> null
                            }
                            if (coverRes != null) {
                                Image(
                                    painter = painterResource(id = coverRes),
                                    contentDescription = page.titleBn,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(22.dp))
                                )
                            } else {
                                StorybookIllustration(
                                    visualKey = page.illustrationKey,
                                    modifier = Modifier.fillMaxSize().padding(18.dp),
                                    contentDescription = page.titleBn
                                )
                            }
                        }

                        // Hint banner clarifying Mode A vs Mode B
                        Text(
                            text = "যেকোনো শব্দ বা লাইনে স্পর্শ করলে শুধু সেটিই শোনা যাবে",
                            style = MaterialTheme.typography.labelMedium,
                            color = PeacockTeal
                        )

                        // MODE A: Individually clickable readable elements
                        page.readableElementsInOrder.forEach { element ->
                            ReadableBookElementCard(
                                element = element,
                                showEnglish = uiState.language.showEnglish(),
                                isActive = voiceState.activeElementId == element.id,
                                onTap = {
                                    onSpeakTouchElement(
                                        element.id,
                                        element.speakableText(),
                                        element.isEnglishPrimary,
                                        element.audioAssetId
                                    )
                                }
                            )
                        }

                        Spacer(Modifier.height(72.dp))
                    }
                }
            }

            // MODE B: Dedicated Bottom-Corner Full Page Narration Button + Controls
            Surface(
                shape = RoundedCornerShape(26.dp),
                color = SaffronPrimary,
                shadowElevation = 8.dp,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(14.dp)
                    .testTag("full_page_narration_bar")
            ) {
                val isPageMode = voiceState.mode == VoicePlaybackMode.PAGE_NARRATION
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (!isPageMode) {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable {
                                    val segments = currentPage.readableElementsInOrder.mapNotNull { el ->
                                        val txt = el.speakableText()
                                        if (txt.isBlank()) null
                                        else NarrationSegment(el.id, txt, el.isEnglishPrimary, el.audioAssetId)
                                    }
                                    onStartPageNarration(segments)
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("full_page_narration_button"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MenuBook,
                                contentDescription = stringResource(R.string.cd_full_page_narration),
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "পুরো পাতা শুনুন",
                                style = MaterialTheme.typography.labelLarge,
                                color = Color.White
                            )
                        }
                    } else {
                        if (voiceState.isSpeaking) {
                            IconButton(onClick = onPauseNarration, modifier = Modifier.testTag("narration_pause_button")) {
                                Icon(Icons.Rounded.Pause, contentDescription = "Pause", tint = Color.White)
                            }
                        } else if (voiceState.isPaused) {
                            IconButton(onClick = onResumeNarration, modifier = Modifier.testTag("narration_resume_button")) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = "Resume", tint = Color.White)
                            }
                        }
                        IconButton(onClick = onReplayVoice, modifier = Modifier.testTag("narration_replay_button")) {
                            Icon(Icons.Rounded.Replay, contentDescription = "Replay", tint = Color.White)
                        }
                        IconButton(onClick = onStopVoice, modifier = Modifier.testTag("narration_stop_button")) {
                            Icon(Icons.Rounded.Stop, contentDescription = "Stop", tint = Color.White)
                        }
                    }
                }
            }
        }

        // Previous / Next Page Controls
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = { goPrev() },
                enabled = currentFlatIndex > 0,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.testTag("reader_prev_button")
            ) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("আগের পাতা")
            }

            Text(
                text = "${currentFlatIndex + 1} / ${flatPages.size}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = { goNext() },
                enabled = currentFlatIndex < flatPages.lastIndex,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PeacockTeal),
                modifier = Modifier.testTag("reader_next_button")
            ) {
                Text("পরের পাতা")
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
private fun ReadableBookElementCard(
    element: LearningElement,
    showEnglish: Boolean,
    isActive: Boolean,
    onTap: () -> Unit
) {
    val bgColor = if (isActive) SaffronPrimary.copy(alpha = 0.16f) else WarmButtercup.copy(alpha = 0.55f)
    val borderColor = if (isActive) SaffronPrimary else MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = bgColor,
        border = BorderStroke(if (isActive) 2.dp else 1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onTap)
            .testTag("book_element_${element.id}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = if (isActive) SaffronPrimary else PeacockLight,
                modifier = Modifier.size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "Speak element",
                        tint = if (isActive) Color.White else PeacockTeal,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                val primaryText = element.bengaliText ?: element.englishText.orEmpty()
                when (element.elementType) {
                    ElementType.LETTER -> {
                        Text(
                            text = primaryText,
                            fontFamily = BengaliFontFamily,
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            color = SaffronPrimary,
                            textAlign = TextAlign.Start
                        )
                    }
                    ElementType.HEADING -> {
                        Text(
                            text = primaryText,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    else -> {
                        Text(
                            text = primaryText,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
                if (showEnglish && !element.englishText.isNullOrBlank() && element.englishText != element.bengaliText) {
                    Text(
                        text = element.englishText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = PeacockTeal
                    )
                }
            }
        }
    }
}
