package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.BengaliAlphabetData
import com.example.data.content.EnglishAlphabetData
import com.example.data.content.NumbersData
import com.example.data.content.QuizData
import com.example.data.content.WorldVocabularyData
import com.example.domain.model.AgeGroup
import com.example.domain.model.GameId
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.components.TracingSlateCanvas
import com.example.ui.theme.BengaliFontFamily
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockLight
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.RoyalIndigo
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.StarGold
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState

@Composable
fun GamesHubScreen(
    initialGameId: String? = null,
    initialTraceGlyph: String? = null,
    uiState: MainAppUiState,
    onBack: () -> Unit,
    onSpeakText: (id: String, text: String, isEnglish: Boolean) -> Unit,
    onRecordGameScore: (gameId: String, score: Int, level: Int, stars: Int) -> Unit
) {
    var activeGame by remember(initialGameId) {
        mutableStateOf(GameId.entries.find { it.id == initialGameId })
    }

    if (activeGame != null) {
        PlayableGameScreen(
            game = activeGame!!,
            initialTraceGlyph = initialTraceGlyph,
            uiState = uiState,
            onBack = { activeGame = null },
            onSpeakText = onSpeakText,
            onRecordGameScore = onRecordGameScore
        )
        return
    }

    val progressMap = uiState.gameProgress.associateBy { it.gameId }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "খেলার আসর • ১২টি শিক্ষামূলক খেলা",
                subtitleEn = "Offline Educational Games (${uiState.ageGroup.bengaliLabel})",
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 165.dp),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 24.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .testTag("games_hub_screen")
        ) {
            items(GameId.entries, key = { it.id }) { game ->
                val gp = progressMap[game.id]
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .height(152.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { activeGame = game }
                        .testTag("game_card_${game.id}")
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(shape = RoundedCornerShape(12.dp), color = PeacockLight, modifier = Modifier.size(38.dp)) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.Extension, contentDescription = null, tint = PeacockTeal)
                                }
                            }
                            if (gp != null && gp.starsEarned > 0) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Rounded.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(16.dp))
                                    Text(" ${gp.starsEarned}", style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        }

                        Column {
                            Text(game.titleBn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1)
                            if (uiState.language.showEnglish()) {
                                Text(game.titleEn, style = MaterialTheme.typography.labelMedium, color = PeacockTeal, maxLines = 1)
                            }
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = game.descriptionBn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PlayableGameScreen(
    game: GameId,
    initialTraceGlyph: String?,
    uiState: MainAppUiState,
    onBack: () -> Unit,
    onSpeakText: (id: String, text: String, isEnglish: Boolean) -> Unit,
    onRecordGameScore: (gameId: String, score: Int, level: Int, stars: Int) -> Unit
) {
    var level by remember(game) { mutableIntStateOf(1) }
    var score by remember(game) { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = game.titleBn,
                subtitleEn = "লেভেল $level • স্কোর: $score",
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(16.dp)
                .testTag("active_game_${game.id}"),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(game.descriptionBn, style = MaterialTheme.typography.titleMedium, color = PeacockTeal)

            when (game) {
                GameId.ALPHABET_TRACING -> {
                    val glyphs = remember { listOf("অ", "আ", "ই", "ক", "খ", "গ", "র", "স", "A", "B", "K", "R") }
                    var selectedGlyph by remember(initialTraceGlyph) {
                        mutableStateOf(initialTraceGlyph?.takeIf { it.isNotBlank() } ?: glyphs.first())
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(glyphs) { g ->
                            FilterChip(
                                selected = selectedGlyph == g,
                                onClick = { selectedGlyph = g },
                                label = { Text(g, fontSize = 18.sp) }
                            )
                        }
                    }
                    TracingSlateCanvas(
                        guideGlyph = selectedGlyph,
                        onCompletedPractice = {
                            score += 10
                            onRecordGameScore(game.id, score, level, 2)
                            onSpeakText("trace_ok", "দারুণ হয়েছে!", false)
                        }
                    )
                }

                GameId.NUMBER_TRACING -> {
                    val glyphs = remember { listOf("১", "২", "৩", "৪", "৫", "৬", "৭", "৮", "৯", "1", "2", "3") }
                    var selectedGlyph by remember(initialTraceGlyph) {
                        mutableStateOf(initialTraceGlyph?.takeIf { it.isNotBlank() } ?: glyphs.first())
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(glyphs) { g ->
                            FilterChip(
                                selected = selectedGlyph == g,
                                onClick = { selectedGlyph = g },
                                label = { Text(g, fontSize = 18.sp) }
                            )
                        }
                    }
                    TracingSlateCanvas(
                        guideGlyph = selectedGlyph,
                        onCompletedPractice = {
                            score += 10
                            onRecordGameScore(game.id, score, level, 2)
                            onSpeakText("trace_num_ok", "খুব সুন্দর লিখেছ!", false)
                        }
                    )
                }

                GameId.MEMORY_CARDS -> {
                    MemoryCardsGameView(
                        ageGroup = uiState.ageGroup,
                        level = level,
                        onWin = {
                            score += 20
                            onRecordGameScore(game.id, score, level, 3)
                            onSpeakText("mem_win", "শাবাশ! সব জোড়া খুঁজে পেয়েছ!", false)
                        },
                        onNextLevel = { level++ },
                        onRestart = { level = 1; score = 0 }
                    )
                }

                GameId.PICTURE_JIGSAW -> {
                    PictureJigsawGameView(
                        level = level,
                        onSolved = {
                            score += 20
                            onRecordGameScore(game.id, score, level, 3)
                            onSpeakText("jig_win", "দারুণ! ছবিটি সম্পূর্ণ হয়েছে!", false)
                        },
                        onNextLevel = { level++ }
                    )
                }

                GameId.FIND_LETTER -> {
                    FindLetterGameView(
                        level = level,
                        onSuccess = {
                            score += 10
                            onRecordGameScore(game.id, score, level, 2)
                            onSpeakText("find_ok", "সঠিক বর্ণ খুঁজে পেয়েছ!", false)
                        },
                        onNextLevel = { level++ }
                    )
                }

                else -> {
                    // Round-based matching / counting / listening / story game engine
                    RoundMatchGameView(
                        game = game,
                        ageGroup = uiState.ageGroup,
                        level = level,
                        onSpeakText = onSpeakText,
                        onCorrect = {
                            score += 10
                            onRecordGameScore(game.id, score, level, (score / 10).coerceIn(1, 3))
                        },
                        onNextLevel = { level++ },
                        onRestart = { level = 1; score = 0 }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RoundMatchGameView(
    game: GameId,
    ageGroup: AgeGroup,
    level: Int,
    onSpeakText: (id: String, text: String, isEnglish: Boolean) -> Unit,
    onCorrect: () -> Unit,
    onNextLevel: () -> Unit,
    onRestart: () -> Unit
) {
    var selected by remember(game, level) { mutableStateOf<String?>(null) }

    val roundData = remember(game, level, ageGroup) {
        when (game) {
            GameId.BENGALI_LETTER_MATCH -> {
                val pool = BengaliAlphabetData.vowels + BengaliAlphabetData.consonants.take(12)
                val target = pool[(level - 1) % pool.size]
                val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
                val opts = (listOf(target) + distractors).shuffled()
                Triple(
                    "ছবি ও শব্দ '${target.exampleWordBn.substringBefore(" /")}' কোন বর্ণের সাথে মেলে?",
                    target.visualKey to target.character,
                    opts.map { it.character to it.character }
                )
            }
            GameId.ENGLISH_LETTER_MATCH -> {
                val pool = EnglishAlphabetData.letters
                val target = pool[(level - 1) % pool.size]
                val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
                val opts = (listOf(target) + distractors).shuffled()
                Triple(
                    "বড় অক্ষর '${target.capital}'-এর ছোট হাতের অক্ষর কোনটি?",
                    target.visualKey to target.small,
                    opts.map { it.small to it.small }
                )
            }
            GameId.PICTURE_WORD_MATCH -> {
                val pool = WorldVocabularyData.items.filter { it.visualKey != "color_swatch" }
                val target = pool[(level - 1) % pool.size]
                val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
                val opts = (listOf(target) + distractors).shuffled()
                Triple(
                    "ছবিটি দেখে সঠিক শব্দটি বেছে নাও:",
                    target.visualKey to target.nameBn,
                    opts.map { it.nameBn to it.nameBn }
                )
            }
            GameId.NUMBER_MATCH -> {
                val maxN = if (ageGroup == AgeGroup.AGE_2_3) 10 else if (ageGroup == AgeGroup.AGE_4_5) 30 else 100
                val target = NumbersData.numbers1To100[(level - 1) % maxN]
                val distractors = NumbersData.numbers1To100.take(maxN).filter { it.value != target.value }.shuffled().take(3)
                val opts = (listOf(target) + distractors).shuffled()
                Triple(
                    "বাংলা '${target.bengaliDigits}' (${target.bengaliName}) এর ইংরেজি সংখ্যা কোনটি?",
                    target.visualKey to "${target.value} (${target.englishName})",
                    opts.map { "${it.value} (${it.englishName})" to "${it.value} (${it.englishName})" }
                )
            }
            GameId.COUNT_OBJECTS -> {
                val maxCount = if (ageGroup == AgeGroup.AGE_2_3) 5 else 9
                val count = ((level - 1) % maxCount) + 1
                val bnCount = NumbersData.toBengaliDigits(count)
                val opts = listOf(count, count + 1, (count - 1).coerceAtLeast(1), count + 2)
                    .distinct()
                    .sorted()
                    .map { NumbersData.toBengaliDigits(it) to NumbersData.toBengaliDigits(it) }
                Triple("COUNT:$count", "apple" to bnCount, opts)
            }
            GameId.LISTEN_SELECT -> {
                val pool = BengaliAlphabetData.vowels.take(6) + BengaliAlphabetData.consonants.take(6)
                val target = pool[(level - 1) % pool.size]
                val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
                val opts = (listOf(target) + distractors).shuffled()
                Triple(
                    "AUDIO:${target.character}",
                    target.visualKey to target.character,
                    opts.map { it.character to it.character }
                )
            }
            else -> { // STORY_QUIZ_GAME
                val questions = QuizData.questionsForAge(ageGroup)
                val q = questions[(level - 1) % questions.size]
                val correct = q.options.first { it.id == q.correctOptionId }
                Triple(
                    q.promptBn,
                    "book" to correct.labelBn,
                    q.options.map { it.labelBn to it.labelBn }
                )
            }
        }
    }

    val promptRaw = roundData.first
    val (visualKey, correctAnswer) = roundData.second
    val options = roundData.third

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (promptRaw.startsWith("COUNT:")) {
                val count = promptRaw.removePrefix("COUNT:").toIntOrNull() ?: 3
                Text("নিচের জিনিসগুলো গুনে সঠিক সংখ্যা বেছে নাও:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Surface(shape = RoundedCornerShape(18.dp), color = WarmButtercup, modifier = Modifier.fillMaxWidth()) {
                    FlowRow(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        repeat(count) {
                            StorybookIllustration("apple", Modifier.size(38.dp))
                        }
                    }
                }
            } else if (promptRaw.startsWith("AUDIO:")) {
                val spoken = promptRaw.removePrefix("AUDIO:")
                Text("উচ্চারণটি শুনে সঠিক বর্ণ বেছে নাও:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Button(
                    onClick = { onSpeakText("listen_$level", spoken, false) },
                    colors = ButtonDefaults.buttonColors(containerColor = PeacockTeal)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("শব্দ শোনো")
                }
            } else {
                Text(promptRaw, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
                Surface(shape = RoundedCornerShape(20.dp), color = WarmButtercup, modifier = Modifier.size(96.dp)) {
                    StorybookIllustration(visualKey, Modifier.fillMaxSize().padding(12.dp))
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                options.chunked(2).forEach { rowOpts ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        rowOpts.forEach { (id, label) ->
                            val isSelected = selected == id
                            val isRight = id == correctAnswer
                            val bg = when {
                                selected == null -> MaterialTheme.colorScheme.primaryContainer
                                isSelected && isRight -> LeafGreen
                                isSelected && !isRight -> Color(0xFFE53935)
                                isRight -> LeafGreen.copy(alpha = 0.7f)
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                            Button(
                                onClick = {
                                    if (selected == null) {
                                        selected = id
                                        if (isRight) {
                                            onCorrect()
                                            onSpeakText("game_ok", "দারুণ হয়েছে!", false)
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = bg,
                                    contentColor = if (selected != null && (isSelected || isRight)) Color.White else MaterialTheme.colorScheme.onBackground
                                ),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.weight(1f).height(56.dp)
                            ) {
                                Text(label, style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                }
            }

            if (selected != null) {
                Text(
                    text = if (selected == correctAnswer) "শাবাশ! সঠিক উত্তর ★" else "সঠিক উত্তর: $correctAnswer — আবার চেষ্টা করো!",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (selected == correctAnswer) LeafGreen else SaffronPrimary
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = onRestart) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text("শুরু থেকে")
                    }
                    Button(onClick = onNextLevel, colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary)) {
                        Text("পরের ধাপ →")
                    }
                }
            }
        }
    }
}

private data class MemoryCardState(
    val id: Int,
    val symbol: String,
    val isFaceUp: Boolean = false,
    val isMatched: Boolean = false
)

@Composable
private fun MemoryCardsGameView(
    ageGroup: AgeGroup,
    level: Int,
    onWin: () -> Unit,
    onNextLevel: () -> Unit,
    onRestart: () -> Unit
) {
    val pairCount = if (ageGroup == AgeGroup.AGE_2_3) 3 else 4
    val baseSymbols = remember(level, pairCount) {
        val pool = listOf("অ", "আ", "ক", "গ", "১", "৫", "★", "✿").take(pairCount)
        (pool + pool).shuffled().mapIndexed { idx, sym -> MemoryCardState(idx, sym) }
    }
    val cards = remember(baseSymbols) { mutableStateListOf<MemoryCardState>().apply { addAll(baseSymbols) } }
    var firstIndex by remember(baseSymbols) { mutableStateOf<Int?>(null) }
    var mismatchPair by remember(baseSymbols) { mutableStateOf<Pair<Int, Int>?>(null) }
    var won by remember(baseSymbols) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        val cols = if (pairCount == 3) 3 else 4
        cards.chunked(cols).forEachIndexed { rowIdx, row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEachIndexed { colIdx, card ->
                    val index = rowIdx * cols + colIdx
                    val revealed = card.isFaceUp || card.isMatched
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = when {
                            card.isMatched -> LeafGreen.copy(alpha = 0.2f)
                            revealed -> WarmButtercup
                            else -> RoyalIndigo
                        },
                        border = BorderStroke(2.dp, if (card.isMatched) LeafGreen else RoyalIndigo),
                        modifier = Modifier
                            .weight(1f)
                            .height(84.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable(enabled = !revealed && !won) {
                                // Clear previous mismatch if any
                                mismatchPair?.let { (a, b) ->
                                    cards[a] = cards[a].copy(isFaceUp = false)
                                    cards[b] = cards[b].copy(isFaceUp = false)
                                    mismatchPair = null
                                }
                                cards[index] = cards[index].copy(isFaceUp = true)
                                val prev = firstIndex
                                if (prev == null) {
                                    firstIndex = index
                                } else {
                                    firstIndex = null
                                    if (cards[prev].symbol == cards[index].symbol) {
                                        cards[prev] = cards[prev].copy(isMatched = true)
                                        cards[index] = cards[index].copy(isMatched = true)
                                        if (cards.all { it.isMatched }) {
                                            won = true
                                            onWin()
                                        }
                                    } else {
                                        mismatchPair = prev to index
                                    }
                                }
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = if (revealed) card.symbol else "?",
                                fontFamily = BengaliFontFamily,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (revealed) SaffronPrimary else Color.White
                            )
                        }
                    }
                }
            }
        }

        if (won) {
            Text("শাবাশ! সব কার্ড মিলিয়ে ফেলেছ!", style = MaterialTheme.typography.titleLarge, color = LeafGreen)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = onRestart) { Text("আবার খেলি") }
                Button(onClick = onNextLevel) { Text("পরের লেভেল →") }
            }
        }
    }
}

@Composable
private fun PictureJigsawGameView(
    level: Int,
    onSolved: () -> Unit,
    onNextLevel: () -> Unit
) {
    val tileColors = listOf(SaffronPrimary, PeacockTeal, StarGold, LeafGreen)
    val tileLabels = listOf("ক (১)", "খ (২)", "গ (৩)", "ঘ (৪)")
    val initialOrder = remember(level) { listOf(2, 0, 3, 1) }
    val currentOrder = remember(level) { mutableStateListOf<Int>().apply { addAll(initialOrder) } }
    var selectedSlot by remember(level) { mutableStateOf<Int?>(null) }
    var solved by remember(level) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("টুকরোগুলোতে স্পর্শ করে ১ → ২ → ৩ → ৪ ক্রমে সাজাও:", style = MaterialTheme.typography.bodyLarge)

        for (row in 0..1) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                for (col in 0..1) {
                    val slot = row * 2 + col
                    val pieceIndex = currentOrder[slot]
                    val isPicked = selectedSlot == slot
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = tileColors[pieceIndex].copy(alpha = 0.22f),
                        border = BorderStroke(if (isPicked) 3.dp else 1.5.dp, if (isPicked) SaffronPrimary else tileColors[pieceIndex]),
                        modifier = Modifier
                            .weight(1f)
                            .height(110.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(enabled = !solved) {
                                val prev = selectedSlot
                                if (prev == null) {
                                    selectedSlot = slot
                                } else {
                                    val tmp = currentOrder[prev]
                                    currentOrder[prev] = currentOrder[slot]
                                    currentOrder[slot] = tmp
                                    selectedSlot = null
                                    if (currentOrder.toList() == listOf(0, 1, 2, 3)) {
                                        solved = true
                                        onSolved()
                                    }
                                }
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Canvas(modifier = Modifier.fillMaxSize().padding(12.dp)) {
                                drawCircle(
                                    color = tileColors[pieceIndex],
                                    radius = size.minDimension * 0.28f,
                                    center = Offset(size.width / 2f, size.height * 0.36f)
                                )
                            }
                            Text(
                                text = tileLabels[pieceIndex],
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 10.dp)
                            )
                        }
                    }
                }
            }
        }

        if (solved) {
            Text("অসাধারণ! ধাঁধা মিলে গেছে ★", style = MaterialTheme.typography.titleLarge, color = LeafGreen)
            Button(onClick = onNextLevel) { Text("পরের ধাঁধা →") }
        }
    }
}

