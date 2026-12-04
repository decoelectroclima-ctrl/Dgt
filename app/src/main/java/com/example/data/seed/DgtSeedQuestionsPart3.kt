package com.example.data.seed

import com.example.data.model.QuestionEntity

object DgtSeedQuestionsPart3 {

    fun questions(): List<QuestionEntity> = listOf(
        // LECCIÓN 1 EXTRA: Definiciones, Masas y Dimensiones (10 preguntas nuevas)
        QuestionEntity(
            id = "q_1_11",
            lessonId = 2,
            statement = "¿Qué se entiende por 'Camión' según el Reglamento General de Vehículos?",
            optionA = "Automóvil con cuatro ruedas o más, concebido y construido para el transporte de mercancías, cuya cabina no está integrada en el resto de la carrocería y con un máximo de 9 plazas incluido el conductor.",
            optionB = "Cualquier vehículo de mercancías cuya cabina está integrada en la carrocería sin límite de plazas.",
            optionC = "Todo vehículo destinado a arrastrar exclusivamente semirremolques.",
            correctOption = 0,
            explanation = "El camión se distingue del furgón precisamente porque su cabina NO está integrada en el resto de la carrocería y tiene como máximo 9 plazas incluido el conductor.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa de definición! Cabina NO integrada = Camión; cabina integrada en la carrocería = Furgón."
        ),
        QuestionEntity(
            id = "q_1_12",
            lessonId = 3,
            statement = "¿Cuál es la masa máxima autorizada sobre un eje tándem triaxial de un vehículo de motor si la distancia entre ejes es de 1,30 m o superior e inferior a 1,40 m (sin suspensión neumática)?",
            optionA = "21 toneladas.",
            optionB = "24 toneladas.",
            optionC = "27 toneladas.",
            correctOption = 1,
            explanation = "Para un eje tándem triaxial de vehículo de motor con separación entre 1,30 m y < 1,40 m, la masa máxima autorizada es de 24 toneladas (21 t si es < 1,30 m).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_13",
            lessonId = 3,
            statement = "¿Cuál es la masa máxima autorizada para un camión rígido de 3 ejes cuando NO dispone de neumáticos dobles ni suspensión neumática en el eje motor?",
            optionA = "24 toneladas.",
            optionB = "25 toneladas.",
            optionC = "26 toneladas.",
            correctOption = 1,
            explanation = "La MMA general de un camión rígido de 3 ejes es de 25 toneladas. Solo sube a 26 toneladas cuando equipa neumáticos dobles y suspensión neumática en el eje motor.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_14",
            lessonId = 2,
            statement = "¿Qué es la Masa Máxima Técnicamente Admisible (MMTA)?",
            optionA = "La masa máxima del vehículo basada en su construcción y especificada por el fabricante.",
            optionB = "La suma de la tara más un conductor estándar de 75 kg.",
            optionC = "El peso máximo autorizado únicamente para circular por autopistas de peaje.",
            correctOption = 0,
            explanation = "La MMTA la fija el fabricante según la resistencia técnica del vehículo. La MMA es el límite legal administrativo para circular por vías públicas y nunca puede superar la MMTA.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_15",
            lessonId = 2,
            statement = "¿Puede la MMA de un camión ser superior a su Masa Máxima Técnicamente Admisible (MMTA)?",
            optionA = "Sí, si se abona una tasa especial en Tráfico.",
            optionB = "No, la MMA legal nunca puede superar la MMTA fijada por el fabricante.",
            optionC = "Sí, hasta un 10% en trayectos nacionales.",
            correctOption = 1,
            explanation = "Por seguridad estructural, la Masa Máxima Autorizada (MMA) administrativa siempre es igual o inferior a la Masa Máxima Técnicamente Admisible (MMTA).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_16",
            lessonId = 4,
            statement = "¿Cuál es la longitud máxima autorizada para un tren de carretera (camión rígido + remolque) con carácter general?",
            optionA = "16,50 metros.",
            optionB = "18,00 metros.",
            optionC = "18,75 metros.",
            correctOption = 2,
            explanation = "Un tren de carretera (camión + remolque) puede medir hasta 18,75 m; un vehículo articulado (tráiler) hasta 16,50 m; y un camión rígido aislado hasta 12,00 m.",
            isTrickQuestion = true,
            trickWarning = "¡No confundas 16,50 m (articulado) con 18,75 m (tren de carretera)!"
        ),
        QuestionEntity(
            id = "q_1_17",
            lessonId = 4,
            statement = "¿Qué se entiende por 'Vehículo acondicionado' en materia de anchura máxima autorizada?",
            optionA = "Cualquier camión equipado con aire acondicionado en la cabina.",
            optionB = "Aquel cuyas superestructuras fijas o móviles están equipadas especialmente para el transporte de mercancías a temperatura dirigida con paredes laterales de espesor >= 45 mm.",
            optionC = "Un camión con lona lateral corredera (tauliner).",
            correctOption = 1,
            explanation = "Solo los vehículos isotermos, refrigerantes o frigoríficos con espesor de pared de al menos 45 mm tienen la consideración de vehículos acondicionados (anchura máxima 2,60 m).",
            isTrickQuestion = true,
            trickWarning = "¡Trampa lingüística! 'Acondicionado' no se refiere al aire acondicionado de cabina, sino a caja isotermo/frigorífica >= 45 mm."
        ),
        QuestionEntity(
            id = "q_1_18",
            lessonId = 2,
            statement = "¿Qué es un 'Tractocamión'?",
            optionA = "Un vehículo agrícola utilizado para obras públicas.",
            optionB = "Un automóvil concebido y construido para realizar, principalmente, el arrastre de un semirremolque.",
            optionC = "Un camión rígido con tracción en todos sus ejes.",
            correctOption = 1,
            explanation = "El tractocamión (cabeza tractora) está diseñado específicamente para arrastrar un semirremolque apoyado sobre su quinta rueda.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_19",
            lessonId = 3,
            statement = "¿Cómo se calcula la carga útil máxima disponible en un camión?",
            optionA = "Restando la Tara (o MOM según ficha) de la MMA autorizada.",
            optionB = "Sumando la Tara y la Masa en Carga.",
            optionC = "Dividiendo la MMA entre el número de ejes.",
            correctOption = 0,
            explanation = "La carga útil máxima es la diferencia entre la Masa Máxima Autorizada (MMA) y la Tara (peso en vacío del camión).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_20",
            lessonId = 3,
            statement = "Un camión rígido de 4 ejes (dos direccionales) sin suspensión neumática ni neumáticos dobles en el eje motor, ¿qué MMA máxima tiene en España?",
            optionA = "31 toneladas.",
            optionB = "32 toneladas.",
            optionC = "35 toneladas.",
            correctOption = 0,
            explanation = "La MMA general del camión rígido de 4 ejes con dos ejes direccionales es de 31 toneladas (sube a 32 t con neumáticos dobles y suspensión neumática).",
            isTrickQuestion = false
        ),

        // LECCIÓN 2 EXTRA: Permisos, Documentación e ITV (10 preguntas nuevas)
        QuestionEntity(
            id = "q_2_11",
            lessonId = 1,
            statement = "La obtención del permiso de conducción de la clase C, ¿implica automáticamente la concesión del permiso de la clase A1 o A?",
            optionA = "No, la obtención del permiso C solo implica la concesión del permiso C1 (y no de motocicletas A1/A).",
            optionB = "Sí, autoriza también motocicletas hasta 125 cc.",
            optionC = "Sí, implica también la concesión del permiso D1.",
            correctOption = 0,
            explanation = "Obtener el permiso C concede el C1, pero NO concede permisos de moto (A1/A) ni de autobuses (D1/D) ni el C+E.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_12",
            lessonId = 1,
            statement = "¿Qué ocurre si un conductor conduce un camión de 14 toneladas únicamente con el permiso C1 en vigor?",
            optionA = "Puede hacerlo si el camión circula descargado con un peso real de 6.000 kg.",
            optionB = "No puede conducirlo, ya que el permiso C1 se rige por la MMA del camión (tope 7.500 kg), no por su peso real.",
            optionC = "Sí puede hacerlo en trayectos urbanos menores de 50 km.",
            correctOption = 1,
            explanation = "La categoría de permiso necesaria (C1 vs C) depende siempre de la MMA del vehículo inscrita en su tarjeta ITV, aunque circule completamente vacío.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa clásica! Nunca depende de si va vacío o cargado: un camión de 14 t de MMA exige siempre el permiso C."
        ),
        QuestionEntity(
            id = "q_2_13",
            lessonId = 1,
            statement = "¿Cuál es el saldo inicial de puntos al obtener el permiso C si el conductor ya tenía el permiso B con 4 años de antigüedad y 12 puntos?",
            optionA = "Comienza con 8 puntos nuevos por ser permiso profesional.",
            optionB = "Mantiene su saldo único de 12 puntos (el saldo de puntos es único por titular, no por permiso).",
            optionC = "Se suman 8 puntos adicionales hasta llegar a 20.",
            correctOption = 1,
            explanation = "En España el crédito de puntos es único por conductor, independientemente de cuántos permisos posea. Obtener el permiso C no añade puntos extra ni reinicia a 8.",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! El saldo de puntos es personal y único: obtener un nuevo permiso como el C no cambia tu saldo actual."
        ),
        QuestionEntity(
            id = "q_2_14",
            lessonId = 15,
            statement = "¿Qué documentos del vehículo deben llevarse a bordo y exhibirse ante los agentes de tráfico cuando lo soliciten?",
            optionA = "Permiso de circulación y tarjeta de inspección técnica (ITV) con el último informe favorable y distintivo V-19 pegado.",
            optionB = "Únicamente el recibo bancario del seguro obligatorio.",
            optionC = "Solo el permiso de conducir y la ficha del tacógrafo.",
            correctOption = 0,
            explanation = "Es obligatorio llevar el permiso de circulación, la tarjeta ITV con el informe técnico en vigor (y la pegatina V-19 en el parabrisas), además del permiso de conducir y el seguro en vigor.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_15",
            lessonId = 15,
            statement = "¿Dónde debe colocarse el distintivo de inspección técnica periódica (señal V-19) en un camión con parabrisas?",
            optionA = "En el ángulo superior derecho del parabrisas por su cara interior.",
            optionB = "En el ángulo inferior izquierdo del parabrisas.",
            optionC = "En la ventanilla lateral del acompañante.",
            correctOption = 0,
            explanation = "En vehículos provistos de parabrisas, la pegatina V-19 de la ITV debe colocarse en el ángulo superior derecho del parabrisas por su cara interior para que sea visible desde el exterior.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_16",
            lessonId = 16,
            statement = "Un joven de 19 años obtiene el certificado CAP en modalidad acelerada (140 horas). ¿Puede obtener ya el permiso de la clase C?",
            optionA = "Sí, cualquier modalidad de CAP rebaja la edad a 18 años.",
            optionB = "No, con el CAP acelerado la edad mínima para el permiso C sigue siendo 21 años (solo el CAP ordinario de 280 h permite sacarlo a los 18 años).",
            optionC = "Sí, si va acompañado por un conductor tutor.",
            correctOption = 1,
            explanation = "Para obtener el permiso C con 18 años es requisito imprescindible haber superado la cualificación inicial ordinaria (280 horas). Con la modalidad acelerada (140 h) se requieren 21 años para el C (18 para el C1).",
            isTrickQuestion = true,
            trickWarning = "¡Detalle muy preguntado! CAP ordinario (280 h) -> C a los 18 años. CAP acelerado (140 h) -> C a los 21 años."
        ),
        QuestionEntity(
            id = "q_2_17",
            lessonId = 15,
            statement = "¿Qué significa un resultado 'Desfavorable' en la inspección técnica periódica (ITV) de un camión?",
            optionA = "Que puede circular libremente durante 6 meses más.",
            optionB = "Que el camión queda inhabilitado para circular por las vías públicas, excepto para su traslado al taller y vuelta a la ITV para nueva inspección en el plazo máximo de 2 meses.",
            optionC = "Que debe ser trasladado obligatoriamente en grúa por tratarse de defecto muy grave.",
            correctOption = 1,
            explanation = "ITV Desfavorable (defectos graves): solo permite desplazarse al taller y volver a la ITV en un plazo máximo de 2 meses. En ITV Negativa (defectos muy graves), el traslado al taller debe hacerse por medios ajenos (grúa).",
            isTrickQuestion = true,
            trickWarning = "¡No confundas ITV Desfavorable (va por sus propios medios al taller) con ITV Negativa (requiere grúa)!"
        ),
        QuestionEntity(
            id = "q_2_18",
            lessonId = 15,
            statement = "¿Es obligatorio llevar el recibo de pago del seguro obligatorio dentro de la cabina del camión en España?",
            optionA = "No es sancionable no llevar el recibo en papel si el vehículo consta asegurado en el FIVA, aunque se recomienda llevarlo.",
            optionB = "Sí, no llevar el recibo en papel supone inmovilización inmediata aunque tenga seguro en vigor.",
            optionC = "El seguro obligatorio no es exigible a camiones de más de 12 toneladas.",
            correctOption = 0,
            explanation = "Los agentes comprueban telemáticamente el seguro a través del FIVA (Fichero Informativo de Vehículos Asegurados); carecer del recibo en papel no conlleva multa si el seguro está activo, aunque llevarlo facilita cualquier gestión.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_19",
            lessonId = 16,
            statement = "¿Qué permiso es necesario para conducir un camión de 16 toneladas de MMA que arrastra un remolque de 2.500 kg de MMA?",
            optionA = "El permiso de la clase C.",
            optionB = "El permiso de la clase C+E.",
            optionC = "El permiso de la clase C1+E.",
            correctOption = 1,
            explanation = "Si el camión supera los 7.500 kg (permiso C) y el remolque enganchado supera los 750 kg de MMA (2.500 kg), es obligatorio el permiso C+E.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_20",
            lessonId = 16,
            statement = "¿Qué ocurre si un conductor profesional realiza transporte público de mercancías en un camión de 12 toneladas sin haber renovado la tarjeta CAP?",
            optionA = "No pasa nada si lleva el permiso C vigente.",
            optionB = "Comete una infracción grave en materia de transportes, con sanción económica tanto para la empresa como para el conductor.",
            optionC = "Solo es exigible el CAP fuera de la comunidad autónoma.",
            correctOption = 1,
            explanation = "Conducir realizando transporte de mercancías en vehículos que exigen permiso C1/C sin la tarjeta CAP en vigor constituye una infracción grave sancionada conforme a la LOTT.",
            isTrickQuestion = false
        ),

        // LECCIÓN 3 EXTRA: Velocidades y Distancias (10 preguntas nuevas)
        QuestionEntity(
            id = "q_3_11",
            lessonId = 9,
            statement = "¿Cuál es la velocidad máxima genérica para un camión de MMA 18 toneladas en una travesía (tramo de carretera que discurre por poblado)?",
            optionA = "80 km/h.",
            optionB = "50 km/h.",
            optionC = "30 km/h.",
            correctOption = 1,
            explanation = "El límite genérico de velocidad en travesías es de 50 km/h para todo tipo de vehículos (salvo señalización inferior específica).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_12",
            lessonId = 9,
            statement = "Un camión rígido de 12 toneladas arrastra un remolque ligero de 750 kg por una autopista fuera de poblado. ¿Cuál es su velocidad máxima genérica?",
            optionA = "90 km/h.",
            optionB = "80 km/h.",
            optionC = "70 km/h.",
            correctOption = 1,
            explanation = "Los conjuntos de vehículos (como camión + remolque, aunque el remolque sea de <= 750 kg) tienen una velocidad máxima genérica de 80 km/h en autopistas y autovías.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa clásica! Un camión solo va a 90 km/h en autopista, pero si lleva ENGANCHADO un remolque (incluso <= 750 kg), pasa a ser conjunto y baja a 80 km/h."
        ),
        QuestionEntity(
            id = "q_3_13",
            lessonId = 9,
            statement = "Un camión de 14 toneladas circula por una vía urbana en la que la calzada y la acera están al mismo nivel (plataforma única). ¿Cuál es su velocidad máxima?",
            optionA = "30 km/h.",
            optionB = "20 km/h.",
            optionC = "15 km/h.",
            correctOption = 1,
            explanation = "En vías urbanas que dispongan de plataforma única de calzada y acera, el límite genérico de velocidad es de 20 km/h.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_14",
            lessonId = 10,
            statement = "Un camión que mide 11 metros de longitud y tiene una MMA de 3.400 kg (furgón largo <= 3.500 kg), ¿debe guardar los 50 metros mínimos fuera de poblado cuando no adelanta?",
            optionA = "No, porque su MMA no supera los 3.500 kg.",
            optionB = "Sí, porque la obligación de guardar 50 m aplica a vehículos de MMA > 3.500 kg O de longitud superior a 10 metros.",
            optionC = "Solo si transporta mercancías peligrosas.",
            correctOption = 1,
            explanation = "El Reglamento General de Circulación exige los 50 metros a vehículos con MMA superior a 3.500 kg Y también a cualquier vehículo o conjunto de longitud superior a 10 metros.",
            isTrickQuestion = true,
            trickWarning = "¡Fíjate en la 'O' de la norma! Basta superar 3.500 kg O superar 10 metros de longitud."
        ),
        QuestionEntity(
            id = "q_3_15",
            lessonId = 6,
            statement = "¿A qué velocidad máxima debe estar calibrado obligatoriamente el limitador de velocidad en los camiones de MMA superior a 3.500 kg?",
            optionA = "A 90 km/h.",
            optionB = "A 100 km/h.",
            optionC = "A 80 km/h.",
            correctOption = 0,
            explanation = "Los vehículos de transporte de mercancías de MMA > 3.500 kg deben equipar un limitador de velocidad regulado de forma que su velocidad no pueda superar los 90 km/h.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_16",
            lessonId = 10,
            statement = "Circulando por una carretera convencional con un camión cargado en un día de lluvia intensa o niebla espesa, ¿qué debe hacer respecto a la velocidad?",
            optionA = "Mantener siempre los 80 km/h para no entorpecer.",
            optionB = "Adecuar y reducir la velocidad por debajo del máximo permitido, pudiendo llegar a detenerse dentro de su campo de visión.",
            optionC = "Circular a 60 km/h como mínimo obligatorio.",
            correctOption = 1,
            explanation = "La velocidad adecuada siempre prima sobre la máxima: ante lluvia, niebla o pavimento deslizante hay que moderar la velocidad y ampliar la distancia de seguridad.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_17",
            lessonId = 10,
            statement = "En una carretera convencional de un carril por sentido con prohibición de adelantar (línea continua), ¿es obligatorio para un camión de 16 t guardar los 50 metros exactos?",
            optionA = "Sí, en todas las carreteras convencionales.",
            optionB = "No es exigible el mínimo fijo de 50 metros donde esté prohibido adelantar; debe guardar la distancia de seguridad suficiente para no colisionar.",
            optionC = "Debe guardar 100 metros en línea continua.",
            correctOption = 1,
            explanation = "Los 50 metros mínimos buscan dejar hueco para que otros vehículos puedan adelantarte y volver al carril. Donde está prohibido adelantar, no rige ese mínimo de 50 m (solo la distancia de seguridad para detenerse sin colisionar).",
            isTrickQuestion = true,
            trickWarning = "¡Otra excepción clave! Si está prohibido adelantar, NO se exige el hueco fijo de 50 metros."
        ),
        QuestionEntity(
            id = "q_3_18",
            lessonId = 16,
            statement = "¿Cuál es la velocidad máxima genérica en autopista para un camión que transporta mercancías peligrosas?",
            optionA = "90 km/h.",
            optionB = "80 km/h.",
            optionC = "70 km/h.",
            correctOption = 1,
            explanation = "Los camiones de mercancías peligrosas reducen en 10 km/h la velocidad máxima genérica fuera de poblado: en autopista/autovía pasan de 90 a 80 km/h.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_19",
            lessonId = 9,
            statement = "¿Cuál es la velocidad máxima para un camión de 12 toneladas en una carretera convencional que cuenta con separación física entre ambos sentidos de circulación?",
            optionA = "100 km/h.",
            optionB = "90 km/h.",
            optionC = "80 km/h.",
            correctOption = 2,
            explanation = "Aunque exista separación física en una carretera convencional (donde el titular puede elevar el límite a 100 km/h para turismos), para camiones el límite genérico sigue siendo 80 km/h.",
            isTrickQuestion = true,
            trickWarning = "¡No te confundas con los turismos! La separación física no cambia el límite de 80 km/h del camión en convencional."
        ),
        QuestionEntity(
            id = "q_3_20",
            lessonId = 10,
            statement = "¿Qué ocurre con la distancia de frenado de un camión cuando duplica su velocidad (por ejemplo, pasa de 40 a 80 km/h)?",
            optionA = "Se duplica exactamente.",
            optionB = "Aumenta aproximadamente cuatro veces (proporcional al cuadrado de la velocidad).",
            optionC = "Aumenta un 50%.",
            correctOption = 1,
            explanation = "La energía cinética y la distancia de frenado aumentan con el cuadrado de la velocidad: al duplicar la velocidad, la distancia de frenado se multiplica aproximadamente por 4.",
            isTrickQuestion = false
        ),

        // LECCIÓN 4 EXTRA: Tacógrafo, Conducción y Descansos (10 preguntas nuevas)
        QuestionEntity(
            id = "q_4_11",
            lessonId = 18,
            statement = "Un conductor conduce 2 horas, realiza una pausa de 15 minutos, conduce otras 2 horas y 30 minutos y hace una pausa de 30 minutos. ¿Cumple la normativa de pausas?",
            optionA = "Sí, porque suma 4 horas y 30 minutos de conducción con una pausa fraccionada en 15 min + 30 min en ese orden.",
            optionB = "No, porque las dos pausas deben hacerse juntas al final.",
            optionC = "No, porque cada bloque parcial debía ser de 22,5 minutos.",
            correctOption = 0,
            explanation = "Es totalmente válido: antes de superar 4h30 de conducción acumulada (2h + 2h30 = 4h30), completó una pausa de 15 min intercalada seguida de otra de 30 min al término del bloque.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_4_12",
            lessonId = 18,
            statement = "Si un conductor realiza una pausa de 30 minutos tras 2 horas de conducción y luego conduce 2 horas y 30 minutos más, ¿cuánto tiempo de pausa deberá tomar después?",
            optionA = "Solo 15 minutos porque ya hizo 30 antes.",
            optionB = "Al menos 30 minutos completos (o 45 min), porque el segundo tramo de la pausa fraccionada SIEMPRE debe ser de al menos 30 minutos.",
            optionC = "Ninguno hasta completar 9 horas.",
            correctOption = 1,
            explanation = "El fraccionamiento permitido es 15 min (o más) primero + 30 min (o más) después. Si hiciste 30 min primero, para completar el fraccionamiento el segundo tramo sigue teniendo que ser de mínimo 30 min.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa matemática de la DGT! Aunque hayas hecho 30 min al principio, el segundo bloque nunca puede ser de 15 min."
        ),
        QuestionEntity(
            id = "q_4_13",
            lessonId = 18,
            statement = "En conducción en equipo (dos conductores a bordo del camión), ¿cómo cuenta para el segundo conductor el tiempo que permanece sentado en el asiento de acompañante mientras el otro conduce?",
            optionA = "Como tiempo de pausa válida de 45 minutos (o disponibilidad).",
            optionB = "Como tiempo de conducción también para él.",
            optionC = "Como descanso semanal reducido.",
            correctOption = 0,
            explanation = "En conducción en equipo, el segundo conductor en disponibilidad sentado junto al que conduce puede computar los primeros 45 minutos de disponibilidad como su pausa obligatoria (siempre que no realice ningún trabajo activo).",
            isTrickQuestion = true,
            trickWarning = "¡Dato específico de conducción en equipo! 45 min sentado en disponibilidad junto al compañero cuentan como pausa."
        ),
        QuestionEntity(
            id = "q_4_14",
            lessonId = 18,
            statement = "¿En qué plazo máximo desde el final del descanso diario o semanal anterior debe haberse tomado un nuevo descanso diario (normal o reducido)?",
            optionA = "Dentro de cada periodo de 24 horas.",
            optionB = "Dentro de cada periodo de 36 horas.",
            optionC = "Cuando el tacógrafo pite por exceso de velocidad.",
            correctOption = 0,
            explanation = "En cada periodo de 24 horas posteriores al descanso diario o semanal anterior, el conductor debe haber tomado un nuevo descanso diario (de al menos 11 h normal o 9 h reducido). En conducción en equipo el ciclo es de 30 horas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_4_15",
            lessonId = 17,
            statement = "¿Qué ocurre si se deteriora, funciona mal o se extravía la tarjeta del conductor del tacógrafo digital?",
            optionA = "Debe solicitar su sustitución en un plazo máximo de 7 días naturales y puede seguir conduciendo un máximo de 15 días naturales imprimiendo tickets diarios al inicio y fin de la jornada.",
            optionB = "El camión queda inmovilizado hasta recibir la tarjeta nueva aunque tarde un mes.",
            optionC = "Puede usar temporalmente la tarjeta de un compañero de empresa.",
            correctOption = 0,
            explanation = "Nunca se puede usar la tarjeta de otro conductor. Ante pérdida/robo/avería: pedir sustitución en 7 días naturales y conducir máx. 15 días naturales haciendo impresiones al principio y al final del viaje con nombre, DNI/permiso y firma.",
            isTrickQuestion = true,
            trickWarning = "¡Recuerda las dos cifras! 7 días para solicitarla y máximo 15 días conduciendo con tickets impresos y firmados."
        ),
        QuestionEntity(
            id = "q_4_16",
            lessonId = 17,
            statement = "¿Qué vehículos de transporte de mercancías están exentos con carácter general del uso obligatorio del tacógrafo?",
            optionA = "Los vehículos o conjuntos cuya MMA no exceda de 3.500 kg (y supuestos especiales como fuerzas armadas, emergencias o < 7,5 t no comerciales/radio 100 km según caso).",
            optionB = "Todos los camiones que no salgan de España.",
            optionC = "Los camiones de más de 12 toneladas en carreteras convencionales.",
            correctOption = 0,
            explanation = "El Reglamento CE 561/2006 aplica con carácter general al transporte de mercancías en vehículos de MMA superior a 3.500 kg.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_4_17",
            lessonId = 18,
            statement = "¿Cuándo debe comenzar un periodo de descanso semanal tras el anterior periodo de descanso semanal?",
            optionA = "A más tardar al concluir seis periodos consecutivos de 24 horas desde el final del descanso semanal anterior.",
            optionB = "Cada 10 días naturales.",
            optionC = "Solo cuando se hayan completado 90 horas de conducción.",
            correctOption = 0,
            explanation = "Un periodo de descanso semanal deberá comenzarse antes de que hayan concluido seis periodos consecutivos de 24 horas (6 jornadas) desde el final del periodo de descanso semanal anterior.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_4_18",
            lessonId = 18,
            statement = "¿Qué se entiende por 'Semana' a efectos del Reglamento de tiempos de conducción y descanso?",
            optionA = "Cualquier periodo de 7 días desde que el conductor empieza a trabajar.",
            optionB = "El periodo comprendido entre las 00:00 horas del lunes y las 24:00 horas del domingo.",
            optionC = "De sábado a viernes.",
            correctOption = 1,
            explanation = "En el Reglamento CE 561/2006, la 'semana' es fija: va desde las 00:00 h del lunes hasta las 24:00 h del domingo.",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! No son 7 días cualesquiera: la semana del tacógrafo es fija de lunes 00:00 a domingo 24:00."
        ),
        QuestionEntity(
            id = "q_4_19",
            lessonId = 18,
            statement = "¿Se permite realizar el descanso semanal normal (45 horas o más) a bordo de la cabina del camión?",
            optionA = "Sí, si la cabina tiene litera homologada.",
            optionB = "No, está prohibido tomar el descanso semanal normal (y compensaciones > 45 h) en el vehículo; debe realizarse en alojamiento adecuado con instalaciones sanitarias y para dormir.",
            optionC = "Solo en áreas de servicio de autopista.",
            correctOption = 1,
            explanation = "El descanso semanal normal (45 h) NO puede efectuarse en la cabina del camión; la empresa debe facilitar un alojamiento adecuado fuera del vehículo (solo los descansos diarios y semanales reducidos pueden hacerse en cabina estacionada con litera).",
            isTrickQuestion = true,
            trickWarning = "¡Muy preguntado! Descanso semanal NORMAL (45 h) prohibido en la cabina."
        ),
        QuestionEntity(
            id = "q_4_20",
            lessonId = 18,
            statement = "Un conductor puede superar excepcionalmente los tiempos diarios/semanales de conducción para llegar a un lugar de parada adecuado o a su domicilio/centro de trabajo?",
            optionA = "Nunca bajo ningún concepto.",
            optionB = "Sí, en circunstancias excepcionales y sin comprometer la seguridad vial, hasta un máximo de 1 hora (o 2 horas si hace pausa previa de 30 min) para alcanzar el centro de trabajo o domicilio para el descanso semanal, anotando el motivo en el tacógrafo.",
            optionC = "Sí, hasta 5 horas sin necesidad de justificación.",
            correctOption = 1,
            explanation = "El art. 12 del Reglamento 561/2006 permite excepcionalmente (anotándolo manualmente al llegar) rebasar en 1 hora (o 2 h tras pausa de 30 min) para llegar al centro o residencia a tomar el descanso semanal, sin poner en riesgo la seguridad.",
            isTrickQuestion = false
        )
    )
}
