package com.example.data.seed

object DgtAudioGuides {

    private val allByLessonId: Map<Int, LessonAudioGuide> by lazy {
        (DgtAudioGuidesPart1.guides() +
            DgtAudioGuidesPart2.guides() +
            DgtAudioGuidesPart3.guides()).associateBy { it.lessonId }
    }

    fun allGuides(): List<LessonAudioGuide> =
        allByLessonId.values.sortedBy { it.lessonId }

    fun forLesson(lessonId: Int): LessonAudioGuide? = allByLessonId[lessonId]
}
