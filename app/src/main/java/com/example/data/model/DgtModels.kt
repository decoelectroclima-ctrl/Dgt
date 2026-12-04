package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lessons")
data class LessonEntity(
    @PrimaryKey val id: Int,
    val number: Int,
    val title: String,
    val subtitle: String,
    val estimatedMinutes: Int,
    val iconKey: String,
    val summaryPoints: String,
    val bestScorePercent: Int? = null,
    val attemptsCount: Int = 0,
    val lastStudiedAt: Long? = null
)

@Entity(tableName = "flashcards")
data class FlashcardEntity(
    @PrimaryKey val id: String,
    val lessonId: Int,
    val title: String,
    val frontQuestion: String,
    val backAnswer: String,
    val mnemonicTip: String,
    val isTrapFocus: Boolean,
    val masteryLevel: Int = 0 // 0 = Pendiente, 1 = Repasar, 2 = Dominada
)

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey val id: String,
    val lessonId: Int,
    val statement: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val correctOption: Int, // 0 = A, 1 = B, 2 = C
    val explanation: String,
    val isTrickQuestion: Boolean,
    val trickWarning: String = "",
    val timesAnswered: Int = 0,
    val timesWrong: Int = 0,
    val pendingReview: Boolean = false
)

@Entity(tableName = "exam_attempts")
data class ExamAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val mode: String, // LESSON, OFFICIAL_SIM, TRICK_MODE, MISTAKE_REVIEW, EXPRESS_10
    val lessonId: Int? = null,
    val title: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val wrongCount: Int,
    val passed: Boolean,
    val durationSeconds: Int,
    val timestamp: Long = System.currentTimeMillis()
)

enum class ExamMode(val label: String) {
    LESSON("Test de Lección"),
    OFFICIAL_SIM("Simulacro Oficial DGT"),
    TRICK_MODE("Especial Preguntas Trampa"),
    MISTAKE_REVIEW("Repaso de Fallos"),
    EXPRESS_10("Test Exprés 10")
}
