package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.VoiceUiState
import com.example.data.content.NumbersData
import com.example.domain.model.AgeGroup
import com.example.domain.model.NumberItem
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.components.TouchToSpeakChip
import com.example.ui.theme.AmberWarm
import com.example.ui.theme.BengaliFontFamily
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockLight
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NumbersScreen(
    uiState: MainAppUiState,
    voiceState: VoiceUiState,
    onBack: () -> Unit,
    onSpeakItem: (id: String, text: String, isEnglish: Boolean) -> Unit,
    onMarkLearned: (itemId: String) -> Unit,
    onOpenTracing: (glyph: String) -> Unit
) {
    val ranges = listOf(1..20, 21..40, 41..60, 61..80, 81..100)
    var selectedRangeIndex by remember { mutableIntStateOf(0) }
    var activeNumber by remember { mutableStateOf<NumberItem?>(null) }

    val currentNumbers = remember(selectedRangeIndex) {
        val r = ranges[selectedRangeIndex]
        NumbersData.numbers1To100.filter { it.value in r }
    }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "সংখ্যা শিক্ষা • ১–১০০",
                subtitleEn = "Bengali & English Numbers 1–100",
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
                .testTag("numbers_screen")
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(ranges) { idx, range ->
                    FilterChip(
                        selected = selectedRangeIndex == idx,
                        onClick = { selectedRangeIndex = idx },
                        label = {
                            Text("${NumbersData.toBengaliDigits(range.first)}–${NumbersData.toBengaliDigits(range.last)} (${range.first}–${range.last})")
                        },
                        modifier = Modifier.testTag("num_range_$idx")
                    )
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 104.dp),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 6.dp,
                    bottom = innerPadding.calculateBottomPadding() + 24.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(currentNumbers, key = { it.value }) { item ->
                    val itemId = "num_${item.value}"
                    val isLearned = itemId in uiState.learnedItemIds
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isLearned) LeafGreen.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            if (isLearned) 1.5.dp else 1.dp,
                            if (isLearned) LeafGreen else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .height(122.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .clickable {
                                activeNumber = item
                                onSpeakItem(itemId, "${item.bengaliName}, ${item.englishName}", false)
                            }
                            .testTag("number_card_${item.value}")
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = item.bengaliDigits,
                                fontFamily = BengaliFontFamily,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = PeacockTeal
                            )
                            Text(
                                text = "${item.value} • ${item.bengaliName}",
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1
                            )
                            Text(
                                text = item.englishName,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }

    activeNumber?.let { num ->
        val itemId = "num_${num.value}"
        val isLearned = itemId in uiState.learnedItemIds
        ModalBottomSheet(onDismissRequest = { activeNumber = null }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "${num.bengaliDigits}  (${num.value})",
                            fontFamily = BengaliFontFamily,
                            fontSize = 46.sp,
                            fontWeight = FontWeight.Bold,
                            color = PeacockTeal
                        )
                        Text(
                            text = "${num.bengaliName} — ${num.englishName}",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                    Surface(shape = RoundedCornerShape(18.dp), color = WarmButtercup, modifier = Modifier.size(72.dp)) {
                        StorybookIllustration(visualKey = num.visualKey, modifier = Modifier.fillMaxSize().padding(10.dp))
                    }
                }

                // Visual Counting Objects (up to 20 shown individually, or tens groups for larger numbers)
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = PeacockLight.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "গণনা করো: ${num.countingObjectBn} (${num.countingObjectEn})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val displayCount = num.value.coerceAtMost(20)
                            repeat(displayCount) {
                                StorybookIllustration(
                                    visualKey = num.visualKey,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                            if (num.value > 20) {
                                Text(
                                    text = "+ আরও ${NumbersData.toBengaliDigits(num.value - 20)}টি",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = PeacockTeal,
                                    modifier = Modifier.align(Alignment.CenterVertically)
                                )
                            }
                        }
                    }
                }

                TouchToSpeakChip(
                    text = "${num.bengaliName} — ${num.countingObjectBn}",
                    isSpeakingThis = voiceState.activeElementId == "${itemId}_bn",
                    onClick = { onSpeakItem("${itemId}_bn", "${num.bengaliName}। ${num.countingObjectBn}", false) },
                    modifier = Modifier.fillMaxWidth()
                )

                TouchToSpeakChip(
                    text = "${num.englishName} — ${num.countingObjectEn}",
                    isSpeakingThis = voiceState.activeElementId == "${itemId}_en",
                    onClick = { onSpeakItem("${itemId}_en", "${num.englishName}, ${num.countingObjectEn}", true) },
                    accentColor = PeacockTeal,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = {
                            val glyph = num.bengaliDigits
                            activeNumber = null
                            onOpenTracing(glyph)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.Brush, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("সংখ্যা লিখো")
                    }
                    Button(
                        onClick = { onMarkLearned(itemId) },
                        colors = ButtonDefaults.buttonColors(containerColor = if (isLearned) LeafGreen else PeacockTeal),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isLearned) "শেখা হয়েছে ★" else "শিখেছি!")
                    }
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

