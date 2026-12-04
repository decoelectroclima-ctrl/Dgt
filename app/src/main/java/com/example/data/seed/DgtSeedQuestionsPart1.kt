package com.example.data.seed

import com.example.data.model.QuestionEntity

object DgtSeedQuestionsPart1 {

    fun questions(): List<QuestionEntity> = listOf(
        // LECCIÓN 1: Definiciones, Masas y Dimensiones (10 preguntas)
        QuestionEntity(
            id = "q_1_1",
            lessonId = 2,
            statement = "¿Qué incluye la Masa en Orden de Marcha (MOM) de un camión que no incluye la Tara?",
            optionA = "La carga máxima autorizada sobre el eje trasero.",
            optionB = "La masa del conductor (75 kg) y los depósitos llenos al menos al 90%.",
            optionC = "Únicamente la masa del remolque ligero enganchado.",
            correctOption = 1,
            explanation = "La Tara es el vehículo en vacío sin combustible ni conductor. La Masa en Orden de Marcha (MOM) añade al conductor estándar (75 kg), el combustible al 90% mínimo y los líquidos necesarios para circular.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa habitual! Muchos confunden Tara con Masa en Orden de Marcha creyendo que ambas excluyen al conductor."
        ),
        QuestionEntity(
            id = "q_1_2",
            lessonId = 4,
            statement = "¿Cuál es la anchura máxima autorizada con carácter general para un camión rígido frigorífico con paredes de 45 mm o más de espesor?",
            optionA = "2,50 metros.",
            optionB = "2,55 metros.",
            optionC = "2,60 metros.",
            correctOption = 2,
            explanation = "La anchura máxima general es 2,55 m, pero para vehículos acondicionados (isotermos, frigoríficos) con superestructura de paredes de espesor >= 45 mm se amplía hasta 2,60 metros.",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! Si la pregunta dice 'frigorífico o vehículo acondicionado', el límite sube de 2,55 m a 2,60 m."
        ),
        QuestionEntity(
            id = "q_1_3",
            lessonId = 4,
            statement = "¿Cuál es la longitud máxima autorizada para un camión rígido destinado al transporte de mercancías?",
            optionA = "12,00 metros.",
            optionB = "13,50 metros.",
            optionC = "16,50 metros.",
            correctOption = 0,
            explanation = "Un vehículo rígido de motor tiene una longitud máxima de 12,00 metros. 16,50 m corresponde a vehículos articulados (tráiler) y 18,75 m a trenes de carretera.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_4",
            lessonId = 4,
            statement = "¿Cuál es la altura máxima permitida con carácter general para los camiones, incluida su carga?",
            optionA = "3,80 metros.",
            optionB = "4,00 metros.",
            optionC = "4,20 metros.",
            correctOption = 1,
            explanation = "La altura máxima general de los vehículos de motor y conjuntos en España es de 4,00 metros incluida la carga (salvo excepciones específicas como portavehículos con 4,50 m).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_5",
            lessonId = 3,
            statement = "¿Cuál es la Masa Máxima Autorizada (MMA) en España para un camión rígido de 2 ejes?",
            optionA = "16 toneladas.",
            optionB = "18 toneladas.",
            optionC = "20 toneladas.",
            correctOption = 1,
            explanation = "Según el Reglamento General de Vehículos (Anexo IX), un vehículo de motor rígido de 2 ejes tiene una MMA máxima de 18 toneladas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_6",
            lessonId = 3,
            statement = "Un camión rígido de 3 ejes dispone de neumáticos dobles y suspensión neumática en el eje motor. ¿Cuál puede ser su MMA máxima?",
            optionA = "24 toneladas.",
            optionB = "25 toneladas.",
            optionC = "26 toneladas.",
            correctOption = 2,
            explanation = "La MMA general de un camión rígido de 3 ejes es 25 toneladas, pero se amplía a 26 toneladas cuando el eje motor está equipado con neumáticos dobles y suspensión neumática (o reconocida equivalente).",
            isTrickQuestion = true,
            trickWarning = "¡Fíjate en la condición! Sin neumáticos dobles y suspensión neumática son 25 t; con ellos son 26 t."
        ),
        QuestionEntity(
            id = "q_1_7",
            lessonId = 3,
            statement = "Según la normativa vigente (Orden PJC/780/2025), ¿qué masa máxima autorizada puede soportar un eje simple motor?",
            optionA = "10 toneladas.",
            optionB = "12 toneladas.",
            optionC = "13,5 toneladas.",
            correctOption = 1,
            explanation = "La Orden PJC/780/2025 (Anexo IX del RGV) elevó la masa máxima autorizada de un eje simple motor de 11,5 t a 12 toneladas, mientras que el eje simple no motor se mantiene en 10 toneladas.",
            isTrickQuestion = true,
            trickWarning = "¡Actualización normativa 2025-2026! El eje simple motor subió de 11,5 t a 12 toneladas (eje no motor sigue en 10 t)."
        ),
        QuestionEntity(
            id = "q_1_8",
            lessonId = 2,
            statement = "¿Qué se entiende por Masa en Carga (masa real) de un camión?",
            optionA = "La masa efectiva del vehículo y de su carga en un momento dado, incluida la del personal y pasajeros.",
            optionB = "La masa máxima teórica inscrita en la tarjeta de inspección técnica.",
            optionC = "El peso neto de la mercancía sin contar la tara del camión.",
            correctOption = 0,
            explanation = "La Masa en Carga es el peso efectivo que tiene el vehículo en circulación en ese instante (tara + carga real + ocupantes). La MMA es el límite máximo legal permitido.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_9",
            lessonId = 3,
            statement = "¿Cuál es la MMA de un camión rígido de 4 ejes con dos ejes direccionales si el eje motor lleva neumáticos dobles y suspensión neumática?",
            optionA = "31 toneladas.",
            optionB = "32 toneladas.",
            optionC = "36 toneladas.",
            correctOption = 1,
            explanation = "El camión rígido de 4 ejes con dos direccionales tiene una MMA general de 31 toneladas, ampliable a 32 toneladas si el eje motor dispone de neumáticos dobles y suspensión neumática.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_1_10",
            lessonId = 3,
            statement = "¿Puede la Masa en Carga de un camión superar su MMA en algún caso durante una circulación ordinaria?",
            optionA = "Sí, hasta un margen del 5% sin autorización.",
            optionB = "Sí, en autopistas si no supera la masa máxima por eje.",
            optionC = "No, nunca debe superar la MMA autorizada para el vehículo.",
            correctOption = 2,
            explanation = "La masa en carga nunca puede superar la MMA fijada en la documentación del vehículo (salvo transportes especiales con autorización expresa complementaria).",
            isTrickQuestion = false
        ),

        // LECCIÓN 2: Permisos, Documentación e ITV (10 preguntas)
        QuestionEntity(
            id = "q_2_1",
            lessonId = 1,
            statement = "Con el permiso de conducir de la clase C, ¿qué remolque puede arrastrar como máximo un camión?",
            optionA = "Un remolque cuya MMA no exceda de 750 kg.",
            optionB = "Cualquier remolque siempre que el conjunto no supere los 12.000 kg.",
            optionC = "Un semirremolque ligero de hasta 3.500 kg.",
            correctOption = 0,
            explanation = "El permiso C autoriza camiones de MMA > 3.500 kg y solo permite enganchar un remolque ligero cuya MMA no exceda de 750 kg. Para remolques > 750 kg se necesita el permiso C+E.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa clásica! Mucha gente piensa que el carnet C permite remolques > 750 kg si el conjunto no pasa de cierto peso; falso, el tope sin el E es 750 kg."
        ),
        QuestionEntity(
            id = "q_2_2",
            lessonId = 1,
            statement = "¿Cuál es la edad mínima para obtener el permiso C si el aspirante NO posee el CAP de cualificación inicial ordinaria?",
            optionA = "18 años.",
            optionB = "20 años.",
            optionC = "21 años.",
            correctOption = 2,
            explanation = "La edad mínima general para obtener el permiso C es de 21 años. Solo se rebaja a 18 años si se posee el certificado CAP en su modalidad ordinaria (280 horas).",
            isTrickQuestion = true,
            trickWarning = "¡Cuidado con los matices del CAP! Con el CAP acelerado (140 h) sigue exigiendo 21 años para el C."
        ),
        QuestionEntity(
            id = "q_2_3",
            lessonId = 1,
            statement = "¿Cada cuánto tiempo debe renovarse el permiso de la clase C cuando el conductor tiene 40 años?",
            optionA = "Cada 10 años.",
            optionB = "Cada 5 años.",
            optionC = "Cada 3 años.",
            correctOption = 1,
            explanation = "Los permisos profesionales (C1, C1+E, C, C+E, D...) tienen una vigencia de 5 años mientras el titular no cumpla los 65 años, y de 3 años a partir de los 65 años.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_4",
            lessonId = 15,
            statement = "Un camión rígido de 18.000 kg de MMA tiene 4 años de antigüedad desde su primera matriculación. ¿Cada cuánto tiempo debe pasar la ITV?",
            optionA = "Cada 2 años.",
            optionB = "Cada año (anual).",
            optionC = "Cada 6 meses (semestral).",
            correctOption = 1,
            explanation = "Los vehículos destinados al transporte de mercancías de MMA > 3.500 kg pasan la ITV con frecuencia ANUAL desde el primer año hasta los 10 años de antigüedad, y semestral a partir de los 10 años.",
            isTrickQuestion = true,
            trickWarning = "¡No apliques la regla de furgonetas <= 3.500 kg! En camiones > 3.500 kg nunca es bienal: es anual desde el inicio."
        ),
        QuestionEntity(
            id = "q_2_5",
            lessonId = 15,
            statement = "¿Con qué frecuencia pasa la ITV un camión de 12.000 kg de MMA que tiene 11 años de antigüedad?",
            optionA = "Cada año.",
            optionB = "Cada 6 meses.",
            optionC = "Cada 2 años.",
            correctOption = 1,
            explanation = "A partir de los 10 años de antigüedad, todos los vehículos de mercancías > 3.500 kg deben pasar la inspección técnica de forma semestral (cada 6 meses).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_6",
            lessonId = 1,
            statement = "¿Qué requisito previo es imprescindible para poder obtener el permiso de la clase C?",
            optionA = "Ser titular del permiso B en vigor.",
            optionB = "Haber tenido el permiso C1 al menos durante un año.",
            optionC = "Tener al menos 2 años de antigüedad en el permiso B.",
            correctOption = 0,
            explanation = "Para obtener el permiso C basta con ser titular del permiso B en vigor (no se exige antigüedad mínima en el B ni pasar antes por el C1).",
            isTrickQuestion = true,
            trickWarning = "¡Trampa DGT! No se exige tener el permiso C1 previo ni antigüedad mínima en el permiso B."
        ),
        QuestionEntity(
            id = "q_2_7",
            lessonId = 1,
            statement = "¿Cuántas plazas como máximo puede tener un automóvil conducido con el permiso C, incluido el conductor?",
            optionA = "Hasta 8 plazas en total.",
            optionB = "Hasta 9 plazas en total (conductor + 8 pasajeros).",
            optionC = "Hasta 12 plazas si es vehículo mixto.",
            correctOption = 1,
            explanation = "La norma define el permiso C para vehículos diseñados para el transporte de no más de 8 pasajeros además del conductor, lo que suma un máximo de 9 plazas en total.",
            isTrickQuestion = true,
            trickWarning = "¡Lee despacio! '8 pasajeros además del conductor' equivale a 9 plazas totales."
        ),
        QuestionEntity(
            id = "q_2_8",
            lessonId = 16,
            statement = "¿Cada cuántos años debe renovarse la tarjeta de cualificación del conductor (CAP) mediante formación continua?",
            optionA = "Cada 3 años con un curso de 20 horas.",
            optionB = "Cada 5 años con un curso de 35 horas.",
            optionC = "Cada 10 años superando un examen teórico.",
            correctOption = 1,
            explanation = "El CAP tiene una vigencia de 5 años y se renueva realizando un curso de formación continua de 35 horas, sin necesidad de realizar examen en Tráfico.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_9",
            lessonId = 1,
            statement = "¿Qué permiso específico habilita únicamente para camiones con MMA superior a 3.500 kg hasta 7.500 kg?",
            optionA = "El permiso B+E.",
            optionB = "El permiso C1.",
            optionC = "El permiso C.",
            correctOption = 1,
            explanation = "El permiso C1 autoriza la conducción de camiones cuya MMA exceda de 3.500 kg y no sobrepase los 7.500 kg (y hasta 8 pasajeros + conductor).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_2_10",
            lessonId = 1,
            statement = "Un conductor de 66 años renueva su permiso de la clase C. ¿Por cuánto tiempo máximo se le concederá?",
            optionA = "5 años.",
            optionB = "3 años.",
            optionC = "1 año.",
            correctOption = 1,
            explanation = "A partir de los 65 años cumplidos, el periodo de vigencia de los permisos profesionales (C1, C, D...) pasa de 5 años a 3 años.",
            isTrickQuestion = false
        ),

        // LECCIÓN 3: Velocidades y Distancias (10 preguntas)
        QuestionEntity(
            id = "q_3_1",
            lessonId = 9,
            statement = "¿Cuál es la velocidad máxima genérica de un camión de 18.000 kg de MMA en una carretera convencional con arcén pavimentado de 1,80 metros?",
            optionA = "90 km/h.",
            optionB = "80 km/h.",
            optionC = "70 km/h.",
            correctOption = 1,
            explanation = "Para camiones (> 3.500 kg), el límite genérico en cualquier carretera convencional es de 80 km/h, con independencia de la anchura del arcén o de si hay separación física.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa clásica de libro antiguo! El arcén de 1,50 m ya NO da derecho a ir más rápido; en convencional el camión va a 80 km/h."
        ),
        QuestionEntity(
            id = "q_3_2",
            lessonId = 9,
            statement = "¿Cuál es la velocidad máxima genérica para un camión de 12.000 kg en una autopista o autovía fuera de poblado?",
            optionA = "100 km/h.",
            optionB = "90 km/h.",
            optionC = "80 km/h.",
            correctOption = 1,
            explanation = "En autopistas y autovías fuera de poblado, la velocidad máxima genérica para camiones y tractocamiones es de 90 km/h (100 km/h es para autobuses y turismos hasta 120 km/h).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_3",
            lessonId = 9,
            statement = "¿A qué velocidad máxima puede circular un camión por una autopista o autovía que transcurre DENTRO de poblado?",
            optionA = "90 km/h.",
            optionB = "80 km/h.",
            optionC = "50 km/h.",
            correctOption = 1,
            explanation = "En autopistas y autovías dentro de poblado el límite genérico para todo tipo de vehículos es de 80 km/h (salvo que exista señalización específica distinta).",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! Dentro de poblado en autopista/autovía baja a 80 km/h, no es 90 ni 50."
        ),
        QuestionEntity(
            id = "q_3_4",
            lessonId = 9,
            statement = "Circulando con un camión de 12 toneladas por una vía urbana de un único carril por sentido de circulación, ¿cuál es su límite genérico de velocidad?",
            optionA = "50 km/h.",
            optionB = "40 km/h.",
            optionC = "30 km/h.",
            correctOption = 2,
            explanation = "En vías urbanas de un único carril por sentido de circulación el límite genérico es 30 km/h (20 km/h en plataforma única y 50 km/h en vías de 2 o más carriles por sentido).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_5",
            lessonId = 10,
            statement = "¿Qué separación mínima debe mantener un camión de MMA superior a 3.500 kg respecto al vehículo que circula delante si NO tiene propósito de adelantar, en una carretera convencional de un carril por sentido donde se permite adelantar?",
            optionA = "25 metros.",
            optionB = "50 metros.",
            optionC = "100 metros.",
            correctOption = 1,
            explanation = "Los vehículos con MMA > 3.500 kg y los de longitud > 10 m deben guardar al menos 50 metros de separación con el vehículo precedente fuera de poblado cuando no pretendan adelantar.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_6",
            lessonId = 10,
            statement = "¿Es obligatorio para un camión de 18 toneladas guardar los 50 metros de distancia mínima en una autopista con dos carriles por sentido?",
            optionA = "Sí, siempre que no pretenda adelantar.",
            optionB = "No, en vías con más de un carril para el mismo sentido basta guardar la distancia de seguridad para detenerse sin colisionar.",
            optionC = "Sí, salvo en túneles donde son 100 metros.",
            correctOption = 1,
            explanation = "La obligación específica de los 50 metros NO rige en poblado, ni donde esté prohibido adelantar, ni donde haya más de un carril destinado a la circulación en el mismo sentido (ni en circulación saturada).",
            isTrickQuestion = true,
            trickWarning = "¡Trampa muy frecuente! La regla de los 50 m tiene 4 excepciones, entre ellas las vías con 2+ carriles por sentido."
        ),
        QuestionEntity(
            id = "q_3_7",
            lessonId = 9,
            statement = "¿Cuál es la velocidad mínima a la que puede circular un camión por una autopista en condiciones normales de tráfico y visibilidad?",
            optionA = "45 km/h.",
            optionB = "50 km/h.",
            optionC = "60 km/h.",
            correctOption = 2,
            explanation = "En autopistas y autovías está prohibido circular por debajo de 60 km/h (velocidad anormalmente reducida) salvo que las condiciones del tráfico, la vía o el vehículo lo impongan.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_8",
            lessonId = 9,
            statement = "Si un camión transporta mercancías peligrosas por una carretera convencional, ¿cuál es su velocidad máxima genérica?",
            optionA = "80 km/h.",
            optionB = "70 km/h.",
            optionC = "60 km/h.",
            correctOption = 1,
            explanation = "Los vehículos que transportan mercancías peligrosas reducen en 10 km/h la velocidad máxima genérica de su categoría fuera de poblado: 80 - 10 = 70 km/h en convencional (y 80 km/h en autopista).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_3_9",
            lessonId = 11,
            statement = "Para poder adelantar en una carretera convencional, ¿puede un camión (> 3.500 kg) rebasar la velocidad máxima de 80 km/h?",
            optionA = "Sí, hasta 20 km/h más durante el adelantamiento.",
            optionB = "No, ningún vehículo puede superar los límites genéricos para adelantar.",
            optionC = "Sí, hasta 90 km/h si el vehículo adelantado va a menos de 60 km/h.",
            correctOption = 1,
            explanation = "Desde la reforma del Reglamento de Circulación, se eliminó la posibilidad de rebasar en 20 km/h la velocidad máxima para adelantar en carreteras convencionales (y para camiones nunca estuvo permitido).",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! Nunca se puede superar el límite máximo de 80 km/h para adelantar con un camión."
        ),
        QuestionEntity(
            id = "q_3_10",
            lessonId = 10,
            statement = "¿Qué distancia mínima debe guardar dentro de un túnel un camión de MMA superior a 3.500 kg respecto al vehículo que le precede cuando no pretende adelantar?",
            optionA = "50 metros.",
            optionB = "100 metros o al menos 4 segundos.",
            optionC = "150 metros o al menos 6 segundos.",
            correctOption = 2,
            explanation = "En túneles y pasos inferiores, los vehículos cuya MMA supere los 3.500 kg deben mantener una distancia de seguridad mínima de 150 metros o un intervalo de al menos 6 segundos (para el resto de vehículos son 100 m o 4 s).",
            isTrickQuestion = true,
            trickWarning = "¡Trampa de cifras! 100 m / 4 s es para turismos; para camiones > 3.500 kg en túneles son 150 m o 6 segundos."
        ),

        // LECCIÓN 4: Tacógrafo, Conducción y Descansos (10 preguntas)
        QuestionEntity(
            id = "q_4_1",
            lessonId = 18,
            statement = "Tras 4 horas y 30 minutos de conducción ininterrumpida, ¿cómo puede fraccionarse válidamente la pausa obligatoria de 45 minutos?",
            optionA = "Un periodo de 30 minutos seguido de otro de 15 minutos.",
            optionB = "Un primer periodo de al menos 15 minutos seguido de otro de al menos 30 minutos.",
            optionC = "Tres periodos de 15 minutos repartidos en las 4 horas y media.",
            correctOption = 1,
            explanation = "Según el Reglamento (CE) 561/2006, la pausa de 45 minutos puede sustituirse por una pausa de al menos 15 minutos seguida de otra de al menos 30 minutos, en ese orden estricto.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa clásica de examen! El orden 30 + 15 NO es válido; el segundo bloque debe ser obligatoriamente de al menos 30 minutos."
        ),
        QuestionEntity(
            id = "q_4_2",
            lessonId = 18,
            statement = "¿Cuántas veces por semana se puede ampliar el tiempo máximo de conducción diaria de 9 horas a 10 horas?",
            optionA = "Una vez por semana.",
            optionB = "Dos veces por semana.",
            optionC = "Tres veces por semana.",
            correctOption = 1,
            explanation = "El tiempo máximo de conducción diaria es de 9 horas, pudiendo ampliarse hasta un máximo de 10 horas no más de 2 veces durante una misma semana.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_4_3",
            lessonId = 18,
            statement = "Si un conductor realiza 56 horas de conducción en una semana, ¿cuántas horas como máximo podrá conducir la semana inmediatamente siguiente?",
            optionA = "34 horas.",
            optionB = "44 horas.",
            optionC = "56 horas.",
            correctOption = 0,
            explanation = "El límite bisemanal (dos semanas consecutivas) es de 90 horas. Si la primera semana se alcanzaron 56 horas, la segunda semana solo quedan 90 - 56 = 34 horas disponibles.",
            isTrickQuestion = true,
            trickWarning = "¡Pregunta de cálculo DGT! Nunca olvides el tope bisemanal de 90 horas."
        ),
        QuestionEntity(
            id = "q_4_4",
            lessonId = 18,
            statement = "¿Cuántas veces puede tomar un descanso diario reducido (de 9 a menos de 11 horas) un conductor entre dos descansos semanales?",
            optionA = "Máximo 2 veces.",
            optionB = "Máximo 3 veces.",
            optionC = "Máximo 4 veces.",
            correctOption = 1,
            explanation = "Un conductor puede realizar como máximo 3 períodos de descanso diario reducido (mínimo 9 horas e inferior a 11 horas) entre dos períodos de descanso semanal.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_4_5",
            lessonId = 18,
            statement = "Para fraccionar el descanso diario normal en dos tramos (sumando 12 horas), ¿cuál es la única combinación válida?",
            optionA = "Un primer periodo de 4 horas y un segundo de 8 horas.",
            optionB = "Un primer periodo de al menos 3 horas seguido de un segundo de al menos 9 horas.",
            optionC = "Un primer periodo de 9 horas seguido de otro de 3 horas.",
            correctOption = 1,
            explanation = "El descanso diario normal fraccionado debe ser de al menos 3 horas ininterrumpidas seguidas de otro periodo de al menos 9 horas ininterrumpidas (orden 3 + 9).",
            isTrickQuestion = true,
            trickWarning = "¡Ojo al orden! Primero >= 3 horas y segundo >= 9 horas (total 12 h)."
        ),
        QuestionEntity(
            id = "q_4_6",
            lessonId = 17,
            statement = "¿Cuántos días de registros de actividad en tacógrafo debe poder presentar el conductor si le detienen en un control en carretera?",
            optionA = "El día en curso y los 15 días anteriores.",
            optionB = "El día en curso y los 28 días anteriores.",
            optionC = "El día en curso y los 56 días anteriores.",
            correctOption = 2,
            explanation = "De acuerdo con la normativa europea vigente (Paquete de Movilidad, desde el 31/12/2024), el conductor debe llevar y poder presentar los registros del día en curso y de los 56 días anteriores.",
            isTrickQuestion = true,
            trickWarning = "¡Actualización normativa! Antes eran 28 días, pero desde finales de 2024 son 56 días anteriores."
        ),
        QuestionEntity(
            id = "q_4_7",
            lessonId = 17,
            statement = "¿Cada cuántos días como máximo es obligatorio descargar los datos almacenados en la tarjeta digital del conductor?",
            optionA = "Cada 15 días.",
            optionB = "Cada 28 días.",
            optionC = "Cada 90 días.",
            correctOption = 1,
            explanation = "La tarjeta del conductor debe descargarse al menos cada 28 días naturales, mientras que la memoria de la unidad intravehicular (tacógrafo) se descarga al menos cada 90 días.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_4_8",
            lessonId = 17,
            statement = "En el tacógrafo digital, ¿qué símbolo debe seleccionar el conductor cuando realiza labores de carga y descarga del camión?",
            optionA = "Disponibilidad (cuadrado partido en diagonal).",
            optionB = "Otros trabajos (martillos cruzados).",
            optionC = "Descanso (cama).",
            correctOption = 1,
            explanation = "Las tareas de carga, descarga, limpieza o mantenimiento del camión se registran como 'Otros trabajos' (dos martillos cruzados), nunca como pausa ni descanso.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa habitual! Cargar o descargar el camión NO cuenta como descanso ni pausa."
        ),
        QuestionEntity(
            id = "q_4_9",
            lessonId = 18,
            statement = "Si un conductor toma un descanso semanal reducido de 24 horas, ¿antes de cuándo debe compensar las 21 horas que faltan hasta las 45 horas?",
            optionA = "Antes de finalizar la semana siguiente.",
            optionB = "Antes de finalizar la tercera semana siguiente a la semana en cuestión.",
            optionC = "En los 30 días naturales posteriores.",
            correctOption = 1,
            explanation = "La reducción del descanso semanal debe compensarse mediante un descanso equivalente tomado en una sola vez antes del final de la tercera semana siguiente, unido a otro descanso de al menos 9 horas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_4_10",
            lessonId = 17,
            statement = "¿Qué validez administrativa tiene la tarjeta del conductor para el tacógrafo digital?",
            optionA = "2 años.",
            optionB = "5 años.",
            optionC = "10 años.",
            correctOption = 1,
            explanation = "La tarjeta de conductor del tacógrafo digital es personal e intransferible y tiene una validez máxima de 5 años.",
            isTrickQuestion = false
        )
    )
}
