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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.NarrationSegment
import com.example.audio.VoicePlaybackMode
import com.example.audio.VoiceUiState
import com.example.data.content.StoriesAndPoemsData
import com.example.domain.model.CulturalStory
import com.example.domain.model.PoemCategory
import com.example.domain.model.PoemItem
import com.example.domain.model.StoryCollectionType
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.components.TouchToSpeakChip
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockLight
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState

@Composable
fun StoriesScreen(
    uiState: MainAppUiState,
    voiceState: VoiceUiState,
    onBack: () -> Unit,
    onSpeakSegment: (id: String, text: String) -> Unit,
    onStartFullNarration: (List<NarrationSegment>) -> Unit,
    onPauseNarration: () -> Unit,
    onResumeNarration: () -> Unit,
    onReplayVoice: () -> Unit,
    onStopVoice: () -> Unit,
    onMarkLearned: (id: String) -> Unit,
    onOpenQuiz: () -> Unit
) {
    var selectedCollection by remember { mutableStateOf<StoryCollectionType?>(null) }
    var openedStory by remember { mutableStateOf<CulturalStory?>(null) }

    DisposableEffect(Unit) {
        onDispose { onStopVoice() }
    }

    val stories = remember(selectedCollection) {
        if (selectedCollection == null) StoriesAndPoemsData.stories
        else StoriesAndPoemsData.stories.filter { it.collection == selectedCollection }
    }

    if (openedStory != null) {
        val story = openedStory!!
        Scaffold(
            topBar = {
                ProthomTopBar(
                    titleBn = story.titleBn,
                    subtitleEn = story.characterNameBn,
                    onBack = {
                        onStopVoice()
                        openedStory = null
                    },
                    starsCount = uiState.totalStars
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = WarmButtercup,
                        modifier = Modifier.fillMaxWidth().height(150.dp)
                    ) {
                        StorybookIllustration(
                            visualKey = story.visualKey,
                            modifier = Modifier.fillMaxSize().padding(20.dp)
                        )
                    }

                    Text(
                        text = story.sourceNoteBn,
                        style = MaterialTheme.typography.labelMedium,
                        color = PeacockTeal
                    )

                    TouchToSpeakChip(
                        text = story.introBn,
                        isSpeakingThis = voiceState.activeElementId == "${story.id}_intro",
                        onClick = { onSpeakSegment("${story.id}_intro", story.introBn) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    story.storyParagraphsBn.forEachIndexed { idx, para ->
                        TouchToSpeakChip(
                            text = para,
                            isSpeakingThis = voiceState.activeElementId == "${story.id}_p$idx",
                            onClick = { onSpeakSegment("${story.id}_p$idx", para) },
                            accentColor = PeacockTeal,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = LeafGreen.copy(alpha = 0.13f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSpeakSegment("${story.id}_moral", story.moralLessonBn) }
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("গল্পের শিক্ষা", style = MaterialTheme.typography.labelLarge, color = LeafGreen)
                            Spacer(Modifier.height(4.dp))
                            Text(story.moralLessonBn, style = MaterialTheme.typography.titleMedium)
                        }
                    }

                    Button(
                        onClick = {
                            onMarkLearned(story.id)
                            onStopVoice()
                            onOpenQuiz()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PeacockTeal),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("গল্প শেষ! এবার মজার কুইজ খেলি")
                    }

                    Spacer(Modifier.height(74.dp))
                }

                // Mode B: Dedicated Bottom-Corner Full Story Narration
                StoryModeBNarrationBar(
                    voiceState = voiceState,
                    onStart = {
                        val segments = buildList {
                            add(NarrationSegment("${story.id}_intro", story.introBn, false))
                            story.storyParagraphsBn.forEachIndexed { i, p ->
                                add(NarrationSegment("${story.id}_p$i", p, false))
                            }
                            add(NarrationSegment("${story.id}_moral", story.moralLessonBn, false))
                        }
                        onStartFullNarration(segments)
                        onMarkLearned(story.id)
                    },
                    onPause = onPauseNarration,
                    onResume = onResumeNarration,
                    onReplay = onReplayVoice,
                    onStop = onStopVoice,
                    modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
                )
            }
        }
        return
    }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "গল্পের বই • সাংস্কৃতিক শিক্ষা",
                subtitleEn = "Ramayana, Mahabharata, Gita, Vedas & Moral Tales",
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .testTag("stories_screen")
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_story_heritage),
                        contentDescription = "Cultural story heritage banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCollection == null,
                            onClick = { selectedCollection = null },
                            label = { Text("সব গল্প") }
                        )
                    }
                    items(StoryCollectionType.entries) { col ->
                        FilterChip(
                            selected = selectedCollection == col,
                            onClick = { selectedCollection = col },
                            label = { Text(col.titleBn) }
                        )
                    }
                }
            }

            items(stories, key = { it.id }) { story ->
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { openedStory = story }
                        .testTag("story_card_${story.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = WarmButtercup,
                            modifier = Modifier.size(66.dp)
                        ) {
                            StorybookIllustration(story.visualKey, Modifier.fillMaxSize().padding(8.dp))
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(story.collection.titleBn, style = MaterialTheme.typography.labelMedium, color = PeacockTeal)
                            Text(story.titleBn, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(story.characterNameBn, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Icon(Icons.Rounded.AutoStories, contentDescription = null, tint = SaffronPrimary)
                    }
                }
            }
        }
    }
}

