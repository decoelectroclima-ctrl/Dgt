package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.ExamAttemptEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.LessonEntity
import com.example.data.model.QuestionEntity
import com.example.data.repository.CarnetCRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class LessonProgressSummary(
    val lesson: LessonEntity,
    val totalCards: Int,
    val masteredCards: Int,
    val reviewCards: Int,
    val totalQuestions: Int,
    val trickQuestions: Int,
    val pendingMistakes: Int,
    val isUnlocked: Boolean
) {
    val isLessonPassed: Boolean
        get() = (lesson.bestScorePercent ?: 0) >= 90

    val cardsProgress: Float
        get() = if (totalCards == 0) 0f else masteredCards.toFloat() / totalCards.toFloat()
}

sealed interface DashboardUiState {
    data object Loading : DashboardUiState
    data class Ready(
        val lessons: List<LessonProgressSummary>,
        val readinessPercent: Int,
        val totalMasteredCards: Int,
        val totalCards: Int,
        val passedLessonsCount: Int,
        val pendingMistakes: List<QuestionEntity>,
        val trickQuestionsCount: Int,
        val totalQuestionsCount: Int,
        val examAttempts: List<ExamAttemptEntity>,
        val recommendedLesson: LessonProgressSummary?
    ) : DashboardUiState
}

class MainDashboardViewModel(
    private val repository: CarnetCRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    val uiState: StateFlow<DashboardUiState> = combine(
        repository.lessonsFlow,
        repository.allFlashcardsFlow,
        repository.allQuestionsFlow,
        repository.pendingReviewQuestionsFlow,
        repository.examAttemptsFlow
    ) { lessons, flashcards, questions, pendingMistakes, attempts ->
        if (lessons.isEmpty()) {
            DashboardUiState.Loading
        } else {
            val sortedLessons = lessons.sortedBy { it.number }
            val cardsByLesson: Map<Int, List<FlashcardEntity>> = flashcards.groupBy { it.lessonId }
            val questionsByLesson: Map<Int, List<QuestionEntity>> = questions.groupBy { it.lessonId }

            var previousPassed = true
            val summaries = sortedLessons.mapIndexed { index, lesson ->
                val cards = cardsByLesson[lesson.id].orEmpty()
                val qs = questionsByLesson[lesson.id].orEmpty()
                val unlocked = index == 0 || previousPassed
                val passed = (lesson.bestScorePercent ?: 0) >= 90
                previousPassed = passed

                LessonProgressSummary(
                    lesson = lesson,
                    totalCards = cards.size,
                    masteredCards = cards.count { it.masteryLevel == 2 },
                    reviewCards = cards.count { it.masteryLevel == 1 },
                    totalQuestions = qs.size,
                    trickQuestions = qs.count { it.isTrickQuestion },
                    pendingMistakes = qs.count { it.pendingReview },
                    isUnlocked = unlocked
                )
            }

            val totalCards = flashcards.size.coerceAtLeast(1)
            val masteredCards = flashcards.count { it.masteryLevel == 2 }
            val passedLessons = summaries.count { it.isLessonPassed }
            val answeredCleanCount = questions.count { it.timesAnswered > 0 && !it.pendingReview }
            val recentAttempts = attempts.take(5)
            val avgRecentAccuracy = if (recentAttempts.isEmpty()) {
                0f
            } else {
                recentAttempts.map {
                    if (it.totalQuestions == 0) 0f else it.correctCount.toFloat() / it.totalQuestions.toFloat()
                }.average().toFloat()
            }

            val readiness = calculateReadinessPercent(
                passedLessons = passedLessons,
                totalLessons = lessons.size,
                masteredCards = masteredCards,
                totalCards = totalCards,
                answeredCleanQuestions = answeredCleanCount,
                totalQuestions = questions.size,
                avgRecentAccuracy = avgRecentAccuracy
            )

            val recommended = summaries.firstOrNull { it.isUnlocked && !it.isLessonPassed }
                ?: summaries.lastOrNull { it.isUnlocked }
                ?: summaries.firstOrNull()

            DashboardUiState.Ready(
                lessons = summaries,
                readinessPercent = readiness,
                totalMasteredCards = masteredCards,
                totalCards = flashcards.size,
                passedLessonsCount = passedLessons,
                pendingMistakes = pendingMistakes,
                trickQuestionsCount = questions.count { it.isTrickQuestion },
                totalQuestionsCount = questions.size,
                examAttempts = attempts,
                recommendedLesson = recommended
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardUiState.Loading
    )

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
        }
    }

    companion object {
        /**
         * Calcula el porcentaje real de preparación ponderando por el temario completo:
         * - 60% lecciones aprobadas (sobre las 22 totales)
         * - 20% fichas de estudio dominadas (sobre las 88 totales)
         * - 20% precisión reciente en exámenes escalada por el porcentaje del temario cubierto
         */
        fun calculateReadinessPercent(
            passedLessons: Int,
            totalLessons: Int,
            masteredCards: Int,
            totalCards: Int,
            answeredCleanQuestions: Int,
            totalQuestions: Int,
            avgRecentAccuracy: Float
        ): Int {
            val safeTotalLessons = totalLessons.coerceAtLeast(1)
            val safeTotalCards = totalCards.coerceAtLeast(1)
            val safeTotalQuestions = totalQuestions.coerceAtLeast(1)

            val lessonRatio = (passedLessons.toFloat() / safeTotalLessons).coerceIn(0f, 1f)
            val cardRatio = (masteredCards.toFloat() / safeTotalCards).coerceIn(0f, 1f)
            val cleanQuestionRatio = (answeredCleanQuestions.toFloat() / safeTotalQuestions).coerceIn(0f, 1f)

            // La precisión reciente solo aporta puntos en proporción al temario realmente trabajado
            val coverageRatio = maxOf(lessonRatio, cleanQuestionRatio)
            val normalizedAccuracy = (avgRecentAccuracy / 0.95f).coerceIn(0f, 1f)

            val score = (lessonRatio * 60f) +
                (cardRatio * 20f) +
                (normalizedAccuracy * coverageRatio * 20f)

            return kotlin.math.round(score).toInt().coerceIn(0, 100)
        }
    }
}