private enum class MathTopic(val titleBn: String) {
    ADDITION("যোগ (+)"),
    SUBTRACTION("বিয়োগ (-)"),
    COMPARISON("ছোট ও বড় (< >)"),
    SEQUENCE("ধারা ও প্যাটার্ন")
}

private data class MathProblem(
    val leftCount: Int,
    val rightCount: Int,
    val operator: String,
    val visualKey: String,
    val promptBn: String,
    val options: List<String>,
    val correctOption: String,
    val explanationBn: String
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MathLabScreen(
    uiState: MainAppUiState,
    onBack: () -> Unit,
    onSpeakText: (id: String, text: String) -> Unit,
    onEarnedStar: (id: String) -> Unit
) {
    var topic by remember { mutableStateOf(MathTopic.ADDITION) }
    var problemSeed by remember { mutableIntStateOf(0) }
    var selectedOption by remember(topic, problemSeed) { mutableStateOf<String?>(null) }

    val problem = remember(topic, problemSeed, uiState.ageGroup) {
        val maxBase = when (uiState.ageGroup) {
            AgeGroup.AGE_2_3 -> 3
            AgeGroup.AGE_4_5 -> 5
            AgeGroup.AGE_6_8 -> 9
        }
        val a = (problemSeed % maxBase) + 1
        val b = ((problemSeed + 1) % maxBase) + 1
        when (topic) {
            MathTopic.ADDITION -> {
                val sum = a + b
                val correct = NumbersData.toBengaliDigits(sum)
                val opts = listOf(sum, sum + 1, (sum - 1).coerceAtLeast(1), sum + 2)
                    .distinct()
                    .take(4)
                    .sorted()
                    .map { NumbersData.toBengaliDigits(it) }
                MathProblem(
                    a, b, "+", "apple",
                    "${NumbersData.toBengaliDigits(a)}টি আপেল + ${NumbersData.toBengaliDigits(b)}টি আপেল = কয়টি?",
                    opts, correct,
                    "${NumbersData.toBengaliDigits(a)} + ${NumbersData.toBengaliDigits(b)} = $correct"
                )
            }
            MathTopic.SUBTRACTION -> {
                val big = a + b
                val diff = big - a
                val correct = NumbersData.toBengaliDigits(diff)
                val opts = listOf(diff, diff + 1, diff + 2, (diff - 1).coerceAtLeast(0))
                    .distinct()
                    .take(4)
                    .sorted()
                    .map { NumbersData.toBengaliDigits(it) }
                MathProblem(
                    big, a, "-", "mango",
                    "${NumbersData.toBengaliDigits(big)}টি আম থেকে ${NumbersData.toBengaliDigits(a)}টি সরিয়ে নিলে কয়টি থাকে?",
                    opts, correct,
                    "${NumbersData.toBengaliDigits(big)} - ${NumbersData.toBengaliDigits(a)} = $correct"
                )
            }
            MathTopic.COMPARISON -> {
                val left = a + 1
                val right = b
                val prompt = "কোন সংখ্যাটি বড়? (${NumbersData.toBengaliDigits(left)} না ${NumbersData.toBengaliDigits(right)})"
                val larger = maxOf(left, right)
                val correct = NumbersData.toBengaliDigits(larger)
                MathProblem(
                    left, right, "vs", "star",
                    prompt,
                    listOf(NumbersData.toBengaliDigits(left), NumbersData.toBengaliDigits(right), "সমান")
                        .distinct(),
                    if (left == right) "সমান" else correct,
                    if (left == right) "দুই পাশেই সমান তারা আছে!" else "$correct সংখ্যাটি বড়।"
                )
            }
            MathTopic.SEQUENCE -> {
                val start = a
                val next = start + 3
                val seqText = "${NumbersData.toBengaliDigits(start)}, ${NumbersData.toBengaliDigits(start + 1)}, ${NumbersData.toBengaliDigits(start + 2)}, ?"
                val correct = NumbersData.toBengaliDigits(next)
                val opts = listOf(next, next + 1, next + 2, (next - 1).coerceAtLeast(1))
                    .distinct()
                    .sorted()
                    .map { NumbersData.toBengaliDigits(it) }
                MathProblem(
                    start, 1, "→", "flower",
                    "ধারাটি সম্পূর্ণ করো: $seqText",
                    opts, correct,
                    "পরপর এক এক করে বাড়ছে, তাই পরের সংখ্যাটি $correct!"
                )
            }
        }
    }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "গণিত ও মজার হিসাব",
                subtitleEn = "Age-Adaptive Visual Math (${uiState.ageGroup.bengaliLabel})",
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
                .testTag("math_screen"),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(MathTopic.entries.size) { idx ->
                    val t = MathTopic.entries[idx]
                    FilterChip(
                        selected = topic == t,
                        onClick = { topic = t },
                        label = { Text(t.titleBn) }
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(26.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    TouchToSpeakChip(
                        text = problem.promptBn,
                        isSpeakingThis = false,
                        onClick = { onSpeakText("math_q_$problemSeed", problem.promptBn) },
                        accentColor = AmberWarm,
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Visual object demonstration
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(shape = RoundedCornerShape(16.dp), color = WarmButtercup, modifier = Modifier.weight(1f)) {
                            FlowRow(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                repeat(problem.leftCount.coerceAtMost(10)) {
                                    StorybookIllustration(problem.visualKey, Modifier.size(28.dp))
                                }
                            }
                        }
                        Text(
                            text = " ${problem.operator} ",
                            style = MaterialTheme.typography.headlineLarge,
                            color = SaffronPrimary
                        )
                        Surface(shape = RoundedCornerShape(16.dp), color = WarmButtercup, modifier = Modifier.weight(1f)) {
                            FlowRow(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                repeat(problem.rightCount.coerceAtMost(10)) {
                                    StorybookIllustration(problem.visualKey, Modifier.size(28.dp))
                                }
                            }
                        }
                    }

                    // Options
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        problem.options.forEach { opt ->
                            val isSelected = selectedOption == opt
                            val isCorrect = opt == problem.correctOption
                            val btnColor = when {
                                selectedOption == null -> MaterialTheme.colorScheme.primaryContainer
                                isSelected && isCorrect -> LeafGreen
                                isSelected && !isCorrect -> Color(0xFFE53935)
                                isCorrect -> LeafGreen.copy(alpha = 0.7f)
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                            Button(
                                onClick = {
                                    selectedOption = opt
                                    if (isCorrect) {
                                        onEarnedStar("math_${topic.name}_$problemSeed")
                                        onSpeakText("math_ok", "দারুণ! সঠিক উত্তর।")
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = btnColor,
                                    contentColor = if (selectedOption != null && (isSelected || isCorrect)) Color.White else MaterialTheme.colorScheme.onBackground
                                ),
                                shape = RoundedCornerShape(18.dp),
                                modifier = Modifier.weight(1f).height(56.dp)
                            ) {
                                Text(opt, style = MaterialTheme.typography.titleLarge)
                            }
                        }
                    }

                    if (selectedOption != null) {
                        Text(
                            text = problem.explanationBn,
                            style = MaterialTheme.typography.titleMedium,
                            color = if (selectedOption == problem.correctOption) LeafGreen else SaffronPrimary
                        )
                        OutlinedButton(
                            onClick = { problemSeed++ },
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("পরের অঙ্ক দেখি →")
                        }
                    }
                }
            }
        }
    }
}
