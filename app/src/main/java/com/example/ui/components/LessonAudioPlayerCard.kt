package com.example.ui.components

import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.seed.LessonAudioGuide
import com.example.data.seed.MemorizationTechnique
import java.util.Locale

private enum class AudioPlayMode {
    FULL_LESSON,
    TECHNIQUES_ONLY
}

@Composable
fun LessonAudioAndMemorySection(
    lessonTitle: String,
    audioGuide: LessonAudioGuide,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val mainHandler = remember { Handler(Looper.getMainLooper()) }

    var isTtsReady by remember { mutableStateOf(false) }
    var ttsUnavailable by remember { mutableStateOf(false) }
    var isPlaying by remember { mutableStateOf(false) }
    var playMode by remember { mutableStateOf(AudioPlayMode.FULL_LESSON) }
    var currentSectionIndex by remember(audioGuide.lessonId) { mutableIntStateOf(0) }
    var speechRate by remember { mutableFloatStateOf(1.0f) }
    var showTranscript by remember(audioGuide.lessonId) { mutableStateOf(false) }
    var activeUtteranceToken by remember { mutableStateOf("") }

    var ttsInstance by remember { mutableStateOf<TextToSpeech?>(null) }

    val techniquesSpokenScript = remember(audioGuide.lessonId) {
        buildString {
            append("Técnicas de memorización del tema ").append(audioGuide.lessonId).append(": ")
            append(lessonTitle).append(". ")
            audioGuide.techniques.forEachIndexed { idx, t ->
                append("Técnica ").append(idx + 1).append(": ").append(t.title).append(". ")
                append(t.trick).append(" ")
                append("Ejemplo: ").append(t.example).append(" ")
            }
        }
    }

    fun speakLessonSection(tts: TextToSpeech, index: Int, rate: Float) {
        val safeIndex = index.coerceIn(0, audioGuide.sections.lastIndex)
        val section = audioGuide.sections[safeIndex]
        val token = "lesson_${audioGuide.lessonId}_sec_${safeIndex}_${System.nanoTime()}"
        activeUtteranceToken = token
        playMode = AudioPlayMode.FULL_LESSON
        currentSectionIndex = safeIndex
        isPlaying = true
        tts.setSpeechRate(rate)
        tts.speak(
            "${section.title}. ${section.spokenText}",
            TextToSpeech.QUEUE_FLUSH,
            null,
            token
        )
    }

    fun speakTechniquesOnly(tts: TextToSpeech, rate: Float) {
        val token = "lesson_${audioGuide.lessonId}_tech_${System.nanoTime()}"
        activeUtteranceToken = token
        playMode = AudioPlayMode.TECHNIQUES_ONLY
        isPlaying = true
        tts.setSpeechRate(rate)
        tts.speak(
            techniquesSpokenScript,
            TextToSpeech.QUEUE_FLUSH,
            null,
            token
        )
    }

    fun stopPlayback() {
        activeUtteranceToken = ""
        isPlaying = false
        ttsInstance?.stop()
    }

    DisposableEffect(context, audioGuide.lessonId) {
        var localTts: TextToSpeech? = null
        localTts = TextToSpeech(context.applicationContext) { status ->
            mainHandler.post {
                if (status == TextToSpeech.SUCCESS) {
                    val tts = localTts ?: return@post
                    val esSpain = Locale("es", "ES")
                    val langRes = tts.setLanguage(esSpain)
                    if (langRes == TextToSpeech.LANG_MISSING_DATA || langRes == TextToSpeech.LANG_NOT_SUPPORTED) {
                        val fallbackRes = tts.setLanguage(Locale("es"))
                        if (fallbackRes == TextToSpeech.LANG_MISSING_DATA || fallbackRes == TextToSpeech.LANG_NOT_SUPPORTED) {
                            tts.language = Locale.getDefault()
                        }
                    }
                    tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {}

                        override fun onDone(utteranceId: String?) {
                            mainHandler.post {
                                if (utteranceId == null || utteranceId != activeUtteranceToken) {
                                    return@post
                                }
                                if (playMode == AudioPlayMode.FULL_LESSON &&
                                    currentSectionIndex < audioGuide.sections.lastIndex
                                ) {
                                    speakLessonSection(tts, currentSectionIndex + 1, speechRate)
                                } else {
                                    isPlaying = false
                                    activeUtteranceToken = ""
                                }
                            }
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            mainHandler.post {
                                if (utteranceId == activeUtteranceToken) {
                                    isPlaying = false
                                }
                            }
                        }

                        override fun onError(utteranceId: String?, errorCode: Int) {
                            mainHandler.post {
                                if (utteranceId == activeUtteranceToken) {
                                    isPlaying = false
                                }
                            }
                        }
                    })
                    ttsInstance = tts
                    isTtsReady = true
                } else {
                    ttsUnavailable = true
                }
            }
        }

        onDispose {
            activeUtteranceToken = ""
            isPlaying = false
            localTts?.stop()
            localTts?.shutdown()
            ttsInstance = null
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Tarjeta 1: Reproductor de Resumen en Audio Extenso
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("lesson_audio_player_card_${audioGuide.lessonId}")
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primaryContainer,
                                    MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.75f)
                                )
                            )
                        )
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                                shape = CircleShape,
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (isPlaying) Icons.Rounded.GraphicEq else Icons.Rounded.Headphones,
                                        contentDescription = "Audio resumen de la lección",
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Resumen en Audio Extenso",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = "~${audioGuide.estimatedAudioMinutes} min · ${audioGuide.sections.size} bloques explicados",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                        }

                        StatusPill(
                            text = when {
                                ttsUnavailable -> "Solo lectura"
                                isPlaying && playMode == AudioPlayMode.TECHNIQUES_ONLY -> "Técnicas"
                                isPlaying -> "Bloque ${currentSectionIndex + 1}/${audioGuide.sections.size}"
                                !isTtsReady -> "Cargando voz"
                                else -> "Listo"
                            },
                            containerColor = if (isPlaying) {
                                MaterialTheme.colorScheme.secondary
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            contentColor = if (isPlaying) {
                                MaterialTheme.colorScheme.onSecondary
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }
                }

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = audioGuide.overview,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    val activeSection = audioGuide.sections[currentSectionIndex.coerceIn(0, audioGuide.sections.lastIndex)]
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = activeSection.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = activeSection.spokenText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = if (showTranscript) Int.MAX_VALUE else 4,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    val progress = (currentSectionIndex + 1).toFloat() / audioGuide.sections.size.toFloat()
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        strokeCap = StrokeCap.Round
                    )

                    // Selector rápido de bloques del audio
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        audioGuide.sections.forEachIndexed { idx, section ->
                            val selected = idx == currentSectionIndex && playMode == AudioPlayMode.FULL_LESSON
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    currentSectionIndex = idx
                                    ttsInstance?.let { tts ->
                                        if (isTtsReady) {
                                            speakLessonSection(tts, idx, speechRate)
                                        }
                                    }
                                },
                                label = {
                                    Text(
                                        text = "${idx + 1}. ${section.title.substringAfter(". ").take(18)}",
                                        maxLines = 1
                                    )
                                },
                                modifier = Modifier.testTag("audio_section_chip_${audioGuide.lessonId}_$idx")
                            )
                        }
                    }

                    // Controles principales de reproducción y velocidad
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = {
                                val prev = (currentSectionIndex - 1).coerceAtLeast(0)
                                currentSectionIndex = prev
                                ttsInstance?.let { tts ->
                                    if (isTtsReady) speakLessonSection(tts, prev, speechRate)
                                }
                            },
                            enabled = currentSectionIndex > 0,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("audio_prev_button")
                        ) {
                            Icon(Icons.Rounded.SkipPrevious, contentDescription = "Bloque anterior")
                        }

                        Button(
                            onClick = {
                                val tts = ttsInstance
                                if (tts == null || !isTtsReady) {
                                    showTranscript = true
                                } else if (isPlaying) {
                                    stopPlayback()
                                } else {
                                    speakLessonSection(tts, currentSectionIndex, speechRate)
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("audio_play_pause_button")
                        ) {
                            Icon(
                                imageVector = when {
                                    ttsUnavailable -> Icons.Rounded.ExpandMore
                                    isPlaying -> Icons.Rounded.Pause
                                    else -> Icons.Rounded.PlayArrow
                                },
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when {
                                    ttsUnavailable -> "Leer guion completo"
                                    isPlaying -> "Pausar audio"
                                    currentSectionIndex > 0 -> "Escuchar bloque ${currentSectionIndex + 1}"
                                    else -> "Escuchar lección"
                                }
                            )
                        }

                        IconButton(
                            onClick = {
                                val next = (currentSectionIndex + 1).coerceAtMost(audioGuide.sections.lastIndex)
                                currentSectionIndex = next
                                ttsInstance?.let { tts ->
                                    if (isTtsReady) speakLessonSection(tts, next, speechRate)
                                }
                            },
                            enabled = currentSectionIndex < audioGuide.sections.lastIndex,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("audio_next_button")
                        ) {
                            Icon(Icons.Rounded.SkipNext, contentDescription = "Siguiente bloque")
                        }

                        if (isPlaying) {
                            IconButton(
                                onClick = { stopPlayback() },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("audio_stop_button")
                            ) {
                                Icon(Icons.Rounded.Stop, contentDescription = "Detener audio")
                            }
                        }
                    }

                    // Velocidad de narración y desplegable de guion completo
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(0.85f to "0.85x", 1.0f to "1.0x", 1.2f to "1.2x", 1.4f to "1.4x").forEach { (rate, label) ->
                                val active = speechRate == rate
                                Surface(
                                    color = if (active) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    contentColor = if (active) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    shape = RoundedCornerShape(999.dp),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(999.dp))
                                        .clickable {
                                            speechRate = rate
                                            if (isPlaying) {
                                                ttsInstance?.let { tts ->
                                                    if (playMode == AudioPlayMode.TECHNIQUES_ONLY) {
                                                        speakTechniquesOnly(tts, rate)
                                                    } else {
                                                        speakLessonSection(tts, currentSectionIndex, rate)
                                                    }
                                                }
                                            }
                                        }
                                        .testTag("audio_speed_$label")
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }

                        OutlinedButton(
                            onClick = { showTranscript = !showTranscript },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("toggle_transcript_button")
                        ) {
                            Icon(
                                imageVector = if (showTranscript) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (showTranscript) "Ocultar" else "Guion completo",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }

                    AnimatedVisibility(visible = showTranscript) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            audioGuide.sections.forEachIndexed { idx, sec ->
                                Surface(
                                    color = if (idx == currentSectionIndex) {
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                                    },
                                    shape = MaterialTheme.shapes.medium,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(MaterialTheme.shapes.medium)
                                        .clickable {
                                            currentSectionIndex = idx
                                            ttsInstance?.let { tts ->
                                                if (isTtsReady) speakLessonSection(tts, idx, speechRate)
                                            }
                                        }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = sec.title,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = sec.spokenText,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Tarjeta 2: Técnicas de Memorización de la Lección
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("lesson_memorization_card_${audioGuide.lessonId}")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Psychology,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Técnicas de Memorización",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Reglas mnemotécnicas para fijar el Tema ${audioGuide.lessonId}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    if (isTtsReady) {
                        Button(
                            onClick = {
                                val tts = ttsInstance ?: return@Button
                                if (isPlaying && playMode == AudioPlayMode.TECHNIQUES_ONLY) {
                                    stopPlayback()
                                } else {
                                    speakTechniquesOnly(tts, speechRate)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.tertiary,
                                contentColor = MaterialTheme.colorScheme.onTertiary
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("listen_techniques_button_${audioGuide.lessonId}")
                        ) {
                            Icon(
                                imageVector = if (isPlaying && playMode == AudioPlayMode.TECHNIQUES_ONLY) {
                                    Icons.Rounded.Stop
                                } else {
                                    Icons.AutoMirrored.Rounded.VolumeUp
                                },
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isPlaying && playMode == AudioPlayMode.TECHNIQUES_ONLY) {
                                    "Parar"
                                } else {
                                    "Oír trucos"
                                }
                            )
                        }
                    }
                }

                audioGuide.techniques.forEachIndexed { idx, technique ->
                    MemorizationTechniqueItem(
                        index = idx + 1,
                        technique = technique
                    )
                }
            }
        }
    }
}

@Composable
private fun MemorizationTechniqueItem(
    index: Int,
    technique: MemorizationTechnique
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusPill(
                    text = "Truco $index · ${technique.label}",
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
            Text(
                text = technique.title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = technique.trick,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .padding(top = 1.dp)
                            .size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = technique.example,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}
