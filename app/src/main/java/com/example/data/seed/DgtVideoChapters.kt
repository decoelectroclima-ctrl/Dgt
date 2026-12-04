package com.example.data.seed

data class VideoClipChapter(
    val id: String,
    val lessonId: Int,
    val chapterNumber: Int,
    val title: String,
    val startSeconds: Int,
    val endSeconds: Int,
    val startFormatted: String,
    val durationMinutes: Int
) {
    val youtubeVideoId: String get() = DgtVideoChapters.VIDEO_ID
    val watchUrl: String get() = "https://www.youtube.com/watch?v=$youtubeVideoId&t=${startSeconds}s"
    val embedUrl: String
        get() = "https://www.youtube.com/embed/$youtubeVideoId?start=$startSeconds&end=$endSeconds&playsinline=1&rel=0&enablejsapi=1"
}

object DgtVideoChapters {
    const val VIDEO_ID = "LNRhiJwIxDs"
    const val COURSE_TITLE = "Curso Intensivo Camión Permiso C · DGT"
    const val CHANNEL_NAME = "Carnet en 1 Minuto"

    val allChapters: List<VideoClipChapter> = listOf(
        // Lección 1: El Permiso C, C1 y Requisitos
        VideoClipChapter("vc_1", lessonId = 1, chapterNumber = 1, title = "El examen y el permiso C", startSeconds = 109, endSeconds = 693, startFormatted = "01:49", durationMinutes = 10),
        // Lección 2: Definiciones y Tipos de Vehículos
        VideoClipChapter("vc_2", lessonId = 2, chapterNumber = 2, title = "Qué es un camión", startSeconds = 693, endSeconds = 1204, startFormatted = "11:33", durationMinutes = 9),
        // Lección 3: Masas Máximas y Carga por Eje
        VideoClipChapter("vc_3", lessonId = 3, chapterNumber = 3, title = "Masas máximas (MMA, tara, ejes)", startSeconds = 1204, endSeconds = 1794, startFormatted = "20:04", durationMinutes = 10),
        // Lección 4: Dimensiones y Transportes Especiales
        VideoClipChapter("vc_4", lessonId = 4, chapterNumber = 4, title = "Dimensiones y transportes especiales", startSeconds = 1794, endSeconds = 2445, startFormatted = "29:54", durationMinutes = 11),
        // Lección 5: Alumbrado, Luces de Gálibo y Señales Luminosas
        VideoClipChapter("vc_5", lessonId = 5, chapterNumber = 5, title = "Luces y señales del camión", startSeconds = 2445, endSeconds = 3065, startFormatted = "40:45", durationMinutes = 10),
        // Lección 6: Espejos Retrovisores, Protecciones y Limitador
        VideoClipChapter("vc_6", lessonId = 6, chapterNumber = 6, title = "Espejos, protecciones y limitador", startSeconds = 3065, endSeconds = 3564, startFormatted = "51:05", durationMinutes = 8),
        // Lección 7: La Carga, Estiba y Señales V-20
        VideoClipChapter("vc_7", lessonId = 7, chapterNumber = 7, title = "La carga y estiba", startSeconds = 3564, endSeconds = 4294, startFormatted = "59:24", durationMinutes = 12),
        // Lección 8: Uso de Carriles, Arcén y Vías Públicas
        VideoClipChapter("vc_8", lessonId = 8, chapterNumber = 8, title = "Por dónde circula el camión", startSeconds = 4294, endSeconds = 4972, startFormatted = "1:11:34", durationMinutes = 11),
        // Lección 9: Límites de Velocidad Específicos
        VideoClipChapter("vc_9", lessonId = 9, chapterNumber = 9, title = "Velocidades del camión", startSeconds = 4972, endSeconds = 5561, startFormatted = "1:22:52", durationMinutes = 10),
        // Lección 10: Distancias de Seguridad y Túneles
        VideoClipChapter("vc_10", lessonId = 10, chapterNumber = 10, title = "Distancias y túneles", startSeconds = 5561, endSeconds = 6065, startFormatted = "1:32:41", durationMinutes = 8),
        // Lección 11: Maniobras: Adelantamientos y Giros
        VideoClipChapter("vc_11", lessonId = 11, chapterNumber = 11, title = "Adelantar y ser adelantado", startSeconds = 6065, endSeconds = 6713, startFormatted = "1:41:05", durationMinutes = 11),
        // Lección 12: Pasos Estrechos y Prioridad de Paso
        VideoClipChapter("vc_12", lessonId = 12, chapterNumber = 12, title = "Pasos estrechos y prioridad", startSeconds = 6713, endSeconds = 7216, startFormatted = "1:51:53", durationMinutes = 8),
        // Lección 13: Señales Específicas para Camiones
        VideoClipChapter("vc_13", lessonId = 13, chapterNumber = 13, title = "Señales que mandan al camión", startSeconds = 7216, endSeconds = 7758, startFormatted = "2:00:16", durationMinutes = 9),
        // Lección 14: Parada, Estacionamiento y Carga/Descarga
        VideoClipChapter("vc_14", lessonId = 14, chapterNumber = 14, title = "Parada, estacionamiento y detenciones", startSeconds = 7758, endSeconds = 8262, startFormatted = "2:09:18", durationMinutes = 8),
        // Lección 15: Documentación del Vehículo e ITV
        VideoClipChapter("vc_15", lessonId = 15, chapterNumber = 15, title = "Documentación e ITV", startSeconds = 8262, endSeconds = 8922, startFormatted = "2:17:42", durationMinutes = 11),
        // Lección 16: Transporte de Mercancías, CAP y ADR
        VideoClipChapter("vc_16", lessonId = 16, chapterNumber = 16, title = "El transporte de mercancías", startSeconds = 8922, endSeconds = 9695, startFormatted = "2:28:42", durationMinutes = 13),
        // Lección 17: El Tacógrafo Digital y Tarjetas
        VideoClipChapter("vc_17", lessonId = 17, chapterNumber = 17, title = "El tacógrafo digital", startSeconds = 9695, endSeconds = 10408, startFormatted = "2:41:35", durationMinutes = 12),
        // Lección 18: Tiempos de Conducción, Pausas y Descansos
        VideoClipChapter("vc_18", lessonId = 18, chapterNumber = 18, title = "Tiempos de conducción y descanso", startSeconds = 10408, endSeconds = 11154, startFormatted = "2:53:28", durationMinutes = 12),
        // Lección 19: Factor Humano: Alcohol, Fatiga y Visibilidad
        VideoClipChapter("vc_19", lessonId = 19, chapterNumber = 19, title = "Alcohol, drogas y fatiga", startSeconds = 11154, endSeconds = 11824, startFormatted = "3:05:54", durationMinutes = 11),
        VideoClipChapter("vc_20", lessonId = 19, chapterNumber = 20, title = "Conducción preventiva, ángulos muertos y viento", startSeconds = 11824, endSeconds = 12406, startFormatted = "3:17:04", durationMinutes = 10),
        // Lección 20: Frenos Neumáticos, Fading y Ralentizadores
        VideoClipChapter("vc_21", lessonId = 20, chapterNumber = 21, title = "Frenos y ralentizadores", startSeconds = 12406, endSeconds = 12983, startFormatted = "3:26:46", durationMinutes = 10),
        // Lección 21: Motor, AdBlue, Suspensión y Neumáticos
        VideoClipChapter("vc_22", lessonId = 21, chapterNumber = 22, title = "El motor y la mecánica del camión", startSeconds = 12983, endSeconds = 13654, startFormatted = "3:36:23", durationMinutes = 11),
        VideoClipChapter("vc_23", lessonId = 21, chapterNumber = 23, title = "Neumáticos y ruedas", startSeconds = 13654, endSeconds = 14217, startFormatted = "3:47:34", durationMinutes = 9),
        // Lección 22: Conducción Eficiente y Emergencias (PAS / V-16)
        VideoClipChapter("vc_24", lessonId = 22, chapterNumber = 24, title = "Conducción eficiente y accidentes", startSeconds = 14217, endSeconds = 16200, startFormatted = "3:56:57", durationMinutes = 15)
    )

    fun chaptersForLesson(lessonId: Int): List<VideoClipChapter> =
        allChapters.filter { it.lessonId == lessonId }
}
