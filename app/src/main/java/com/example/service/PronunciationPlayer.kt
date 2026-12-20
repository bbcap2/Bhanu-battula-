package com.example.service

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import java.util.Locale
import java.util.UUID

@Stable
class PronunciationPlayer(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady by mutableStateOf(false)
    var activeUtteranceKey by mutableStateOf<String?>(null)
        private set

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val indianEnglish = Locale.forLanguageTag("en-IN")
                val langResult = tts?.setLanguage(indianEnglish)
                if (langResult == TextToSpeech.LANG_MISSING_DATA ||
                    langResult == TextToSpeech.LANG_NOT_SUPPORTED
                ) {
                    tts?.setLanguage(Locale.US)
                }
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) = Unit
                    override fun onDone(utteranceId: String?) {
                        activeUtteranceKey = null
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        activeUtteranceKey = null
                    }
                })
                isReady = true
            }
        }
    }

    fun speak(text: String, key: String = text, slow: Boolean = false) {
        val engine = tts ?: return
        if (!isReady || text.isBlank()) return
        activeUtteranceKey = key
        engine.setSpeechRate(if (slow) 0.72f else 0.96f)
        engine.setPitch(1.0f)
        val utteranceId = UUID.randomUUID().toString()
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stop() {
        tts?.stop()
        activeUtteranceKey = null
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}

@Composable
fun rememberPronunciationPlayer(): PronunciationPlayer {
    val context = LocalContext.current
    val player = remember(context) { PronunciationPlayer(context) }
    DisposableEffect(player) {
        onDispose {
            player.shutdown()
        }
    }
    return player
}
