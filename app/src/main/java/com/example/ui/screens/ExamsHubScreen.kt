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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ExamAttemptEntity
import com.example.data.model.ExamMode
import com.example.ui.components.StatusPill
import com.example.ui.components.formatDuration
import com.example.ui.viewmodel.DashboardUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ExamsHubScreen(
    uiState: DashboardUiState,
    onStartQuiz: (ExamMode) -> Unit,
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
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Simulacros y Tests DGT",
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text(
                                text = "Examen real del Permiso C: 20 preguntas, 20 minutos y un máximo de 2 fallos permitidos.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    item {
                        TrickHighlightBanner(
                            trickCount = uiState.trickQuestionsCount,
                            onStartTrickMode = { onStartQuiz(ExamMode.TRICK_MODE) }
                        )
                    }

                    item {
                        ExamModeCard(
                            title = "Simulacro Oficial DGT",
                            description = "20 preguntas equilibradas de los 22 temas · Cronómetro 20:00 min · Regla oficial máx. 2 fallos.",
                            badge = "Examen Real",
                            icon = Icons.Rounded.Quiz,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            onClick = { onStartQuiz(ExamMode.OFFICIAL_SIM) },
                            modifier = Modifier.testTag("exam_official_sim_card")
                        )
                    }

                    item {
                        ExamModeCard(
                            title = "Repaso Inteligente de Fallos",
                            description = if (uiState.pendingMistakes.isNotEmpty()) {
                                "Tienes ${uiState.pendingMistakes.size} preguntas falladas pendientes. Acertarlas las limpia de tu cola."
                            } else {
                                "No tienes fallos pendientes ahora mismo. ¡Mantén ese nivel!"
                            },
                            badge = "${uiState.pendingMistakes.size} fallos",
                            icon = Icons.Rounded.ErrorOutline,
                            containerColor = if (uiState.pendingMistakes.isNotEmpty()) {
                                MaterialTheme.colorScheme.errorContainer
                            } else {
                                MaterialTheme.colorScheme.tertiaryContainer
                            },
                            contentColor = if (uiState.pendingMistakes.isNotEmpty()) {
                                MaterialTheme.colorScheme.onErrorContainer
                            } else {
                                MaterialTheme.colorScheme.onTertiaryContainer
                            },
                            onClick = { onStartQuiz(ExamMode.MISTAKE_REVIEW) },
                            modifier = Modifier.testTag("exam_mistake_review_card")
                        )
                    }

                    item {
                        ExamModeCard(
                            title = "Test Exprés (10 preguntas)",
                            description = "Entrenamiento rápido de 5 minutos priorizando tus temas menos practicados y fallos.",
                            badge = "Rápido",
                            icon = Icons.Rounded.Bolt,
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                            onClick = { onStartQuiz(ExamMode.EXPRESS_10) },
                            modifier = Modifier.testTag("exam_express_card")
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.History,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Historial de Exámenes (${uiState.examAttempts.size})",
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }

                    if (uiState.examAttempts.isEmpty()) {
                        item {
                            Card(
                                shape = MaterialTheme.shapes.medium,
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Todavía no has completado ningún test. Haz tu primer Simulacro Oficial o Test Exprés para ver aquí tu evolución.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    } else {
                        items(uiState.examAttempts.take(15), key = { it.id }) { attempt ->
                            AttemptHistoryRow(attempt = attempt)
                        }
                    }

                    item { Spacer(modifier = Modifier.height(12.dp)) }
                }
            }
        }
    }
}

@Composable
private fun TrickHighlightBanner(
    trickCount: Int,
    onStartTrickMode: () -> Unit
) {
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_trampas_alert),
                contentDescription = "Ilustración de señal de advertencia para preguntas trampa DGT",
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.scrim.copy(alpha = 0.90f),
                                MaterialTheme.colorScheme.scrim.copy(alpha = 0.72f),
                                MaterialTheme.colorScheme.scrim.copy(alpha = 0.45f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatusPill(
                    text = "ANTITRAMPAS DGT · $trickCount PREGUNTAS",
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                )
                Text(
                    text = "Especial Preguntas Trampa",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White
                )
                Text(
                    text = "Domina las palabras engañosas ('salvo', R-107 vs R-201, 15+30 min, 56 días de tacógrafo) que hacen suspender a la mayoría.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Button(
                    onClick = onStartTrickMode,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("exam_trick_mode_button")
                ) {
                    Icon(Icons.Rounded.WarningAmber, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Entrenar Preguntas Trampa")
                }
            }
        }
    }
}

@Composable
private fun ExamModeCard(
    title: String,
    description: String,
    badge: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = contentColor,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = contentColor
                    )
                    StatusPill(
                        text = badge,
                        containerColor = contentColor.copy(alpha = 0.14f),
                        contentColor = contentColor
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = contentColor.copy(alpha = 0.85f)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Iniciar",
                tint = contentColor
            )
        }
    }
}

@Composable
private fun AttemptHistoryRow(attempt: ExamAttemptEntity) {
    val formatter = SimpleDateFormat("dd MMM · HH:mm", Locale("es", "ES"))
    val dateStr = formatter.format(Date(attempt.timestamp))

    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = attempt.title,
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "$dateStr · ${formatDuration(attempt.durationSeconds)} · ${attempt.wrongCount} fallos",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            StatusPill(
                text = if (attempt.passed) {
                    "APTO ${attempt.correctCount}/${attempt.totalQuestions}"
                } else {
                    "NO APTO ${attempt.correctCount}/${attempt.totalQuestions}"
                },
                containerColor = if (attempt.passed) {
                    MaterialTheme.colorScheme.tertiaryContainer
                } else {
                    MaterialTheme.colorScheme.errorContainer
                },
                contentColor = if (attempt.passed) {
                    MaterialTheme.colorScheme.onTertiaryContainer
                } else {
                    MaterialTheme.colorScheme.onErrorContainer
                }
            )
        }
    }
}
