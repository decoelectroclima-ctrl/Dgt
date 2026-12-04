package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.FlashcardEntity
import com.example.data.model.LessonEntity
import com.example.data.model.QuestionEntity
import com.example.data.repository.CarnetCRepository
import com.example.data.seed.DgtAudioGuides
import com.example.data.seed.DgtVideoChapters
import com.example.data.seed.LessonAudioGuide
import com.example.data.seed.VideoClipChapter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface LessonStudyUiState {
    data object Loading : LessonStudyUiState
    data class Ready(
        val lesson: LessonEntity,
        val summaryBullets: List<String>,
        val audioGuide: LessonAudioGuide?,
        val videoChapters: List<VideoClipChapter>,
        val allCards: List<FlashcardEntity>,
        val visibleCards: List<FlashcardEntity>,
        val trapQuestions: List<QuestionEntity>,
        val totalQuestions: Int,
        val onlyTrapsOrPending: Boolean,
        val currentIndex: Int,
        val isFlipped: Boolean
    ) : LessonStudyUiState
}

class LessonStudyViewModel(
    private val repository: CarnetCRepository,
    private val lessonId: Int
) : ViewModel() {

    private val onlyTrapsOrPending = MutableStateFlow(false)
    private val currentIndex = MutableStateFlow(0)
    private val isFlipped = MutableStateFlow(false)

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            repository.markLessonStudied(lessonId)
        }
    }

    val uiState: StateFlow<LessonStudyUiState> = combine(
        repository.observeLesson(lessonId),
        repository.observeFlashcardsForLesson(lessonId),
        repository.allQuestionsFlow,
        onlyTrapsOrPending,
        currentIndex,
        isFlipped
    ) { values ->
        val lesson = values[0] as LessonEntity?
        @Suppress("UNCHECKED_CAST")
        val cards = values[1] as List<FlashcardEntity>
        @Suppress("UNCHECKED_CAST")
        val allQuestions = values[2] as List<QuestionEntity>
        val filterActive = values[3] as Boolean
        val idx = values[4] as Int
        val flipped = values[5] as Boolean

        if (lesson == null) {
            LessonStudyUiState.Loading
        } else {
            val lessonQuestions = allQuestions.filter { it.lessonId == lessonId }
            val visible = if (filterActive) {
                cards.filter { it.isTrapFocus || it.masteryLevel != 2 }
            } else {
                cards
            }
            val safeIndex = if (visible.isEmpty()) 0 else idx.coerceIn(0, visible.lastIndex)

            LessonStudyUiState.Ready(
                lesson = lesson,
                summaryBullets = lesson.summaryPoints.split("\n").filter { it.isNotBlank() },
                audioGuide = DgtAudioGuides.forLesson(lessonId),
                videoChapters = DgtVideoChapters.chaptersForLesson(lessonId),
                allCards = cards,
                visibleCards = visible,
                trapQuestions = lessonQuestions.filter { it.isTrickQuestion },
                totalQuestions = lessonQuestions.size,
                onlyTrapsOrPending = filterActive,
                currentIndex = safeIndex,
                isFlipped = flipped
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LessonStudyUiState.Loading
    )

    fun toggleFlip() {
        isFlipped.value = !isFlipped.value
    }

    fun selectCard(index: Int) {
        isFlipped.value = false
        currentIndex.value = index.coerceAtLeast(0)
    }

    fun nextCard(totalVisible: Int) {
        if (totalVisible > 0) {
            isFlipped.value = false
            currentIndex.value = (currentIndex.value + 1).coerceAtMost(totalVisible - 1)
        }
    }

    fun prevCard() {
        isFlipped.value = false
        currentIndex.value = (currentIndex.value - 1).coerceAtLeast(0)
    }

    fun toggleFilter() {
        isFlipped.value = false
        currentIndex.value = 0
        onlyTrapsOrPending.value = !onlyTrapsOrPending.value
    }

    fun markCardMastery(flashcardId: String, level: Int, totalVisible: Int) {
        viewModelScope.launch {
            repository.updateFlashcardMastery(flashcardId, level)
            if (currentIndex.value < totalVisible - 1) {
                isFlipped.value = false
                currentIndex.value = currentIndex.value + 1
            } else {
                isFlipped.value = false
            }
        }
    }
}
