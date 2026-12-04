package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.ExamMode
import com.example.data.model.QuestionEntity
import com.example.data.repository.CarnetCRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface QuizUiState {
    data object Loading : QuizUiState
    data object EmptyMistakes : QuizUiState
    data class Active(
        val mode: ExamMode,
        val title: String,
        val questions: List<QuestionEntity>,
        val currentIndex: Int,
        val selectedAnswers: Map<String, Int>,
        val immediateCorrection: Boolean,
        val elapsedSeconds: Int,
        val timeLimitSeconds: Int? // 1200s (20 min) para Simulacro Oficial DGT
    ) : QuizUiState {
        val currentQuestion: QuestionEntity get() = questions[currentIndex]
        val currentSelectedOption: Int? get() = selectedAnswers[currentQuestion.id]
        val answeredCount: Int get() = selectedAnswers.size
        val remainingSeconds: Int? get() = timeLimitSeconds?.let { (it - elapsedSeconds).coerceAtLeast(0) }
    }

    data class Completed(
        val mode: ExamMode,
        val lessonId: Int?,
        val nextLessonId: Int?,
        val title: String,
        val questions: List<QuestionEntity>,
        val selectedAnswers: Map<String, Int>,
        val correctCount: Int,
        val wrongCount: Int,
        val passed: Boolean,
        val elapsedSeconds: Int
    ) : QuizUiState
}

class QuizViewModel(
    private val repository: CarnetCRepository,
    private val mode: ExamMode,
    private val lessonId: Int?
) : ViewModel() {

    private val _uiState = MutableStateFlow<QuizUiState>(QuizUiState.Loading)
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var savedResults = false

    init {
        loadQuiz()
    }

    fun loadQuiz() {
        timerJob?.cancel()
        savedResults = false
        _uiState.value = QuizUiState.Loading

        viewModelScope.launch {
            repository.ensureSeeded()
            val questions = repository.buildQuizQuestions(mode, lessonId)
            if (questions.isEmpty()) {
                _uiState.value = QuizUiState.EmptyMistakes
                return@launch
            }

            val title = when (mode) {
                ExamMode.LESSON -> {
                    val lesson = lessonId?.let { repository.getLesson(it) }
                    if (lesson != null) "Examen Tema ${lesson.number}: ${lesson.title}" else "Examen de Lección"
                }
                ExamMode.OFFICIAL_SIM -> "Simulacro Oficial DGT (20 preguntas)"
                ExamMode.TRICK_MODE -> "Especial Preguntas Trampa"
                ExamMode.MISTAKE_REVIEW -> "Repaso de Fallos Pendientes"
                ExamMode.EXPRESS_10 -> "Test Exprés (10 preguntas)"
            }

            val timeLimit = if (mode == ExamMode.OFFICIAL_SIM) 20 * 60 else null
            val immediateDefault = mode != ExamMode.OFFICIAL_SIM

            _uiState.value = QuizUiState.Active(
                mode = mode,
                title = title,
                questions = questions,
                currentIndex = 0,
                selectedAnswers = emptyMap(),
                immediateCorrection = immediateDefault,
                elapsedSeconds = 0,
                timeLimitSeconds = timeLimit
            )
            startTimer()
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val current = _uiState.value
                if (current is QuizUiState.Active) {
                    val nextElapsed = current.elapsedSeconds + 1
                    _uiState.value = current.copy(elapsedSeconds = nextElapsed)
                    if (current.timeLimitSeconds != null && nextElapsed >= current.timeLimitSeconds) {
                        finishExam()
                        break
                    }
                } else {
                    break
                }
            }
        }
    }

    fun toggleImmediateCorrection() {
        _uiState.update { state ->
            if (state is QuizUiState.Active) {
                state.copy(immediateCorrection = !state.immediateCorrection)
            } else state
        }
    }

    fun selectOption(optionIndex: Int) {
        val current = _uiState.value as? QuizUiState.Active ?: return
        val q = current.currentQuestion
        if (current.immediateCorrection && current.selectedAnswers.containsKey(q.id)) {
            return
        }

        val updatedMap = current.selectedAnswers.toMutableMap().apply {
            put(q.id, optionIndex)
        }
        _uiState.value = current.copy(selectedAnswers = updatedMap)
    }

    fun goToQuestion(index: Int) {
        _uiState.update { state ->
            if (state is QuizUiState.Active && index in state.questions.indices) {
                state.copy(currentIndex = index)
            } else state
        }
    }

    fun nextQuestion() {
        val current = _uiState.value as? QuizUiState.Active ?: return
        if (current.currentIndex < current.questions.lastIndex) {
            _uiState.value = current.copy(currentIndex = current.currentIndex + 1)
        }
    }

    fun previousQuestion() {
        val current = _uiState.value as? QuizUiState.Active ?: return
        if (current.currentIndex > 0) {
            _uiState.value = current.copy(currentIndex = current.currentIndex - 1)
        }
    }

    fun finishExam() {
        val current = _uiState.value as? QuizUiState.Active ?: return
        if (savedResults) return
        savedResults = true
        timerJob?.cancel()

        val questions = current.questions
        val answers = current.selectedAnswers
        var correct = 0
        questions.forEach { q ->
            val selected = answers[q.id]
            if (selected == q.correctOption) correct++
        }
        val wrong = questions.size - correct
        val passed = if (questions.size >= 20) {
            wrong <= 2
        } else {
            val pct = if (questions.isEmpty()) 0 else (correct * 100) / questions.size
            pct >= 90
        }

        val nextLessonId = if (current.mode == ExamMode.LESSON && passed && lessonId != null && lessonId < 22) {
            lessonId + 1
        } else {
            null
        }

        viewModelScope.launch {
            questions.forEach { q ->
                val selected = answers[q.id]
                if (selected != null) {
                    repository.recordQuestionAnswer(q.id, selected == q.correctOption)
                }
            }
            repository.saveExamAttempt(
                mode = current.mode,
                lessonId = lessonId,
                title = current.title,
                totalQuestions = questions.size,
                correctCount = correct,
                durationSeconds = current.elapsedSeconds
            )
        }

        _uiState.value = QuizUiState.Completed(
            mode = current.mode,
            lessonId = lessonId,
            nextLessonId = nextLessonId,
            title = current.title,
            questions = questions,
            selectedAnswers = answers,
            correctCount = correct,
            wrongCount = wrong,
            passed = passed,
            elapsedSeconds = current.elapsedSeconds
        )
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
