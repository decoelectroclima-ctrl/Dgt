package com.example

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
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun dgtCurriculum_hasComplete22LessonsAnd440Questions() {
        val lessons = DgtSeedLessonsAndCards.lessons()
        val cards = DgtSeedLessonsAndCards.flashcards()
        val questions = DgtSeedQuestionsPart1.questions() +
            DgtSeedQuestionsPart2.questions() +
            DgtSeedQuestionsPart3.questions() +
            DgtSeedQuestionsPart4.questions() +
            DgtSeedQuestionsPart5.questions() +
            DgtSeedQuestionsPart6.questions() +
            DgtSeedQuestionsPart7.questions() +
            DgtSeedQuestionsPart8.questions()

        assertEquals(22, lessons.size)
        assertEquals(88, cards.size)
        assertEquals(440, questions.size)

        // IDs únicos
        assertEquals(lessons.size, lessons.map { it.id }.toSet().size)
        assertEquals(cards.size, cards.map { it.id }.toSet().size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)

        // Cada lección tiene 4 fichas y 20 preguntas exactas
        lessons.forEach { lesson ->
            assertEquals("Flashcards count for lesson ${lesson.id}", 4, cards.count { it.lessonId == lesson.id })
            val lessonQCount = questions.count { it.lessonId == lesson.id }
            assertEquals("Lesson ${lesson.id} should have exactly 20 questions (found $lessonQCount)", 20, lessonQCount)
            assertTrue(lesson.summaryPoints.isNotBlank())
        }

        // Validación normativa diciembre 2026 (Orden PJC/780/2025, RD 518/2026, V-16)
        val qMotor = questions.first { it.id == "q_1_7" }
        assertTrue(qMotor.optionB.contains("12 toneladas"))
        val fcMotor = cards.first { it.id == "fc_3_3" }
        assertTrue(fcMotor.backAnswer.contains("12 toneladas"))
        val qCyclist = questions.first { it.id == "q_n_11_2" }
        assertTrue(qCyclist.optionA.contains("20 km/h"))

        // Todas las preguntas tienen opción válida, explicación y aviso si son trampa
        questions.forEach { q ->
            assertTrue("correctOption out of range for ${q.id}", q.correctOption in 0..2)
            assertTrue("explanation blank for ${q.id}", q.explanation.isNotBlank())
            assertTrue("statement blank for ${q.id}", q.statement.isNotBlank())
            if (q.isTrickQuestion) {
                assertTrue("trickWarning blank for ${q.id}", q.trickWarning.isNotBlank())
            }
        }
    }

    @Test
    fun shuffleOptions_preservesCorrectAnswerMapping() {
        val sample = DgtSeedQuestionsPart1.questions().first()
        val originalCorrectText = listOf(sample.optionA, sample.optionB, sample.optionC)[sample.correctOption]

        repeat(25) {
            val indexedOptions = listOf(
                0 to sample.optionA,
                1 to sample.optionB,
                2 to sample.optionC
            ).shuffled()
            val newCorrectIndex = indexedOptions.indexOfFirst { it.first == sample.correctOption }
            val shuffled = QuestionEntity(
                id = sample.id,
                lessonId = sample.lessonId,
                statement = sample.statement,
                optionA = indexedOptions[0].second,
                optionB = indexedOptions[1].second,
                optionC = indexedOptions[2].second,
                correctOption = newCorrectIndex,
                explanation = sample.explanation,
                isTrickQuestion = sample.isTrickQuestion,
                trickWarning = sample.trickWarning
            )
            val mappedCorrectText = listOf(shuffled.optionA, shuffled.optionB, shuffled.optionC)[shuffled.correctOption]
            assertEquals(originalCorrectText, mappedCorrectText)
        }
    }

    @Test
    fun videoChapters_coversAll24ChaptersAcross22Lessons() {
        val chapters = com.example.data.seed.DgtVideoChapters.allChapters
        assertEquals(24, chapters.size)
        assertEquals(24, chapters.map { it.chapterNumber }.toSet().size)
        (1..22).forEach { lessonId ->
            val lessonClips = com.example.data.seed.DgtVideoChapters.chaptersForLesson(lessonId)
            assertTrue("Lesson $lessonId should have at least 1 video clip", lessonClips.isNotEmpty())
        }
        chapters.forEach { clip ->
            assertTrue("Invalid range for ${clip.id}", clip.startSeconds < clip.endSeconds)
            assertTrue(clip.title.isNotBlank())
        }
    }

    @Test
    fun audioGuides_coversAll22LessonsWithExtensiveContentAndTechniques() {
        val guides = com.example.data.seed.DgtAudioGuides.allGuides()
        assertEquals(22, guides.size)
        (1..22).forEach { lessonId ->
            val guide = com.example.data.seed.DgtAudioGuides.forLesson(lessonId)
                ?: throw AssertionError("Missing audio guide for lesson $lessonId")
            assertTrue("Lesson $lessonId audio should have >= 5 sections", guide.sections.size >= 5)
            val totalChars = guide.sections.sumOf { it.spokenText.length }
            assertTrue("Lesson $lessonId audio script too short ($totalChars chars)", totalChars >= 2500)
            assertTrue("Lesson $lessonId should have >= 3 memorization techniques", guide.techniques.size >= 3)
            guide.techniques.forEach { t ->
                assertTrue(t.label.isNotBlank())
                assertTrue(t.title.isNotBlank())
                assertTrue(t.trick.isNotBlank())
                assertTrue(t.example.isNotBlank())
            }
        }
    }

    @Test
    fun readinessPercent_scalesProportionallyWith22Lessons() {
        val zeroProgress = com.example.ui.viewmodel.MainDashboardViewModel.calculateReadinessPercent(
            passedLessons = 0,
            totalLessons = 22,
            masteredCards = 0,
            totalCards = 88,
            answeredCleanQuestions = 0,
            totalQuestions = 440,
            avgRecentAccuracy = 0f
        )
        assertEquals(0, zeroProgress)

        val threeLessons = com.example.ui.viewmodel.MainDashboardViewModel.calculateReadinessPercent(
            passedLessons = 3,
            totalLessons = 22,
            masteredCards = 12,
            totalCards = 88,
            answeredCleanQuestions = 58,
            totalQuestions = 440,
            avgRecentAccuracy = 0.96f
        )
        assertTrue("3/22 lessons should be around 11-15%, got $threeLessons%", threeLessons in 11..15)

        val fullCourse = com.example.ui.viewmodel.MainDashboardViewModel.calculateReadinessPercent(
            passedLessons = 22,
            totalLessons = 22,
            masteredCards = 88,
            totalCards = 88,
            answeredCleanQuestions = 435,
            totalQuestions = 440,
            avgRecentAccuracy = 0.95f
        )
        assertEquals(100, fullCourse)
    }
}
