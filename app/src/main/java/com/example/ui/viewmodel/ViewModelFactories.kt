package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.data.model.ExamMode
import com.example.data.repository.CarnetCRepository

class DashboardViewModelFactory(
    private val repository: CarnetCRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainDashboardViewModel(repository) as T
    }
}

class LessonStudyViewModelFactory(
    private val repository: CarnetCRepository,
    private val lessonId: Int
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LessonStudyViewModel(repository, lessonId) as T
    }
}

class QuizViewModelFactory(
    private val repository: CarnetCRepository,
    private val mode: ExamMode,
    private val lessonId: Int?
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return QuizViewModel(repository, mode, lessonId) as T
    }
}
