package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale
import java.util.UUID

enum class VoicePlaybackMode {
    IDLE,
    TOUCH_TO_SPEAK,
    PAGE_NARRATION
}

data class VoiceUiState(
    val mode: VoicePlaybackMode = VoicePlaybackMode.IDLE,
    val isSpeaking: Boolean = false,
    val isPaused: Boolean = false,
    val activeElementId: String? = null,
    val currentNarrationIndex: Int = 0,
    val totalNarrationCount: Int = 0,
    val isTtsReady: Boolean = false,
    val isUsingFallbackTts: Boolean = true,
    val bengaliVoiceAvailable: Boolean = false,
    val statusLabelBn: String = "ভয়েস প্রস্তুত",
    val speechRate: Float = 0.92f
)

data class NarrationSegment(
    val elementId: String,
    val text: String,
    val isEnglish: Boolean,
    val audioAssetId: String = ""
)

class VoiceEngine(context: Context) {

    private val appContext = context.applicationContext
    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val _state = MutableStateFlow(VoiceUiState())
    val state: StateFlow<VoiceUiState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var narrationQueue: List<NarrationSegment> = emptyList()
    private var lastTouchSegment: NarrationSegment? = null
    private var speechRate: Float = 0.92f
    private var bengaliLocale: Locale = Locale("bn", "BD")
    private var englishLocale: Locale = Locale.US