@Composable
fun PoemsScreen(
    uiState: MainAppUiState,
    voiceState: VoiceUiState,
    onBack: () -> Unit,
    onSpeakLine: (id: String, text: String, isEnglish: Boolean) -> Unit,
    onStartFullPoem: (List<NarrationSegment>) -> Unit,
    onPauseNarration: () -> Unit,
    onResumeNarration: () -> Unit,
    onReplayVoice: () -> Unit,
    onStopVoice: () -> Unit,
    onMarkLearned: (id: String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf<PoemCategory?>(null) }
    var activePoem by remember { mutableStateOf<PoemItem?>(null) }

    DisposableEffect(Unit) {
        onDispose { onStopVoice() }
    }

    val poems = remember(selectedCategory) {
        if (selectedCategory == null) StoriesAndPoemsData.poems
        else StoriesAndPoemsData.poems.filter { it.category == selectedCategory }
    }

    if (activePoem != null) {
        val poem = activePoem!!
        Scaffold(
            topBar = {
                ProthomTopBar(
                    titleBn = poem.titleBn,
                    subtitleEn = poem.authorOrSource,
                    onBack = {
                        onStopVoice()
                        activePoem = null
                    },
                    starsCount = uiState.totalStars
                )
            }
        ) { innerPadding ->
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "প্রতিটি লাইনে স্পর্শ করলে শুধু সেই লাইনটি শোনা যাবে:",
                        style = MaterialTheme.typography.labelMedium,
                        color = PeacockTeal
                    )

                    poem.lines.forEach { line ->
                        TouchToSpeakChip(
                            text = line.text,
                            subtext = if (uiState.language.showEnglish()) "${line.meaningBn} (${line.meaningEn})" else line.meaningBn,
                            isSpeakingThis = voiceState.activeElementId == line.id,
                            onClick = { onSpeakLine(line.id, line.text, line.isEnglish) },
                            modifier = Modifier.fillMaxWidth().testTag("poem_line_${line.id}")
                        )
                    }

                    Spacer(Modifier.height(74.dp))
                }

                StoryModeBNarrationBar(
                    voiceState = voiceState,
                    onStart = {
                        val segments = poem.lines.map { NarrationSegment(it.id, it.text, it.isEnglish) }
                        onStartFullPoem(segments)
                        onMarkLearned(poem.id)
                    },
                    onPause = onPauseNarration,
                    onResume = onResumeNarration,
                    onReplay = onReplayVoice,
                    onStop = onStopVoice,
                    modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
                )
            }
        }
        return
    }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "কবিতা ও ছড়ার আসর",
                subtitleEn = "Bengali & English Poems (Line-by-Line Audio)",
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize().testTag("poems_screen")
        ) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text("সব ছড়া") }
                        )
                    }
                    items(PoemCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat.titleBn) }
                        )
                    }
                }
            }

            items(poems, key = { it.id }) { poem ->
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { activePoem = poem }
                        .testTag("poem_card_${poem.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = PeacockLight,
                            modifier = Modifier.size(62.dp)
                        ) {
                            StorybookIllustration(poem.visualKey, Modifier.fillMaxSize().padding(8.dp))
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(poem.category.titleBn, style = MaterialTheme.typography.labelMedium, color = PeacockTeal)
                            Text(poem.titleBn, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(poem.authorOrSource, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryModeBNarrationBar(
    voiceState: VoiceUiState,
    onStart: () -> Unit,
    onPause: () -> Unit,
    onResume: () -> Unit,
    onReplay: () -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = SaffronPrimary,
        shadowElevation = 8.dp,
        modifier = modifier
    ) {
        val isPageMode = voiceState.mode == VoicePlaybackMode.PAGE_NARRATION
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (!isPageMode) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(onClick = onStart)
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("পুরোটা শুনুন", style = MaterialTheme.typography.labelLarge, color = Color.White)
                }
            } else {
                if (voiceState.isSpeaking) {
                    IconButton(onClick = onPause) { Icon(Icons.Rounded.Pause, contentDescription = "Pause", tint = Color.White) }
                } else if (voiceState.isPaused) {
                    IconButton(onClick = onResume) { Icon(Icons.Rounded.PlayArrow, contentDescription = "Resume", tint = Color.White) }
                }
                IconButton(onClick = onReplay) { Icon(Icons.Rounded.Replay, contentDescription = "Replay", tint = Color.White) }
                IconButton(onClick = onStop) { Icon(Icons.Rounded.Stop, contentDescription = "Stop", tint = Color.White) }
            }
        }
    }
}
