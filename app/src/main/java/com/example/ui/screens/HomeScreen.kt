package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ExamMode
import com.example.ui.components.LessonVisualThumbnail
import com.example.ui.components.StatusPill
import com.example.ui.viewmodel.DashboardUiState
import com.example.ui.viewmodel.LessonProgressSummary

@Composable
fun HomeScreen(
    uiState: DashboardUiState,
    onStartQuiz: (ExamMode, Int?) -> Unit,
    onOpenLesson: (Int) -> Unit,
    onOpenFlashcards: (Int) -> Unit,
    onViewAllLessons: () -> Unit,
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
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        HeroReadinessCard(
                            readinessPercent = uiState.readinessPercent,
                            passedLessons = uiState.passedLessonsCount,
                            totalLessons = uiState.lessons.size,
                            masteredCards = uiState.totalMasteredCards,
                            totalCards = uiState.totalCards,
                            onStartOfficialSim = { onStartQuiz(ExamMode.OFFICIAL_SIM, null) }
                        )
                    }

                    item {
                        Text(
                            text = "Entrenamiento en tiempo récord",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    item {
                        QuickActionsGrid(
                            pendingMistakesCount = uiState.pendingMistakes.size,
                            trickCount = uiState.trickQuestionsCount,
                            onStartQuiz = onStartQuiz
                        )
                    }

                    uiState.recommendedLesson?.let { recommended ->
                        item {
                            RecommendedNextStepCard(
                                summary = recommended,
                                onStudyCards = { onOpenFlashcards(recommended.lesson.id) },
                                onTakeTest = { onStartQuiz(ExamMode.LESSON, recommended.lesson.id) }
                            )
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Temario oficial DGT (${uiState.lessons.size} temas)",
                                style = MaterialTheme.typography.titleLarge
                            )
                            FilledTonalButton(
                                onClick = onViewAllLessons,
                                modifier = Modifier.testTag("view_all_lessons_button")
                            ) {
                                Text("Ver todo")
                            }
                        }
                    }

                    items(uiState.lessons, key = { it.lesson.id }) { summary ->
                        CompactLessonRow(
                            summary = summary,
                            onClick = {
                                if (summary.isUnlocked) {
                                    onOpenLesson(summary.lesson.id)
                                }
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
private fun HeroReadinessCard(
    readinessPercent: Int,
    passedLessons: Int,
    totalLessons: Int,
    masteredCards: Int,
    totalCards: Int,
    onStartOfficialSim: () -> Unit
) {
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_truck_c),
                contentDescription = "Camión rígido en autopista española al amanecer",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.94f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.78f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary,
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocalShipping,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "PERMISO C · DGT",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }

                    Surface(
                        color = Color.Black.copy(alpha = 0.35f),
                        contentColor = Color.White,
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Text(
                            text = "Meta examen: 18/20",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Carnet C Exprés",
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$passedLessons/$totalLessons temas aprobados · $masteredCards/$totalCards fichas dominadas",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color.White.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "$readinessPercent%",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                            Text(
                                text = "Nivel",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                }

                Button(
                    onClick = onStartOfficialSim,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    ),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("hero_official_sim_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Quiz,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Iniciar Simulacro Oficial DGT (20 preg.)",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickActionsGrid(
    pendingMistakesCount: Int,
    trickCount: Int,
    onStartQuiz: (ExamMode, Int?) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickActionTile(
                title = "Repaso de Fallos",
                subtitle = if (pendingMistakesCount > 0) "$pendingMistakesCount pendientes" else "¡Todo limpio!",
                icon = if (pendingMistakesCount > 0) Icons.Rounded.ErrorOutline else Icons.Rounded.CheckCircle,
                containerColor = if (pendingMistakesCount > 0) {
                    MaterialTheme.colorScheme.errorContainer
                } else {
                    MaterialTheme.colorScheme.tertiaryContainer
                },
                contentColor = if (pendingMistakesCount > 0) {
                    MaterialTheme.colorScheme.onErrorContainer
                } else {
                    MaterialTheme.colorScheme.onTertiaryContainer
                },
                onClick = { onStartQuiz(ExamMode.MISTAKE_REVIEW, null) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("home_mistake_review_card")
            )

            QuickActionTile(
                title = "Preguntas Trampa",
                subtitle = "$trickCount trampas DGT",
                icon = Icons.Rounded.WarningAmber,
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                onClick = { onStartQuiz(ExamMode.TRICK_MODE, null) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("home_trick_mode_card")
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickActionTile(
                title = "Test Exprés 10",
                subtitle = "5 min · Repaso rápido",
                icon = Icons.Rounded.Bolt,
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                onClick = { onStartQuiz(ExamMode.EXPRESS_10, null) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("home_express_10_card")
            )

            QuickActionTile(
                title = "Simulacro 20 min",
                subtitle = "Máx. 2 fallos = APTO",
                icon = Icons.Rounded.Quiz,
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurface,
                onClick = { onStartQuiz(ExamMode.OFFICIAL_SIM, null) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("home_official_sim_card")
            )
        }
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = contentColor,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = contentColor.copy(alpha = 0.85f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun RecommendedNextStepCard(
    summary: LessonProgressSummary,
    onStudyCards: () -> Unit,
    onTakeTest: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                StatusPill(
                    text = "SIGUIENTE PASO RECOMENDADO",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "~${summary.lesson.estimatedMinutes} min",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                LessonVisualThumbnail(
                    lessonId = summary.lesson.id,
                    lessonTitle = summary.lesson.title,
                    isLocked = false
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Tema ${summary.lesson.number}: ${summary.lesson.title}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = summary.lesson.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilledTonalButton(
                    onClick = onStudyCards,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("recommended_flashcards_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Style,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Fichas (${summary.masteredCards}/${summary.totalCards})")
                }

                Button(
                    onClick = onTakeTest,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("recommended_test_button")
                ) {
                    Text("Hacer Test")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CompactLessonRow(
    summary: LessonProgressSummary,
    onClick: () -> Unit
) {
    val unlocked = summary.isUnlocked
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(enabled = unlocked, onClick = onClick)
            .testTag("home_lesson_row_${summary.lesson.id}"),
        colors = CardDefaults.cardColors(
            containerColor = if (unlocked) {
                MaterialTheme.colorScheme.surface
            } else {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
            }
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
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
                    text = summary.lesson.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (unlocked) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                if (unlocked) {
                    LinearProgressIndicator(
                        progress = { summary.cardsProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        strokeCap = StrokeCap.Round
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${summary.masteredCards}/${summary.totalCards} fichas · ${summary.totalQuestions} preg. · ${summary.trickQuestions} trampas",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Text(
                        text = "Aprueba Tema ${summary.lesson.number - 1} (≥ 90%) para desbloquear",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            val scoreText = when {
                !unlocked -> "Bloqueada"
                summary.lesson.bestScorePercent != null -> "${summary.lesson.bestScorePercent}%"
                else -> "Disponible"
            }
            StatusPill(
                text = if (summary.isLessonPassed) "APTO $scoreText" else scoreText,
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
    }
}
