package com.example.ui.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.ExamMode
import com.example.ui.components.LessonVisualThumbnail
import com.example.ui.components.StatusPill
import com.example.ui.viewmodel.DashboardUiState
import com.example.ui.viewmodel.LessonProgressSummary

@Composable
fun LessonsScreen(
    uiState: DashboardUiState,
    onOpenLesson: (Int) -> Unit,
    onOpenFlashcards: (Int) -> Unit,
    onStartLessonTest: (ExamMode, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        DashboardUiState.Loading -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is DashboardUiState.Ready -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 820.dp),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Temario Oficial Permiso C",
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text(
                                text = "Estudia cada lección y supera su examen focalizado (20 preguntas mezcladas, ≥ 90% / máx. 2 fallos) para desbloquear la siguiente lección.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    items(uiState.lessons, key = { it.lesson.id }) { summary ->
                        LessonFullCard(
                            summary = summary,
                            onOpenLesson = {
                                if (summary.isUnlocked) onOpenLesson(summary.lesson.id)
                            },
                            onOpenFlashcards = {
                                if (summary.isUnlocked) onOpenFlashcards(summary.lesson.id)
                            },
                            onStartTest = {
                                if (summary.isUnlocked) onStartLessonTest(ExamMode.LESSON, summary.lesson.id)
                            }
                        )
                    }

                    item { Spacer(modifier = Modifier.height(12.dp)) }
                }
            }
        }
    }
}

@Composable
private fun LessonFullCard(
    summary: LessonProgressSummary,
    onOpenLesson: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onStartTest: () -> Unit
) {
    val unlocked = summary.isUnlocked

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(enabled = unlocked, onClick = onOpenLesson)
            .testTag("lesson_card_${summary.lesson.id}"),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (unlocked) {
                MaterialTheme.colorScheme.surface
            } else {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (unlocked) 2.dp else 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LessonVisualThumbnail(
                    lessonId = summary.lesson.id,
                    lessonTitle = summary.lesson.title,
                    isLocked = !unlocked
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Lección ${summary.lesson.number} · ~${summary.lesson.estimatedMinutes} min",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (unlocked) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                    Text(
                        text = summary.lesson.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (unlocked) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                    Text(
                        text = summary.lesson.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                val badgeText = when {
                    !unlocked -> "Bloqueada"
                    summary.lesson.bestScorePercent != null -> {
                        if (summary.isLessonPassed) "APTO ${summary.lesson.bestScorePercent}%"
                        else "${summary.lesson.bestScorePercent}%"
                    }
                    else -> "Disponible"
                }
                StatusPill(
                    text = badgeText,
                    containerColor = when {
                        !unlocked -> MaterialTheme.colorScheme.surfaceVariant
                        summary.isLessonPassed -> MaterialTheme.colorScheme.tertiaryContainer
                        summary.lesson.bestScorePercent != null -> MaterialTheme.colorScheme.secondaryContainer
                        else -> MaterialTheme.colorScheme.primaryContainer
                    },
                    contentColor = when {
                        !unlocked -> MaterialTheme.colorScheme.onSurfaceVariant
                        summary.isLessonPassed -> MaterialTheme.colorScheme.onTertiaryContainer
                        summary.lesson.bestScorePercent != null -> MaterialTheme.colorScheme.onSecondaryContainer
                        else -> MaterialTheme.colorScheme.onPrimaryContainer
                    }
                )
            }

            if (!unlocked) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Lección bloqueada",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Debes superar el examen de la Lección ${summary.lesson.number - 1} (≥ 90%) para desbloquear esta lección.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Fichas dominadas: ${summary.masteredCards}/${summary.totalCards}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.WarningAmber,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${summary.totalQuestions} preg. · ${summary.trickQuestions} trampas",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = { summary.cardsProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        strokeCap = StrokeCap.Round
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilledTonalButton(
                        onClick = onOpenFlashcards,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("lesson_cards_btn_${summary.lesson.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Style,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Fichas (${summary.totalCards})")
                    }
                    Button(
                        onClick = onStartTest,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("lesson_test_btn_${summary.lesson.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Examen (20/${summary.totalQuestions})")
                    }
                }
            }
        }
    }
}
