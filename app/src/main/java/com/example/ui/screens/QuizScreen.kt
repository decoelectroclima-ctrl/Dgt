package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.ExamMode
import com.example.data.model.QuestionEntity
import com.example.ui.components.StatusPill
import com.example.ui.components.TrickQuestionBadge
import com.example.ui.components.formatDuration
import com.example.ui.viewmodel.QuizUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    uiState: QuizUiState,
    onExit: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onPrevQuestion: () -> Unit,
    onNextQuestion: () -> Unit,
    onToggleImmediateCorrection: () -> Unit,
    onFinishExam: () -> Unit,
    onRetry: () -> Unit,
    onOpenNextLesson: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var showExitConfirm by remember { mutableStateOf(false) }

    val handleBack = {
        if (uiState is QuizUiState.Active && uiState.answeredCount > 0) {
            showExitConfirm = true
        } else {
            onExit()
        }
    }

    BackHandler(onBack = handleBack)

    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text("¿Salir del test?") },
            text = { Text("Si sales ahora perderás el progreso de este intento.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showExitConfirm = false
                        onExit()
                    }
                ) {
                    Text("Salir", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) {
                    Text("Continuar test")
                }
            }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                title = {
                    val title = when (uiState) {
                        QuizUiState.Loading -> "Preparando test..."
                        QuizUiState.EmptyMistakes -> "Repaso de Fallos"
                        is QuizUiState.Active -> uiState.title
                        is QuizUiState.Completed -> "Resultados del Test"
                    }
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = handleBack,
                        modifier = Modifier.testTag("quiz_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Cerrar test"
                        )
                    }
                },
                actions = {
                    if (uiState is QuizUiState.Active) {
                        val timerText = uiState.remainingSeconds?.let { formatDuration(it) }
                            ?: formatDuration(uiState.elapsedSeconds)
                        val isLowTime = (uiState.remainingSeconds ?: Int.MAX_VALUE) <= 180
                        Surface(
                            color = if (isLowTime) {
                                MaterialTheme.colorScheme.errorContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            shape = CircleShape,
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Timer,
                                    contentDescription = "Tiempo",
                                    modifier = Modifier.size(16.dp),
                                    tint = if (isLowTime) {
                                        MaterialTheme.colorScheme.onErrorContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = timerText,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isLowTime) {
                                        MaterialTheme.colorScheme.onErrorContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        when (uiState) {
            QuizUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            QuizUiState.EmptyMistakes -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        shape = MaterialTheme.shapes.extraLarge,
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        ),
                        modifier = Modifier.widthIn(max = 520.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DoneAll,
                                contentDescription = "Sin fallos pendientes",
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(52.dp)
                            )
                            Text(
                                text = "¡Enhorabuena! 0 fallos pendientes",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Cada pregunta que falles en los tests aparecerá aquí automáticamente para que la repases hasta dominarla.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                textAlign = TextAlign.Center
                            )
                            Button(
                                onClick = onExit,
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("empty_mistakes_back_button")
                            ) {
                                Text("Volver")
                            }
                        }
                    }
                }
            }
            is QuizUiState.Active -> {
                ActiveQuizContent(
                    state = uiState,
                    onSelectOption = onSelectOption,
                    onGoToQuestion = onGoToQuestion,
                    onPrevQuestion = onPrevQuestion,
                    onNextQuestion = onNextQuestion,
                    onToggleImmediateCorrection = onToggleImmediateCorrection,
                    onFinishExam = onFinishExam,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
            is QuizUiState.Completed -> {
                CompletedQuizContent(
                    state = uiState,
                    onRetry = onRetry,
                    onExit = onExit,
                    onOpenNextLesson = onOpenNextLesson,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
        }
    }
}

@Composable
private fun ActiveQuizContent(
    state: QuizUiState.Active,
    onSelectOption: (Int) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onPrevQuestion: () -> Unit,
    onNextQuestion: () -> Unit,
    onToggleImmediateCorrection: () -> Unit,
    onFinishExam: () -> Unit,
    modifier: Modifier = Modifier
) {
    val question = state.currentQuestion
    val selectedOption = state.currentSelectedOption
    val isRevealed = state.immediateCorrection && selectedOption != null

    Box(
        modifier = modifier.navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            // Navegador horizontal de preguntas + toggle de corrección inmediata
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(state.questions) { index, q ->
                    val ans = state.selectedAnswers[q.id]
                    val isCurrent = index == state.currentIndex
                    val chipBg = when {
                        isCurrent -> MaterialTheme.colorScheme.primary
                        state.immediateCorrection && ans != null && ans == q.correctOption ->
                            MaterialTheme.colorScheme.tertiaryContainer
                        state.immediateCorrection && ans != null && ans != q.correctOption ->
                            MaterialTheme.colorScheme.errorContainer
                        ans != null -> MaterialTheme.colorScheme.primaryContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                    val chipText = when {
                        isCurrent -> MaterialTheme.colorScheme.onPrimary
                        state.immediateCorrection && ans != null && ans == q.correctOption ->
                            MaterialTheme.colorScheme.onTertiaryContainer
                        state.immediateCorrection && ans != null && ans != q.correctOption ->
                            MaterialTheme.colorScheme.onErrorContainer
                        ans != null -> MaterialTheme.colorScheme.onPrimaryContainer
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    Surface(
                        color = chipBg,
                        shape = CircleShape,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .clickable { onGoToQuestion(index) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = (index + 1).toString(),
                                style = MaterialTheme.typography.labelMedium,
                                color = chipText
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Pregunta ${state.currentIndex + 1} de ${state.questions.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    FilterChip(
                        selected = state.immediateCorrection,
                        onClick = onToggleImmediateCorrection,
                        label = {
                            Text(
                                if (state.immediateCorrection) "Autocorrección: SÍ" else "Modo examen"
                            )
                        },
                        modifier = Modifier.testTag("toggle_immediate_correction_chip")
                    )
                }

                if (question.isTrickQuestion && (state.mode == ExamMode.TRICK_MODE || isRevealed)) {
                    TrickQuestionBadge()
                }

                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = question.statement,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(18.dp)
                    )
                }

                val options = listOf(question.optionA, question.optionB, question.optionC)
                val letters = listOf("A", "B", "C")

                options.forEachIndexed { idx, optionText ->
                    val isSelected = selectedOption == idx
                    val isCorrectOption = idx == question.correctOption

                    val borderColor = when {
                        isRevealed && isCorrectOption -> MaterialTheme.colorScheme.tertiary
                        isRevealed && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.error
                        isSelected -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    }
                    val containerColor = when {
                        isRevealed && isCorrectOption -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                        isRevealed && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
                        isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        else -> MaterialTheme.colorScheme.surface
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .clickable { onSelectOption(idx) }
                            .testTag("quiz_option_$idx"),
                        shape = MaterialTheme.shapes.medium,
                        border = BorderStroke(if (isSelected || (isRevealed && isCorrectOption)) 2.dp else 1.dp, borderColor),
                        colors = CardDefaults.cardColors(containerColor = containerColor)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = when {
                                    isRevealed && isCorrectOption -> MaterialTheme.colorScheme.tertiary
                                    isRevealed && isSelected -> MaterialTheme.colorScheme.error
                                    isSelected -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = letters[idx],
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (isSelected || (isRevealed && isCorrectOption)) {
                                            MaterialTheme.colorScheme.onPrimary
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        }
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = optionText,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.weight(1f)
                            )
                            if (isRevealed && isCorrectOption) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Respuesta correcta",
                                    tint = MaterialTheme.colorScheme.tertiary
                                )
                            } else if (isRevealed && isSelected) {
                                Icon(
                                    imageVector = Icons.Rounded.Cancel,
                                    contentDescription = "Respuesta incorrecta",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }

                // Panel de explicación inmediata del fallo / acierto
                AnimatedVisibility(visible = isRevealed) {
                    val isCorrect = selectedOption == question.correctOption
                    ExplanationCard(
                        question = question,
                        isCorrect = isCorrect
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
            }

            // Barra inferior de navegación de preguntas
            Surface(
                tonalElevation = 3.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPrevQuestion,
                        enabled = state.currentIndex > 0,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("quiz_prev_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Anterior")
                    }

                    if (state.currentIndex < state.questions.lastIndex) {
                        Button(
                            onClick = onNextQuestion,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("quiz_next_button")
                        ) {
                            Text("Siguiente (${state.answeredCount}/${state.questions.size})")
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                        }
                    } else {
                        Button(
                            onClick = onFinishExam,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.tertiary,
                                contentColor = MaterialTheme.colorScheme.onTertiary
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("quiz_finish_button")
                        ) {
                            Icon(Icons.Rounded.DoneAll, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Finalizar y Corregir")
                        }
                    }

                    if (state.currentIndex < state.questions.lastIndex) {
                        FilledTonalButton(
                            onClick = onFinishExam,
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("quiz_early_finish_button")
                        ) {
                            Text("Corregir")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExplanationCard(
    question: QuestionEntity,
    isCorrect: Boolean
) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (isCorrect) {
                MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)
            } else {
                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
            }
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Info,
                    contentDescription = null,
                    tint = if (isCorrect) {
                        MaterialTheme.colorScheme.onTertiaryContainer
                    } else {
                        MaterialTheme.colorScheme.onErrorContainer
                    }
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (isCorrect) "¡Correcto! Regla DGT:" else "Explicación del fallo:",
                    style = MaterialTheme.typography.titleSmall,
                    color = if (isCorrect) {
                        MaterialTheme.colorScheme.onTertiaryContainer
                    } else {
                        MaterialTheme.colorScheme.onErrorContainer
                    }
                )
            }

            Text(
                text = question.explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isCorrect) {
                    MaterialTheme.colorScheme.onTertiaryContainer
                } else {
                    MaterialTheme.colorScheme.onErrorContainer
                }
            )

            if (question.isTrickQuestion && question.trickWarning.isNotBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WarningAmber,
                            contentDescription = "Alerta de trampa",
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = question.trickWarning,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CompletedQuizContent(
    state: QuizUiState.Completed,
    onRetry: () -> Unit,
    onExit: () -> Unit,
    onOpenNextLesson: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var showOnlyMistakes by remember { mutableStateOf(state.wrongCount > 0) }
    val displayedQuestions = remember(state, showOnlyMistakes) {
        if (showOnlyMistakes) {
            state.questions.filter { state.selectedAnswers[it.id] != it.correctOption }
        } else {
            state.questions
        }
    }

    Box(
        modifier = modifier.navigationBarsPadding(),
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
                Card(
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = CardDefaults.cardColors(
                        containerColor = if (state.passed) {
                            MaterialTheme.colorScheme.tertiaryContainer
                        } else {
                            MaterialTheme.colorScheme.errorContainer
                        }
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatusPill(
                            text = if (state.passed) "RESULTADO: APTO" else "RESULTADO: NO APTO",
                            containerColor = if (state.passed) {
                                MaterialTheme.colorScheme.tertiary
                            } else {
                                MaterialTheme.colorScheme.error
                            },
                            contentColor = if (state.passed) {
                                MaterialTheme.colorScheme.onTertiary
                            } else {
                                MaterialTheme.colorScheme.onError
                            }
                        )
                        Text(
                            text = "${state.correctCount} aciertos de ${state.questions.size} (${state.wrongCount} fallos)",
                            style = MaterialTheme.typography.headlineSmall,
                            color = if (state.passed) {
                                MaterialTheme.colorScheme.onTertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.onErrorContainer
                            }
                        )
                        val progressMessage = when {
                            state.mode == ExamMode.LESSON && state.passed && state.nextLessonId != null ->
                                "¡Lección asimilada! Has desbloqueado la Lección ${state.nextLessonId}. Tiempo: ${formatDuration(state.elapsedSeconds)}."
                            state.mode == ExamMode.LESSON && state.passed ->
                                "¡Has superado todas las lecciones del temario DGT! Tiempo: ${formatDuration(state.elapsedSeconds)}."
                            state.mode == ExamMode.LESSON && !state.passed ->
                                "Lección no superada aún: necesitas ≥ 90% (máx. 2 fallos en 20 preguntas) para pasar a la siguiente lección. Cada intento mezcla preguntas y respuestas."
                            else ->
                                "Tiempo empleado: ${formatDuration(state.elapsedSeconds)} · Criterio DGT: máximo ${if (state.questions.size >= 20) "2 fallos" else "10% de fallos"}."
                        }
                        Text(
                            text = progressMessage,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (state.passed) {
                                MaterialTheme.colorScheme.onTertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.onErrorContainer
                            }
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onRetry,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("quiz_retry_button")
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (state.mode == ExamMode.LESSON && !state.passed) "Nuevo Mezclado" else "Repetir")
                            }
                            if (state.nextLessonId != null) {
                                Button(
                                    onClick = { onOpenNextLesson(state.nextLessonId) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("quiz_next_lesson_button")
                                ) {
                                    Text("Lección ${state.nextLessonId}")
                                    Spacer(Modifier.width(6.dp))
                                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                                }
                            } else {
                                Button(
                                    onClick = onExit,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("quiz_done_button")
                                ) {
                                    Text("Finalizar")
                                }
                            }
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Revisión y explicación de fallos",
                        style = MaterialTheme.typography.titleLarge
                    )
                    if (state.wrongCount > 0) {
                        FilterChip(
                            selected = showOnlyMistakes,
                            onClick = { showOnlyMistakes = !showOnlyMistakes },
                            label = {
                                Text(if (showOnlyMistakes) "Solo fallos (${state.wrongCount})" else "Ver todas")
                            }
                        )
                    }
                }
            }

            itemsIndexed(displayedQuestions, key = { _, q -> q.id }) { _, q ->
                val selected = state.selectedAnswers[q.id]
                val isCorrect = selected == q.correctOption
                val options = listOf(q.optionA, q.optionB, q.optionC)
                val letters = listOf("A", "B", "C")

                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatusPill(
                                text = when {
                                    selected == null -> "SIN RESPONDER"
                                    isCorrect -> "ACIERTO"
                                    else -> "FALLO"
                                },
                                containerColor = if (isCorrect) {
                                    MaterialTheme.colorScheme.tertiaryContainer
                                } else {
                                    MaterialTheme.colorScheme.errorContainer
                                },
                                contentColor = if (isCorrect) {
                                    MaterialTheme.colorScheme.onTertiaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onErrorContainer
                                }
                            )
                            if (q.isTrickQuestion) {
                                TrickQuestionBadge()
                            }
                        }

                        Text(
                            text = q.statement,
                            style = MaterialTheme.typography.titleSmall
                        )

                        if (!isCorrect && selected != null) {
                            Text(
                                text = "Tu respuesta (${letters[selected]}): ${options[selected]}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                        Text(
                            text = "Correcta (${letters[q.correctOption]}): ${options[q.correctOption]}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.tertiary
                        )

                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = MaterialTheme.shapes.small,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = q.explanation,
                                    style = MaterialTheme.typography.bodySmall
                                )
                                if (q.isTrickQuestion && q.trickWarning.isNotBlank()) {
                                    Text(
                                        text = q.trickWarning,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