    private val focusRequest: AudioFocusRequest = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
        )
        .setOnAudioFocusChangeListener { focusChange ->
            if (focusChange == AudioManager.AUDIOFOCUS_LOSS || focusChange == AudioManager.AUDIOFOCUS_LOSS_TRANSIENT) {
                if (_state.value.mode == VoicePlaybackMode.PAGE_NARRATION && _state.value.isSpeaking) {
                    pauseNarration()
                } else {
                    stopAll()
                }
            }
        }
        .build()

    init {
        initTts()
    }

    private fun initTts() {
        try {
            tts = TextToSpeech(appContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val engine = tts ?: return@TextToSpeech
                    val bnResult = engine.isLanguageAvailable(Locale("bn", "BD"))
                    val bnInResult = engine.isLanguageAvailable(Locale("bn", "IN"))
                    val hasBengali = bnResult >= TextToSpeech.LANG_AVAILABLE || bnInResult >= TextToSpeech.LANG_AVAILABLE
                    if (bnResult >= TextToSpeech.LANG_AVAILABLE) {
                        bengaliLocale = Locale("bn", "BD")
                    } else if (bnInResult >= TextToSpeech.LANG_AVAILABLE) {
                        bengaliLocale = Locale("bn", "IN")
                    }
                    engine.setSpeechRate(speechRate)
                    engine.setPitch(1.04f)
                    engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) = Unit

                        override fun onDone(utteranceId: String?) {
                            scope.launch {
                                handleUtteranceCompleted(utteranceId)
                            }
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            scope.launch {
                                handleUtteranceCompleted(utteranceId)
                            }
                        }

                        override fun onError(utteranceId: String?, errorCode: Int) {
                            scope.launch {
                                handleUtteranceCompleted(utteranceId)
                            }
                        }
                    })
                    _state.update {
                        it.copy(
                            isTtsReady = true,
                            bengaliVoiceAvailable = hasBengali,
                            isUsingFallbackTts = true,
                            statusLabelBn = if (hasBengali) "বাংলা ও ইংরেজি ভয়েস প্রস্তুত (সিস্টেম TTS)" else "ইংরেজি/ফোনটিক ফলব্যাক TTS সক্রিয়"
                        )
                    }
                } else {
                    _state.update {
                        it.copy(
                            isTtsReady = false,
                            statusLabelBn = "অফলাইন ভয়েস প্যাক / ফলব্যাক মোড"
                        )
                    }
                }
            }
        } catch (_: Throwable) {
            _state.update { it.copy(isTtsReady = false) }
        }
    }

    fun updateSettings(rate: Float, bengaliVoiceId: String, englishVoiceId: String) {
        speechRate = rate.coerceIn(0.6f, 1.35f)
        tts?.setSpeechRate(speechRate)
        englishLocale = if (englishVoiceId.contains("uk", ignoreCase = true)) Locale.UK else Locale.US
        bengaliLocale = if (bengaliVoiceId.contains("in", ignoreCase = true)) Locale("bn", "IN") else Locale("bn", "BD")
        _state.update { it.copy(speechRate = speechRate) }
    }

    /**
     * MODE A: Individual Touch-to-Speak.
     * Speaks ONLY the tapped element and never starts full-page narration.
     */
    fun speakElement(elementId: String, text: String, isEnglish: Boolean, audioAssetId: String = "") {
        val cleanText = text.trim()
        if (cleanText.isEmpty()) return

        stopTtsPlaybackOnly()
        narrationQueue = emptyList()
        val segment = NarrationSegment(elementId, cleanText, isEnglish, audioAssetId)
        lastTouchSegment = segment

        _state.update {
            it.copy(
                mode = VoicePlaybackMode.TOUCH_TO_SPEAK,
                isSpeaking = true,
                isPaused = false,
                activeElementId = elementId,
                currentNarrationIndex = 0,
                totalNarrationCount = 1
            )
        }
        speakInternal(segment, "touch_${elementId}_${UUID.randomUUID()}")
    }

    /**
     * MODE B: Full Page Narration.
     * Must ONLY be triggered manually via the dedicated bottom-corner speaker button.
     */
    fun startPageNarration(segments: List<NarrationSegment>) {
        val validSegments = segments.filter { it.text.isNotBlank() }
        if (validSegments.isEmpty()) return

        stopTtsPlaybackOnly()
        narrationQueue = validSegments
        speakNarrationIndex(0)
    }

    private fun speakNarrationIndex(index: Int) {
        if (index < 0 || index >= narrationQueue.size) {
            finishPlayback()
            return
        }
        val segment = narrationQueue[index]
        _state.update {
            it.copy(
                mode = VoicePlaybackMode.PAGE_NARRATION,
                isSpeaking = true,
                isPaused = false,
                activeElementId = segment.elementId,
                currentNarrationIndex = index,
                totalNarrationCount = narrationQueue.size
            )
        }
        speakInternal(segment, "page_${index}_${segment.elementId}")
    }

    fun pauseNarration() {
        if (_state.value.mode == VoicePlaybackMode.PAGE_NARRATION && _state.value.isSpeaking) {
            stopTtsPlaybackOnly()
            _state.update { it.copy(isSpeaking = false, isPaused = true) }
        }
    }

    fun resumeNarration() {
        if (_state.value.mode == VoicePlaybackMode.PAGE_NARRATION && _state.value.isPaused) {
            speakNarrationIndex(_state.value.currentNarrationIndex)
        }
    }

    fun replay() {
        when (_state.value.mode) {
            VoicePlaybackMode.PAGE_NARRATION -> {
                if (narrationQueue.isNotEmpty()) {
                    speakNarrationIndex(0)
                }
            }
            VoicePlaybackMode.TOUCH_TO_SPEAK, VoicePlaybackMode.IDLE -> {
                val seg = lastTouchSegment
                if (seg != null) {
                    speakElement(seg.elementId, seg.text, seg.isEnglish, seg.audioAssetId)
                } else if (narrationQueue.isNotEmpty()) {
                    speakNarrationIndex(0)
                }
            }
        }
    }

    fun stopAll() {
        stopTtsPlaybackOnly()
        narrationQueue = emptyList()
        finishPlayback()
    }

    private fun speakInternal(segment: NarrationSegment, utteranceId: String) {
        val engine = tts
        if (engine == null || !_state.value.isTtsReady) {
            return
        }
        audioManager.requestAudioFocus(focusRequest)
        val targetLocale = if (segment.isEnglish) {
            englishLocale
        } else if (_state.value.bengaliVoiceAvailable) {
            bengaliLocale
        } else {
            englishLocale
        }
        engine.language = targetLocale
        engine.setSpeechRate(speechRate)
        val params = Bundle().apply {
            putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, utteranceId)
        }
        engine.speak(segment.text, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
    }

    private fun handleUtteranceCompleted(utteranceId: String?) {
        val current = _state.value
        if (current.isPaused) return

        if (utteranceId != null && utteranceId.startsWith("page_") && current.mode == VoicePlaybackMode.PAGE_NARRATION) {
            val nextIdx = current.currentNarrationIndex + 1
            if (nextIdx < narrationQueue.size) {
                speakNarrationIndex(nextIdx)
            } else {
                finishPlayback()
            }
        } else if (utteranceId != null && utteranceId.startsWith("touch_") && current.mode == VoicePlaybackMode.TOUCH_TO_SPEAK) {
            finishPlayback()
        }
    }

    private fun stopTtsPlaybackOnly() {
        try {
            tts?.stop()
        } catch (_: Throwable) {
        }
    }

    private fun finishPlayback() {
        try {
            audioManager.abandonAudioFocusRequest(focusRequest)
        } catch (_: Throwable) {
        }
        _state.update {
            it.copy(
                mode = VoicePlaybackMode.IDLE,
                isSpeaking = false,
                isPaused = false,
                activeElementId = null
            )
        }
    }

    fun release() {
        stopAll()
        try {
            tts?.shutdown()
        } catch (_: Throwable) {
        }
        tts = null
    }
}
