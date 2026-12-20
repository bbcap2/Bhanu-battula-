package com.example.service

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.example.domain.PronunciationResult
import com.example.domain.PronunciationScorer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface SpeechPracticeState {
    data object Idle : SpeechPracticeState
    data class Listening(val partialTranscript: String = "") : SpeechPracticeState
    data class Evaluated(val result: PronunciationResult) : SpeechPracticeState
    data class Error(val message: String) : SpeechPracticeState
}

@Stable
class SpeechPracticeManager(private val context: Context) {
    private val appContext = context.applicationContext
    private var recognizer: SpeechRecognizer? = null
    private var currentTargetPhrase: String = ""

    private val _state = MutableStateFlow<SpeechPracticeState>(SpeechPracticeState.Idle)
    val state: StateFlow<SpeechPracticeState> = _state.asStateFlow()

    val isAvailable: Boolean
        get() = SpeechRecognizer.isRecognitionAvailable(appContext)

    fun startListening(targetPhrase: String) {
        if (!isAvailable) {
            _state.value = SpeechPracticeState.Error(
                "Speech recognition service is not available on this device."
            )
            return
        }
        currentTargetPhrase = targetPhrase
        destroyRecognizer()

        val instance = SpeechRecognizer.createSpeechRecognizer(appContext)
        recognizer = instance
        instance.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                _state.value = SpeechPracticeState.Listening()
            }

            override fun onBeginningOfSpeech() = Unit
            override fun onRmsChanged(rmsdB: Float) = Unit
            override fun onBufferReceived(buffer: ByteArray?) = Unit
            override fun onEndOfSpeech() = Unit

            override fun onError(error: Int) {
                val message = when (error) {
                    SpeechRecognizer.ERROR_AUDIO -> "Audio recording issue. Please retry."
                    SpeechRecognizer.ERROR_NO_MATCH -> "We didn't catch that. Speak clearly and try again."
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "Listening timed out. Tap Speak to try again."
                    SpeechRecognizer.ERROR_NETWORK,
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Network needed for speech recognition."
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission is required."
                    else -> "Could not recognize speech. Please try again."
                }
                _state.value = SpeechPracticeState.Error(message)
            }

            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val transcript = matches?.firstOrNull().orEmpty()
                if (transcript.isBlank()) {
                    _state.value = SpeechPracticeState.Error("No speech detected. Try again.")
                } else {
                    val scored = PronunciationScorer.evaluate(currentTargetPhrase, transcript)
                    _state.value = SpeechPracticeState.Evaluated(scored)
                }
            }

            override fun onPartialResults(partialResults: Bundle?) {
                val partial = partialResults
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull()
                    .orEmpty()
                if (partial.isNotBlank()) {
                    _state.value = SpeechPracticeState.Listening(partial)
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) = Unit
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-IN")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }
        try {
            _state.value = SpeechPracticeState.Listening()
            instance.startListening(intent)
        } catch (e: Exception) {
            CrashReporter.recordNonFatal(e, "SpeechRecognizer startListening failed")
            _state.value = SpeechPracticeState.Error("Unable to start microphone right now.")
        }
    }

    fun stopListening() {
        runCatching { recognizer?.stopListening() }
    }

    fun reset() {
        stopListening()
        _state.value = SpeechPracticeState.Idle
    }

    fun destroyRecognizer() {
        runCatching {
            recognizer?.cancel()
            recognizer?.destroy()
        }
        recognizer = null
    }
}

@Composable
fun rememberSpeechPracticeManager(): SpeechPracticeManager {
    val context = LocalContext.current
    val manager = remember(context) { SpeechPracticeManager(context) }
    DisposableEffect(manager) {
        onDispose { manager.destroyRecognizer() }
    }
    return manager
}