@Composable
private fun FindLetterGameView(
    level: Int,
    onSuccess: () -> Unit,
    onNextLevel: () -> Unit
) {
    val letters = remember { listOf("অ", "আ", "ই", "ক", "খ", "গ", "চ", "জ", "ত", "ন", "প", "ম") }
    val target = letters[(level - 1) % letters.size]
    val grid = remember(level) {
        val distractors = letters.filter { it != target }.shuffled().take(8)
        (distractors + target).shuffled()
    }
    var found by remember(level) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(shape = RoundedCornerShape(18.dp), color = PeacockLight, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "খুঁজে বের করো:  $target",
                fontFamily = BengaliFontFamily,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = PeacockTeal,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(14.dp)
            )
        }

        grid.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { glyph ->
                    val isTarget = glyph == target
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = if (found && isTarget) LeafGreen else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .weight(1f)
                            .height(78.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable(enabled = !found) {
                                if (isTarget) {
                                    found = true
                                    onSuccess()
                                }
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = glyph,
                                fontFamily = BengaliFontFamily,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (found && isTarget) Color.White else SkyBlue
                            )
                        }
                    }
                }
            }
        }

        if (found) {
            Button(onClick = onNextLevel, colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary)) {
                Text("পরের বর্ণ খুঁজি →")
            }
        }
    }
}
