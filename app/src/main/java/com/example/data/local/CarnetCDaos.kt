package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.ExamAttemptEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.LessonEntity
import com.example.data.model.QuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonDao {
    @Query("SELECT * FROM lessons ORDER BY number ASC")
    fun observeAllLessons(): Flow<List<LessonEntity>>

    @Query("SELECT * FROM lessons WHERE id = :lessonId")
    fun observeLessonById(lessonId: Int): Flow<LessonEntity?>

    @Query("SELECT * FROM lessons WHERE id = :lessonId")
    suspend fun getLessonById(lessonId: Int): LessonEntity?

    @Query("SELECT COUNT(*) FROM lessons")
    suspend fun countLessons(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(lessons: List<LessonEntity>)

    @Query(
        "UPDATE lessons SET bestScorePercent = CASE WHEN bestScorePercent IS NULL OR :score > bestScorePercent THEN :score ELSE bestScorePercent END, " +
            "attemptsCount = attemptsCount + 1, lastStudiedAt = :timestamp WHERE id = :lessonId"
    )
    suspend fun recordLessonTestResult(lessonId: Int, score: Int, timestamp: Long)

    @Query("UPDATE lessons SET lastStudiedAt = :timestamp WHERE id = :lessonId")
    suspend fun markLessonStudied(lessonId: Int, timestamp: Long)

    @Query("UPDATE lessons SET subtitle = :subtitle, summaryPoints = :summaryPoints WHERE id = :lessonId")
    suspend fun updateLessonDetails(lessonId: Int, subtitle: String, summaryPoints: String)

    @Query("UPDATE lessons SET bestScorePercent = NULL, attemptsCount = 0, lastStudiedAt = NULL")
    suspend fun resetProgress()
}

@Dao
interface FlashcardDao {
    @Query("SELECT * FROM flashcards ORDER BY lessonId ASC, id ASC")
    fun observeAllFlashcards(): Flow<List<FlashcardEntity>>

    @Query("SELECT * FROM flashcards WHERE lessonId = :lessonId ORDER BY id ASC")
    fun observeFlashcardsByLesson(lessonId: Int): Flow<List<FlashcardEntity>>

    @Query("SELECT * FROM flashcards WHERE lessonId = :lessonId ORDER BY id ASC")
    suspend fun getFlashcardsByLesson(lessonId: Int): List<FlashcardEntity>

    @Query("SELECT * FROM flashcards WHERE id = :flashcardId")
    suspend fun getFlashcardById(flashcardId: String): FlashcardEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(flashcards: List<FlashcardEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIgnoreAll(flashcards: List<FlashcardEntity>)

    @Query(
        "UPDATE flashcards SET lessonId = :lessonId, title = :title, frontQuestion = :frontQuestion, " +
            "backAnswer = :backAnswer, mnemonicTip = :mnemonicTip, isTrapFocus = :isTrapFocus " +
            "WHERE id = :id"
    )
    suspend fun updateFlashcardContent(
        id: String,
        lessonId: Int,
        title: String,
        frontQuestion: String,
        backAnswer: String,
        mnemonicTip: String,
        isTrapFocus: Boolean
    )

    @Query("UPDATE flashcards SET masteryLevel = :level WHERE id = :flashcardId")
    suspend fun updateMastery(flashcardId: String, level: Int)

    @Query("UPDATE flashcards SET masteryLevel = 0")
    suspend fun resetAllMastery()
}

@Dao
interface QuestionDao {
    @Query("SELECT * FROM questions ORDER BY lessonId ASC, id ASC")
    fun observeAllQuestions(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE lessonId = :lessonId ORDER BY id ASC")
    suspend fun getQuestionsByLesson(lessonId: Int): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE isTrickQuestion = 1 ORDER BY lessonId ASC, id ASC")
    suspend fun getTrickQuestions(): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE pendingReview = 1 ORDER BY timesWrong DESC, id ASC")
    fun observePendingReviewQuestions(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE pendingReview = 1 ORDER BY timesWrong DESC, id ASC")
    suspend fun getPendingReviewQuestions(): List<QuestionEntity>

    @Query("SELECT * FROM questions")
    suspend fun getAllQuestions(): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE id = :questionId")
    suspend fun getQuestionById(questionId: String): QuestionEntity?

    @Query("SELECT COUNT(*) FROM questions")
    suspend fun countQuestions(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(questions: List<QuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIgnoreAll(questions: List<QuestionEntity>)

    @Query(
        "UPDATE questions SET lessonId = :lessonId, statement = :statement, optionA = :optionA, " +
            "optionB = :optionB, optionC = :optionC, correctOption = :correctOption, " +
            "explanation = :explanation, isTrickQuestion = :isTrickQuestion, trickWarning = :trickWarning " +
            "WHERE id = :id"
    )
    suspend fun updateQuestionContent(
        id: String,
        lessonId: Int,
        statement: String,
        optionA: String,
        optionB: String,
        optionC: String,
        correctOption: Int,
        explanation: String,
        isTrickQuestion: Boolean,
        trickWarning: String
    )

    @Query(
        "UPDATE questions SET timesAnswered = timesAnswered + 1, " +
            "timesWrong = timesWrong + CASE WHEN :isCorrect THEN 0 ELSE 1 END, " +
            "pendingReview = CASE WHEN :isCorrect THEN 0 ELSE 1 END " +
            "WHERE id = :questionId"
    )
    suspend fun recordAnswer(questionId: String, isCorrect: Boolean)

    @Query("UPDATE questions SET timesAnswered = 0, timesWrong = 0, pendingReview = 0")
    suspend fun resetAllStats()
}

@Dao
interface ExamAttemptDao {
    @Query("SELECT * FROM exam_attempts ORDER BY timestamp DESC")
    fun observeAllAttempts(): Flow<List<ExamAttemptEntity>>

    @Insert
    suspend fun insert(attempt: ExamAttemptEntity): Long

    @Query("DELETE FROM exam_attempts")
    suspend fun clearAll()
}
