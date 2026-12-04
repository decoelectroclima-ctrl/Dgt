package com.example.data.repository

import androidx.room.withTransaction
import com.example.data.local.CarnetCDatabase
import com.example.data.model.ExamAttemptEntity
import com.example.data.model.ExamMode
import com.example.data.model.FlashcardEntity
import com.example.data.model.LessonEntity
import com.example.data.model.QuestionEntity
import com.example.data.seed.DgtSeedLessonsAndCards
import com.example.data.seed.DgtSeedQuestionsPart1
import com.example.data.seed.DgtSeedQuestionsPart2
import com.example.data.seed.DgtSeedQuestionsPart3
import com.example.data.seed.DgtSeedQuestionsPart4
import com.example.data.seed.DgtSeedQuestionsPart5
import com.example.data.seed.DgtSeedQuestionsPart6
import com.example.data.seed.DgtSeedQuestionsPart7
import com.example.data.seed.DgtSeedQuestionsPart8
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class CarnetCRepository(private val db: CarnetCDatabase) {

    private val lessonDao = db.lessonDao()
    private val flashcardDao = db.flashcardDao()
    private val questionDao = db.questionDao()
    private val examAttemptDao = db.examAttemptDao()

    val lessonsFlow: Flow<List<LessonEntity>> = lessonDao.observeAllLessons()
    val allFlashcardsFlow: Flow<List<FlashcardEntity>> = flashcardDao.observeAllFlashcards()
    val allQuestionsFlow: Flow<List<QuestionEntity>> = questionDao.observeAllQuestions()
    val pendingReviewQuestionsFlow: Flow<List<QuestionEntity>> = questionDao.observePendingReviewQuestions()
    val examAttemptsFlow: Flow<List<ExamAttemptEntity>> = examAttemptDao.observeAllAttempts()

    fun observeLesson(lessonId: Int): Flow<LessonEntity?> = lessonDao.observeLessonById(lessonId)

    fun observeFlashcardsForLesson(lessonId: Int): Flow<List<FlashcardEntity>> =
        flashcardDao.observeFlashcardsByLesson(lessonId)

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        val allSeedQuestions = DgtSeedQuestionsPart1.questions() +
            DgtSeedQuestionsPart2.questions() +
            DgtSeedQuestionsPart3.questions() +
            DgtSeedQuestionsPart4.questions() +
            DgtSeedQuestionsPart5.questions() +
            DgtSeedQuestionsPart6.questions() +
            DgtSeedQuestionsPart7.questions() +
            DgtSeedQuestionsPart8.questions()

        if (lessonDao.countLessons() == 0) {
            db.withTransaction {
                if (lessonDao.countLessons() == 0) {
                    lessonDao.insertAll(DgtSeedLessonsAndCards.lessons())
                    flashcardDao.insertAll(DgtSeedLessonsAndCards.flashcards())
                    questionDao.insertAll(allSeedQuestions)
                }
            }
        } else {
            val needsSync = questionDao.countQuestions() < allSeedQuestions.size ||
                questionDao.getQuestionById("q_1_7")?.optionB?.contains("12 toneladas") != true ||
                questionDao.getQuestionById("q_n_11_2")?.optionA?.contains("20 km/h") != true ||
                lessonDao.getLessonById(22)?.summaryPoints?.contains("RD 518/2026") != true ||
                flashcardDao.getFlashcardById("fc_3_3")?.backAnswer?.contains("12 toneladas") != true

            if (needsSync) {
                // Sincroniza nuevas preguntas y normativa 2026 preservando progreso, notas y estadísticas del alumno
                db.withTransaction {
                    DgtSeedLessonsAndCards.lessons().forEach { lesson ->
                        lessonDao.updateLessonDetails(lesson.id, lesson.subtitle, lesson.summaryPoints)
                    }
                    val seedCards = DgtSeedLessonsAndCards.flashcards()
                    flashcardDao.insertIgnoreAll(seedCards)
                    seedCards.forEach { card ->
                        flashcardDao.updateFlashcardContent(
                            id = card.id,
                            lessonId = card.lessonId,
                            title = card.title,
                            frontQuestion = card.frontQuestion,
                            backAnswer = card.backAnswer,
                            mnemonicTip = card.mnemonicTip,
                            isTrapFocus = card.isTrapFocus
                        )
                    }
                    questionDao.insertIgnoreAll(allSeedQuestions)
                    allSeedQuestions.forEach { q ->
                        questionDao.updateQuestionContent(
                            id = q.id,
                            lessonId = q.lessonId,
                            statement = q.statement,
                            optionA = q.optionA,
                            optionB = q.optionB,
                            optionC = q.optionC,
                            correctOption = q.correctOption,
                            explanation = q.explanation,
                            isTrickQuestion = q.isTrickQuestion,
                            trickWarning = q.trickWarning
                        )
                    }
                }
            }
        }
    }

    suspend fun updateFlashcardMastery(flashcardId: String, level: Int) = withContext(Dispatchers.IO) {
        flashcardDao.updateMastery(flashcardId, level.coerceIn(0, 2))
    }

    suspend fun markLessonStudied(lessonId: Int) = withContext(Dispatchers.IO) {
        lessonDao.markLessonStudied(lessonId, System.currentTimeMillis())
    }

    suspend fun getLesson(lessonId: Int): LessonEntity? = withContext(Dispatchers.IO) {
        lessonDao.getLessonById(lessonId)
    }

    suspend fun isLessonUnlocked(lessonId: Int): Boolean = withContext(Dispatchers.IO) {
        if (lessonId <= 1) return@withContext true
        val prev = lessonDao.getLessonById(lessonId - 1) ?: return@withContext false
        (prev.bestScorePercent ?: 0) >= 90
    }

    /**
     * Mezcla el orden de las 3 respuestas (A, B, C) y recalcula correctOption
     * para evitar que el alumno memorice la letra en lugar de la norma DGT.
     */
    fun shuffleQuestionOptions(question: QuestionEntity): QuestionEntity {
        val indexedOptions = listOf(
            0 to question.optionA,
            1 to question.optionB,
            2 to question.optionC
        ).shuffled()

        val newCorrectIndex = indexedOptions.indexOfFirst { it.first == question.correctOption }
            .coerceIn(0, 2)

        return question.copy(
            optionA = indexedOptions[0].second,
            optionB = indexedOptions[1].second,
            optionC = indexedOptions[2].second,
            correctOption = newCorrectIndex
        )
    }

    suspend fun buildQuizQuestions(mode: ExamMode, lessonId: Int? = null): List<QuestionEntity> =
        withContext(Dispatchers.IO) {
            val selectedQuestions: List<QuestionEntity> = when (mode) {
                ExamMode.LESSON -> {
                    val id = lessonId ?: 1
                    // Examen focalizado de lección: 20 preguntas (formato oficial DGT) priorizando fallos pendientes y menos vistas
                    questionDao.getQuestionsByLesson(id)
                        .sortedWith(
                            compareByDescending<QuestionEntity> { it.pendingReview }
                                .thenBy { it.timesAnswered }
                                .thenBy { Math.random() }
                        )
                        .take(20)
                        .shuffled()
                }
                ExamMode.OFFICIAL_SIM -> {
                    val all = questionDao.getAllQuestions()
                    val byLesson = all.groupBy { it.lessonId }
                    val selected = mutableListOf<QuestionEntity>()
                    for (lesson in (1..22).shuffled().take(20)) {
                        val pool = (byLesson[lesson] ?: emptyList())
                            .sortedWith(compareBy<QuestionEntity> { it.timesAnswered }.thenBy { Math.random() })
                        pool.firstOrNull()?.let { selected.add(it) }
                    }
                    if (selected.size < 20) {
                        val remaining = all.filter { q -> selected.none { it.id == q.id } }
                            .sortedWith(
                                compareByDescending<QuestionEntity> { it.pendingReview }
                                    .thenByDescending { it.isTrickQuestion }
                                    .thenBy { Math.random() }
                            )
                        selected.addAll(remaining.take(20 - selected.size))
                    }
                    selected.shuffled()
                }
                ExamMode.TRICK_MODE -> {
                    questionDao.getTrickQuestions().shuffled().take(15)
                }
                ExamMode.MISTAKE_REVIEW -> {
                    val pending = questionDao.getPendingReviewQuestions()
                    if (pending.isNotEmpty()) pending.shuffled() else emptyList()
                }
                ExamMode.EXPRESS_10 -> {
                    questionDao.getAllQuestions()
                        .sortedWith(
                            compareByDescending<QuestionEntity> { it.pendingReview }
                                .thenBy { it.timesAnswered }
                                .thenBy { Math.random() }
                        )
                        .take(10)
                        .shuffled()
                }
            }

            selectedQuestions.map { shuffleQuestionOptions(it) }
        }

    suspend fun recordQuestionAnswer(questionId: String, isCorrect: Boolean) =
        withContext(Dispatchers.IO) {
            questionDao.recordAnswer(questionId, isCorrect)
        }

    suspend fun saveExamAttempt(
        mode: ExamMode,
        lessonId: Int?,
        title: String,
        totalQuestions: Int,
        correctCount: Int,
        durationSeconds: Int
    ) = withContext(Dispatchers.IO) {
        val wrongCount = (totalQuestions - correctCount).coerceAtLeast(0)
        // Criterio oficial DGT Permiso C: máximo 2 fallos en 20 preguntas (>= 90%, máx 1 fallo en 15)
        val passed = if (totalQuestions >= 20) {
            wrongCount <= 2
        } else {
            val pct = if (totalQuestions == 0) 0 else (correctCount * 100) / totalQuestions
            pct >= 90
        }

        examAttemptDao.insert(
            ExamAttemptEntity(
                mode = mode.name,
                lessonId = lessonId,
                title = title,
                totalQuestions = totalQuestions,
                correctCount = correctCount,
                wrongCount = wrongCount,
                passed = passed,
                durationSeconds = durationSeconds,
                timestamp = System.currentTimeMillis()
            )
        )

        if (mode == ExamMode.LESSON && lessonId != null && totalQuestions > 0) {
            val pct = (correctCount * 100) / totalQuestions
            lessonDao.recordLessonTestResult(lessonId, pct, System.currentTimeMillis())
        }
    }

    suspend fun resetAllProgress() = withContext(Dispatchers.IO) {
        db.withTransaction {
            lessonDao.resetProgress()
            flashcardDao.resetAllMastery()
            questionDao.resetAllStats()
            examAttemptDao.clearAll()
        }
    }
}
