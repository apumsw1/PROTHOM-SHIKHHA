package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.VoiceUiState
import com.example.data.local.DownloadRecordEntity
import com.example.data.local.ParentSettingsEntity
import com.example.domain.model.AgeGroup
import com.example.domain.model.LearningLanguage
import com.example.ui.components.ProthomTopBar
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronPrimary
import com.example.ui.viewmodel.MainAppUiState
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ParentModeScreen(
    uiState: MainAppUiState,
    voiceState: VoiceUiState,
    onBack: () -> Unit,
    onUpdateSettings: ((ParentSettingsEntity) -> ParentSettingsEntity) -> Unit,
    onTestVoice: (text: String, isEnglish: Boolean) -> Unit,
    onDownloadAll: () -> Unit,
    onStartOrResumeDownload: (DownloadRecordEntity) -> Unit,
    onPauseDownload: (DownloadRecordEntity) -> Unit,
    onCancelDownload: (DownloadRecordEntity) -> Unit,
    onDeleteDownload: (DownloadRecordEntity) -> Unit,
    onVerifyPack: (DownloadRecordEntity) -> Boolean,
    onResetProgress: () -> Unit
) {
    var unlocked by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }
    var confirmReset by remember { mutableStateOf(false) }
    var deleteCandidate by remember { mutableStateOf<DownloadRecordEntity?>(null) }
    var verifyBanner by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "অভিভাবক মোড • Parent Mode",
                subtitleEn = "Settings, Voice & Offline Download Manager",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        if (!unlocked) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp)
                    .testTag("parent_pin_gate"),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.Lock, contentDescription = null, tint = SaffronPrimary, modifier = Modifier.size(44.dp))
                        Text("অভিভাবক পিন দিন", style = MaterialTheme.typography.headlineMedium)
                        Text(
                            text = "শিশুদের সুরক্ষার জন্য সেটিংস ও ডাউনলোড পিন দ্বারা সুরক্ষিত। (ডিফল্ট পিন: 1234)",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        OutlinedTextField(
                            value = pinInput,
                            onValueChange = { if (it.length <= 6) { pinInput = it; pinError = false } },
                            label = { Text("৪ সংখ্যার পিন (PIN)") },
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            isError = pinError,
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("parent_pin_input")
                        )
                        if (pinError) {
                            Text("ভুল পিন! আবার চেষ্টা করুন।", color = Color(0xFFE53935), style = MaterialTheme.typography.labelLarge)
                        }
                        Button(
                            onClick = {
                                if (pinInput == uiState.settings.parentPin) {
                                    unlocked = true
                                } else {
                                    pinError = true
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary),
                            modifier = Modifier.fillMaxWidth().testTag("parent_unlock_button")
                        ) {
                            Text("প্রবেশ করুন • Unlock")
                        }
                    }
                }
            }
            return@Scaffold
        }

        val totalBytes = uiState.downloads.sumOf { it.totalBytes }
        val usedBytes = uiState.downloads.filter { it.status == "COMPLETED" }.sumOf { it.totalBytes }
        val usedMb = (usedBytes / 1_000_000.0)
        val totalMb = (totalBytes / 1_000_000.0)

        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 28.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize().testTag("parent_settings_screen")
        ) {
            // Age & Language Preferences
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("শিশুর বয়স ও ভাষা", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AgeGroup.entries.forEach { age ->
                                FilterChip(
                                    selected = uiState.ageGroup == age,
                                    onClick = { onUpdateSettings { it.copy(ageGroupId = age.id) } },
                                    label = { Text(age.bengaliLabel) }
                                )
                            }
                        }
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LearningLanguage.entries.forEach { lang ->
                                FilterChip(
                                    selected = uiState.language == lang,
                                    onClick = { onUpdateSettings { it.copy(languageId = lang.id) } },
                                    label = { Text(lang.labelBn) }
                                )
                            }
                        }
                    }
                }
            }

            // Voice & Audio Engine Controls
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("ভয়েস ও উচ্চারণ সেটিংস", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(voiceState.statusLabelBn, style = MaterialTheme.typography.labelLarge, color = PeacockTeal)

                        Text("কথার গতি (Speech Rate): ${((uiState.settings.speechRate) * 100).roundToInt()}%")
                        Slider(
                            value = uiState.settings.speechRate,
                            onValueChange = { rate -> onUpdateSettings { it.copy(speechRate = rate) } },
                            valueRange = 0.65f..1.25f
                        )

                        Text("বাংলা ভয়েস প্রোফাইল:", style = MaterialTheme.typography.labelLarge)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("bn_neural_friendly" to "বাংলা (BD)", "bn_in_warm" to "বাংলা (IN)").forEach { (id, label) ->
                                FilterChip(
                                    selected = uiState.settings.bengaliVoiceId == id,
                                    onClick = { onUpdateSettings { it.copy(bengaliVoiceId = id) } },
                                    label = { Text(label) }
                                )
                            }
                        }

                        Text("English Voice Profile:", style = MaterialTheme.typography.labelLarge)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("en_neural_warm" to "US English", "en_uk_gentle" to "UK English").forEach { (id, label) ->
                                FilterChip(
                                    selected = uiState.settings.englishVoiceId == id,
                                    onClick = { onUpdateSettings { it.copy(englishVoiceId = id) } },
                                    label = { Text(label) }
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(
                                onClick = { onTestVoice("প্রথম শিক্ষায় স্বাগতম!", false) },
                                modifier = Modifier.weight(1f)
                            ) { Text("বাংলা পরীক্ষা") }
                            OutlinedButton(
                                onClick = { onTestVoice("Welcome to Prothom Shikkha!", true) },
                                modifier = Modifier.weight(1f)
                            ) { Text("Test English") }
                        }
                    }
                }
            }

            // Animations, Background Audio & Screen Time
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("অ্যানিমেশন ও স্ক্রিন-টাইম", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("অ্যানিমেশন চালু রাখুন (Reduced Motion বন্ধ)", modifier = Modifier.weight(1f))
                            Switch(
                                checked = uiState.settings.animationsEnabled,
                                onCheckedChange = { enabled -> onUpdateSettings { it.copy(animationsEnabled = enabled) } }
                            )
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("পটভূমির মৃদু অডিও সমর্থন", modifier = Modifier.weight(1f))
                            Switch(
                                checked = uiState.settings.backgroundAudioEnabled,
                                onCheckedChange = { enabled -> onUpdateSettings { it.copy(backgroundAudioEnabled = enabled) } }
                            )
                        }
                        Text("দৈনিক স্ক্রিন-টাইম রিমাইন্ডার: ${uiState.settings.screenTimeLimitMinutes} মিনিট")
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(15, 30, 45, 60).forEach { mins ->
                                FilterChip(
                                    selected = uiState.settings.screenTimeLimitMinutes == mins,
                                    onClick = { onUpdateSettings { it.copy(screenTimeLimitMinutes = mins) } },
                                    label = { Text("$mins মিনিট") }
                                )
                            }
                        }
                    }
                }
            }

            // Complete Download Manager
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("অফলাইন ডাউনলোড ম্যানেজার", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            text = "ব্যবহৃত স্টোরেজ: ${"%.1f".format(usedMb)} MB / ${"%.1f".format(totalMb)} MB",
                            style = MaterialTheme.typography.bodyMedium,
                            color = PeacockTeal
                        )
                        Button(
                            onClick = onDownloadAll,
                            colors = ButtonDefaults.buttonColors(containerColor = PeacockTeal),
                            modifier = Modifier.fillMaxWidth().testTag("download_all_packs_button")
                        ) {
                            Icon(Icons.Rounded.Download, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("সব অফলাইন প্যাক ডাউনলোড করুন")
                        }
                        verifyBanner?.let {
                            Text(it, style = MaterialTheme.typography.labelLarge, color = LeafGreen)
                        }
                    }
                }
            }

            items(uiState.downloads, key = { it.packId }) { pack ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth().testTag("dl_row_${pack.packId}")
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(pack.titleBn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(
                                    text = "${pack.packType} • ${"%.1f".format(pack.totalBytes / 1_000_000.0)} MB • ${pack.status}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row {
                                when (pack.status) {
                                    "NOT_DOWNLOADED", "FAILED", "PAUSED" -> {
                                        IconButton(onClick = { onStartOrResumeDownload(pack) }) {
                                            Icon(
                                                imageVector = if (pack.status == "PAUSED") Icons.Rounded.PlayArrow else Icons.Rounded.Download,
                                                contentDescription = "Download or Resume",
                                                tint = SaffronPrimary
                                            )
                                        }
                                        if (pack.status == "PAUSED") {
                                            IconButton(onClick = { onCancelDownload(pack) }) {
                                                Icon(Icons.Rounded.Cancel, contentDescription = "Cancel")
                                            }
                                        }
                                    }
                                    "DOWNLOADING" -> {
                                        IconButton(onClick = { onPauseDownload(pack) }) {
                                            Icon(Icons.Rounded.Pause, contentDescription = "Pause", tint = PeacockTeal)
                                        }
                                        IconButton(onClick = { onCancelDownload(pack) }) {
                                            Icon(Icons.Rounded.Cancel, contentDescription = "Cancel")
                                        }
                                    }
                                    "COMPLETED" -> {
                                        IconButton(onClick = {
                                            val ok = onVerifyPack(pack)
                                            verifyBanner = if (ok) "✓ ${pack.titleBn} ফাইল যাচাই সফল হয়েছে।" else "ফাইলটি পুনরায় ডাউনলোড প্রয়োজন।"
                                        }) {
                                            Icon(Icons.Rounded.CheckCircle, contentDescription = "Verify", tint = LeafGreen)
                                        }
                                        IconButton(onClick = { deleteCandidate = pack }) {
                                            Icon(Icons.Rounded.Delete, contentDescription = "Delete", tint = Color(0xFFE53935))
                                        }
                                    }
                                }
                            }
                        }

                        if (pack.status == "DOWNLOADING" || pack.status == "PAUSED") {
                            val frac = (pack.downloadedBytes.toFloat() / pack.totalBytes.coerceAtLeast(1L).toFloat()).coerceIn(0f, 1f)
                            LinearProgressIndicator(
                                progress = { frac },
                                modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                                color = PeacockTeal
                            )
                        }
                    }
                }
            }

            // Privacy Policy & Data Reset
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Security, contentDescription = null, tint = LeafGreen)
                            Spacer(Modifier.width(8.dp))
                            Text("শিশু নিরাপত্তা ও গোপনীয়তা নীতি", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        }
                        Text(stringResource(R.string.privacy_summary), style = MaterialTheme.typography.bodyMedium)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.VerifiedUser, contentDescription = null, tint = PeacockTeal, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("কোনো বিজ্ঞাপন নেই • কোনো লগইন নেই • মাইক্রোফোন অনুমতি নেই", style = MaterialTheme.typography.labelMedium)
                        }

                        OutlinedButton(
                            onClick = { confirmReset = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("শেখার অগ্রগতি রিসেট করুন", color = Color(0xFFE53935))
                        }
                    }
                }
            }
        }
    }

    if (confirmReset) {
        AlertDialog(
            onDismissRequest = { confirmReset = false },
            title = { Text("অগ্রগতি মুছে ফেলবেন?") },
            text = { Text("এতে অর্জিত তারা, কুইজের স্কোর এবং বুকমার্ক মুছে যাবে।") },
            confirmButton = {
                TextButton(onClick = {
                    onResetProgress()
                    confirmReset = false
                }) { Text("হ্যাঁ, রিসেট করুন", color = Color(0xFFE53935)) }
            },
            dismissButton = {
                TextButton(onClick = { confirmReset = false }) { Text("না") }
            }
        )
    }

    deleteCandidate?.let { pack ->
        AlertDialog(
            onDismissRequest = { deleteCandidate = null },
            title = { Text("ডাউনলোড মুছে ফেলবেন?") },
            text = { Text("${pack.titleBn} অফলাইন স্টোরেজ থেকে মুছে ফেলা হবে।") },
            confirmButton = {
                TextButton(onClick = {
                    onDeleteDownload(pack)
                    deleteCandidate = null
                }) { Text("মুছে ফেলুন", color = Color(0xFFE53935)) }
            },
            dismissButton = {
                TextButton(onClick = { deleteCandidate = null }) { Text("বাতিল") }
            }
        )
    }
}
