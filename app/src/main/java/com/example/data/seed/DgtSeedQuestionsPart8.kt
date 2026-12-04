package com.example.data.seed

import com.example.data.model.QuestionEntity

object DgtSeedQuestionsPart8 {

    fun questions(): List<QuestionEntity> = listOf(
        // LECCIÓN 12 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_12_1",
            lessonId = 12,
            statement = "En un tramo estrecho sin señalizar en terreno llano coinciden un camión rígido de 18 toneladas y una autocaravana de 3.200 kg. ¿Quién tiene prioridad?",
            optionA = "La autocaravana (ocupa el 4º puesto en el orden reglamentario junto con los turismos con remolque ligero, por delante de autobuses y camiones).",
            optionB = "El camión de 18 toneladas por su mayor MMA.",
            optionC = "El vehículo que lleve encendidas las luces antiniebla.",
            correctOption = 0,
            explanation = "En el orden oficial de pasos estrechos sin señalizar en llano: 1º Especiales > 2º Conjuntos > 3º Tracción animal > 4º Turismos con remolque <= 750 kg y Autocaravanas > 5º Autobuses > 6º Camiones/furgones > 7º Turismos.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa de lista! Las autocaravanas (4º) y los autobuses (5º) pasan ANTES que los camiones (6º)."
        ),
        QuestionEntity(
            id = "q_26_12_2",
            lessonId = 12,
            statement = "En un paso estrecho llano sin señalizar coinciden un camión y un vehículo de tracción animal (carro tirado por caballos). ¿Quién pasa primero?",
            optionA = "El vehículo de tracción animal (3º puesto frente al 6º puesto del camión).",
            optionB = "El camión, por tratarse de un vehículo a motor.",
            optionC = "Ninguno, ambos retroceden a la vez.",
            correctOption = 0,
            explanation = "Los vehículos de tracción animal tienen preferencia en pasos estrechos sin señalizar sobre turismos con remolque ligero, autocaravanas, autobuses, camiones y turismos por su dificultad para dar marcha atrás.",
            isTrickQuestion = true,
            trickWarning = "¡No te dejes llevar por el motor! La tracción animal (3º) pasa antes que el camión (6º)."
        ),
        QuestionEntity(
            id = "q_26_12_3",
            lessonId = 12,
            statement = "Si un camión ya ha entrado dentro de un puente estrecho en llano sin señalizar antes de que llegue en sentido contrario un autobús, ¿quién tiene preferencia?",
            optionA = "El camión, porque la regla básica en pasos estrechos sin señalizar es que pasa primero el vehículo que haya entrado primero.",
            optionB = "El autobús siempre, obligando al camión a dar marcha atrás todo el puente.",
            optionC = "El de menor altura.",
            correctOption = 0,
            explanation = "El orden jerárquico de categorías solo se aplica cuando existen dudas sobre quién entró antes o llegan simultáneamente. Si uno ya está dentro, tiene prioridad para terminar de pasar.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_12_4",
            lessonId = 12,
            statement = "Dos camiones de igual anchura (2,55 m) y longitud (10 m) coinciden en un puente estrecho llano y tendrían que dar marcha atrás exactamente la misma distancia (15 m). Uno tiene 18 t de MMA y el otro 12 t. ¿Quién pasa primero?",
            optionA = "El camión de mayor Masa Máxima Autorizada (18 toneladas).",
            optionB = "El camión de menor MMA (12 toneladas).",
            optionC = "El que circule en dirección norte.",
            correctOption = 0,
            explanation = "En empate de categoría y distancia marcha atrás, se desempata por: 1º mayor anchura, 2º mayor longitud, 3º mayor Masa Máxima Autorizada (MMA).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_12_5",
            lessonId = 12,
            statement = "Un estrechamiento con señal R-5 (prioridad sentido contrario) o R-6 está además regulado por personal de obras con paletas de señalización. ¿Qué prevalece?",
            optionA = "Las indicaciones del personal de obras debidamente habilitado (o semáforos de obra), que prevalecen sobre la señalización fija o normas generales.",
            optionB = "Siempre el orden de categoría de camiones.",
            optionC = "La señal R-6 ignora siempre al personal de obras.",
            correctOption = 0,
            explanation = "En el orden de prioridad entre señales: Agentes / Personal de obras habilitado > Señalización circunstancial > Semáforos > Señales verticales > Marcas viales.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_12_6",
            lessonId = 12,
            statement = "En un tramo de gran pendiente (8% de inclinación) sin señalizar coinciden un turismo que sube y un camión pesado que baja. No hay apartaderos próximos. ¿Quién tiene prioridad?",
            optionA = "El turismo que sube, porque en tramos de gran pendiente (>= 7%) tiene preferencia el vehículo que circula en sentido ascendente.",
            optionB = "El camión que baja por su mayor peso.",
            optionC = "El camión siempre que lleve luces de emergencia.",
            correctOption = 0,
            explanation = "En pendientes del 7% o más sin señalizar desaparece la tabla de pesos/tipos: siempre tiene prioridad el vehículo que sube (salvo si llega antes a un apartadero).",
            isTrickQuestion = true,
            trickWarning = "¡Regla de gran pendiente >= 7%! Sube manda aunque sea un turismo frente a un camión."
        ),
        QuestionEntity(
            id = "q_26_12_7",
            lessonId = 12,
            statement = "¿Qué indica la señal de peligro P-16b acompañada del porcentaje '9%'?",
            optionA = "Peligro por la proximidad de una subida con fuerte pendiente del 9%.",
            optionB = "Bajada peligrosa del 9%.",
            optionC = "Peralte lateral del 9%.",
            correctOption = 0,
            explanation = "En la señal triangular P-16b el trazado y la cifra ascienden de izquierda a derecha (fuerte subida); en la P-16a descienden de izquierda a derecha (fuerte bajada).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_12_8",
            lessonId = 12,
            statement = "En un puente estrecho sin señalizar en llano coinciden un camión rígido de 18 t y un furgón de reparto de 3.400 kg. Ambos pertenecen al grupo de 'camiones, tractocamiones y furgones'. Si tienen que recorrer la misma distancia atrás, ¿quién pasa primero?",
            optionA = "El camión de 18 t por tener mayor anchura/longitud/MMA (dentro de la misma categoría).",
            optionB = "El furgón de 3.400 kg por ser más pequeño.",
            optionC = "Ninguno hasta que se corte la vía.",
            correctOption = 0,
            explanation = "Camiones, tractocamiones y furgones están en el mismo escalón (6º). Si la distancia marcha atrás es igual, gana el de mayor anchura, longitud o MMA.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_12_9",
            lessonId = 12,
            statement = "Si un camión se aproxima a un estrechamiento señalizado con R-6 (cuadrado azul con prioridad para nuestro sentido), pero observa que un turismo en sentido contrario ya ha entrado y está dentro del paso estrecho, ¿qué debe hacer?",
            optionA = "Detenerse antes de entrar y permitir que salga el turismo para evitar un bloqueo o colisión frontal.",
            optionB = "Entrar igualmente haciendo valer su prioridad de R-6.",
            optionC = "Acelerar tocando el claxon.",
            correctOption = 0,
            explanation = "Aunque tenga prioridad señalizada por R-6, ningún conductor debe penetrar en un estrechamiento si puede quedar inmovilizado dentro bloqueando a quien ya accedió.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_12_10",
            lessonId = 12,
            statement = "Un camión entra en un estrechamiento en llano y detrás de él circula un turismo. Frente a ellos, otro camión entra por el lado contrario. ¿Cómo afecta llevar otros vehículos detrás a la regla de mayor distancia marcha atrás?",
            optionA = "Se evalúa la dificultad y distancia total de maniobra en condiciones seguras: dará marcha atrás quien lo tenga más fácil y seguro sin poner en riesgo al tráfico detenido.",
            optionB = "Nunca importa lo que haya detrás.",
            optionC = "Todos los vehículos detrás deben abandonar sus vehículos.",
            correctOption = 0,
            explanation = "La normativa y prudencia vial indican ceder el paso a quien tenga que dar marcha atrás mayor distancia o presente mayor dificultad/riesgo de maniobra.",
            isTrickQuestion = false
        ),

        // LECCIÓN 13 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_13_1",
            lessonId = 13,
            statement = "¿Qué vehículos tienen prohibida la entrada ante la señal circular de prohibición R-109 (camión con explosión encima en triángulo rojo/negro)?",
            optionA = "Vehículos que transporten mercancías explosivas o fácilmente inflamables (según reglamento ADR).",
            optionB = "Todos los camiones frigoríficos.",
            optionC = "Únicamente camiones de basura.",
            correctOption = 0,
            explanation = "R-108 prohíbe mercancías peligrosas en general; R-109 prohíbe específicamente mercancías explosivas o inflamables; R-110 prohíbe contaminantes del agua (> cantidad reglamentaria).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_13_2",
            lessonId = 13,
            statement = "¿Qué prohíbe la señal circular R-110 (camión cisterna sobre dos líneas onduladas azules)?",
            optionA = "La entrada a vehículos que transporten más de 1.000 litros de productos capaces de contaminar el agua.",
            optionB = "La circulación por vías con charcos de lluvia.",
            optionC = "El lavado de camiones en áreas de servicio.",
            correctOption = 0,
            explanation = "La señal R-110 protege zonas de captación de agua potable o acuíferos prohibiendo el paso a vehículos con productos contaminantes del agua.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_13_3",
            lessonId = 13,
            statement = "Encuentra una señal de prohibición de adelantamiento específica para camiones (R-306: círculo rojo con un camión rojo adelantando a un turismo negro). ¿A quién prohíbe adelantar?",
            optionA = "Prohíbe a los camiones cuya MMA exceda de 3.500 kg adelantar a los vehículos de motor que circulen por la calzada (salvo que estos sean motocicletas de dos ruedas y no invada el sentido contrario).",
            optionB = "Prohíbe a los turismos adelantar a los camiones.",
            optionC = "Prohíbe circular a camiones de más de 12 metros.",
            correctOption = 0,
            explanation = "La señal R-306 prohíbe adelantar específicamente a camiones con MMA > 3.500 kg (a diferencia de R-305 que prohíbe a todos los vehículos).",
            isTrickQuestion = true,
            trickWarning = "¡Lee el dibujo de R-306! Camión rojo a la izquierda = el camión > 3.500 kg es quien tiene prohibido adelantar."
        ),
        QuestionEntity(
            id = "q_26_13_4",
            lessonId = 13,
            statement = "¿Hasta dónde rige la prohibición de adelantar impuesta por la señal R-306 para camiones?",
            optionA = "Hasta encontrar una señal de 'Fin de prohibición de adelantamiento para camiones' (R-503), 'Fin de todas las prohibiciones' (R-500) o hasta la siguiente intersección si iba asociada a una señal vertical de peligro.",
            optionB = "Únicamente durante 100 metros fijos siempre.",
            optionC = "Hasta el próximo cambio de rasante únicamente.",
            correctOption = 0,
            explanation = "Las prohibiciones R-305/R-306 continúan vigentes hasta la señal de fin de prohibición específica (R-503 para camiones) o R-500 (fin de prohibiciones).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_13_5",
            lessonId = 13,
            statement = "Un autobús de pasajeros de 16 toneladas de MMA llega ante una señal R-106 (camión negro sin cifra) y después ante una R-201 ('12 t' sin camión). ¿Qué señales le afectan?",
            optionA = "La R-106 NO le afecta (solo afecta a vehículos de mercancías), pero la R-201 SÍ le afecta si su masa real en carga supera 12 toneladas.",
            optionB = "Le afectan ambas por pesar más de 3.500 kg.",
            optionC = "No le afecta ninguna al ser transporte de viajeros.",
            correctOption = 0,
            explanation = "R-106 y R-107 llevan icono de mercancías (camiones/furgones), por lo que no afectan a autobuses. En cambio, R-201 (cifra sola) limita la masa real en carga de CUALQUIER vehículo.",
            isTrickQuestion = true,
            trickWarning = "¡Distinción clásica! R-106/R-107 = solo mercancías; R-201 = cualquier vehículo según peso real."
        ),
        QuestionEntity(
            id = "q_26_13_6",
            lessonId = 13,
            statement = "Ante una señal R-202 de limitación de masa por eje ('5 t'), su camión rígido de 2 ejes pesa en total 9,5 toneladas en báscula, pero reparte 3,5 t delante y 6,0 t en el eje trasero. ¿Puede pasar?",
            optionA = "No, porque el eje trasero (6,0 t) supera el límite de 5 toneladas por eje fijado por la señal R-202.",
            optionB = "Sí, porque 9,5 t dividido entre 2 ejes da 4,75 t de media.",
            optionC = "Sí, porque no es una señal R-107.",
            correctOption = 0,
            explanation = "La señal R-202 prohíbe el paso cuando cualquiera de los ejes individuales del vehículo transmite más masa que la cifra marcada, no el promedio.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_13_7",
            lessonId = 13,
            statement = "¿Qué significa encontrar bajo una señal R-301 '60' el panel complementario rectangular S-860 con silueta de camión junto a una flecha de salida?",
            optionA = "Que la limitación máxima de 60 km/h se aplica exclusivamente a los vehículos destinados al transporte de mercancías.",
            optionB = "Que hay área de descanso para camiones a 60 km.",
            optionC = "Que solo pueden pasar camiones de 60 toneladas.",
            correctOption = 0,
            explanation = "Los paneles S-860 concretan la clase de vehículo afectada por la señal principal: en este caso, únicamente camiones/furgones de mercancías.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_13_8",
            lessonId = 13,
            statement = "Una señal R-107 marca '7,5 t'. Su camión tiene una MMTA técnica de 10 t, pero en su Tarjeta ITV se rebajó la MMA legal a 7.500 kg (7,5 t). ¿Puede pasar?",
            optionA = "Sí, porque la señal R-107 prohíbe únicamente a vehículos cuya MMA supere la cifra indicada (7,5 t no supera 7,5 t).",
            optionB = "No, porque igualar la cifra prohíbe pasar.",
            optionC = "No, porque manda la MMTA de 10 t.",
            correctOption = 0,
            explanation = "Las señales de prohibición R-107 y R-201..R-205 prohíben cuando se SUPERA la cifra indicada; si la MMA coincide exactamente (7,5 t <= 7,5 t), sí puede entrar.",
            isTrickQuestion = true,
            trickWarning = "¡'Superior a' no significa 'igual'! Con MMA 7,5 t ante señal 7,5 t SÍ puedes pasar."
        ),
        QuestionEntity(
            id = "q_26_13_9",
            lessonId = 13,
            statement = "¿Qué indica una señal de peligro triangular con la silueta de un camión volcado hacia un lado (o peligro por ráfagas laterales/vuelco)?",
            optionA = "Peligro por inclinación/vuelco o fuerte viento lateral transversal según el pictograma (P-29 viento transversal con manga de viento).",
            optionB = "Estacionamiento reservado para camiones basculantes.",
            optionC = "Obligación de volcar la carga.",
            correctOption = 0,
            explanation = "La señal P-29 advierte de peligro por soplar frecuentemente viento fuerte en dirección transversal (muy peligroso para camiones caja cerrada por efecto vela).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_13_10",
            lessonId = 13,
            statement = "¿Qué indica una señal cuadrada de indicación S-17 o S-124 con silueta de camión y surtidor/llave inglesa?",
            optionA = "Señales informativas de servicio (estación de servicio, taller o estacionamiento específico para vehículos de mercancías).",
            optionB = "Prohibición de entrada a camiones averiados.",
            optionC = "Obligación de pasar la ITV.",
            correctOption = 0,
            explanation = "Las señales cuadradas azules de servicio (S-100..S-127) informan sobre áreas de servicio, estacionamiento reservado o puntos de asistencia para vehículos pesados.",
            isTrickQuestion = false
        ),

        // LECCIÓN 14 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_14_1",
            lessonId = 14,
            statement = "¿Qué diferencia existe reglamentariamente entre 'Detención', 'Parada' y 'Estacionamiento'?",
            optionA = "Detención es involuntaria (emergencia, tráfico o norma); Parada es inmovilización voluntaria < 2 minutos sin que el conductor abandone el vehículo; Estacionamiento es inmovilización voluntaria >= 2 minutos o abandonando el vehículo.",
            optionB = "Parada dura hasta 15 minutos aunque el conductor se marche a comer.",
            optionC = "Detención y estacionamiento son exactamente lo mismo.",
            correctOption = 0,
            explanation = "El Anexo I de la Ley de Tráfico distingue claramente: Parada (< 2 min y conductor presente); Estacionamiento (>= 2 min o conductor ausente); Detención (inmovilización impuesta por tráfico, señal o emergencia).",
            isTrickQuestion = true,
            trickWarning = "¡No basta que pasen menos de 2 min! Si el conductor se baja y abandona el camión, ya es ESTACIONAMIENTO."
        ),
        QuestionEntity(
            id = "q_26_14_2",
            lessonId = 14,
            statement = "¿Está permitido realizar una parada o estacionamiento en una autopista o autovía fuera de las áreas de servicio o descanso expresamente habilitadas?",
            optionA = "No, está prohibido parar o estacionar en autopistas y autovías salvo en los lugares habilitados al efecto (y salvo emergencia inmovilizando lo más fuera de la calzada posible).",
            optionB = "Sí, en cualquier punto del arcén durante 10 minutos para consultar el teléfono.",
            optionC = "Sí, de noche con las luces de emergencia.",
            correctOption = 0,
            explanation = "En autopistas y autovías está prohibido parar y estacionar fuera de las zonas especialmente habilitadas; hacerlo en el arcén sin avería ni emergencia real es infracción grave muy peligrosa.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_14_3",
            lessonId = 14,
            statement = "En una vía interurbana convencional con arcén transitable, ¿dónde debe inmovilizarse un camión si necesita parar o estacionar fuera de poblado?",
            optionA = "Siempre fuera de la calzada, en el lado derecho de esta y dejando libre la parte transitable del arcén (si existe zona fuera del arcén).",
            optionB = "Sobre el carril derecho en el sentido de la marcha.",
            optionC = "En el lado izquierdo frente al tráfico contrario.",
            correctOption = 0,
            explanation = "Fuera de poblado, la parada o estacionamiento deberá efectuarse siempre fuera de la calzada, en el lado derecho de esta y dejando libre la parte transitable del arcén.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_14_4",
            lessonId = 14,
            statement = "Si estaciona un camión con caja de cambios manual de 14 toneladas en una pendiente DESCENDENTE sensible, ¿qué tres medidas mecánicas debe aplicar además de orientar ruedas al bordillo?",
            optionA = "Freno de estacionamiento firme, dejar engranada la MARCHA ATRÁS y colocar los calzos homologados.",
            optionB = "Dejar punto muerto y poner una piedra en la rueda trasera.",
            optionC = "Dejar la 5ª marcha y apagar la batería.",
            correctOption = 0,
            explanation = "En bajada: freno de estacionamiento, marcha atrás engranada (1ª en subida), calzos reglamentarios y ruedas directrices hacia el bordillo.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_14_5",
            lessonId = 14,
            statement = "¿Cuándo es obligatorio que los vehículos de más de 3.500 kg utilicen calzos al estacionar?",
            optionA = "Cuando estacionen en una pendiente sensible (no siendo obligatorio en terreno completamente llano, aunque debe llevarlos).",
            optionB = "Únicamente cuando nieva.",
            optionC = "Cada vez que se detienen ante un semáforo en rojo.",
            correctOption = 0,
            explanation = "El art. 92 del RGC exige calzar con calzos (o apoyar rueda en bordillo en pendiente) a los vehículos de > 3.500 kg, conjuntos y autobuses estacionados en pendiente sensible.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_14_6",
            lessonId = 14,
            statement = "Un camión estaciona frente a la salida de vehículos de una nave industrial señalizada con vado, aunque el conductor asegura estar a menos de 50 metros descargando. ¿Es correcto?",
            optionA = "No, obstaculizar la utilización normal del paso de salida o acceso a un inmueble debidamente señalizado constituye estacionamiento prohibido que obstaculiza gravemente.",
            optionB = "Sí, si es menos de 15 minutos en camión.",
            optionC = "Sí, si deja las luces de emergencia encendidas.",
            correctOption = 0,
            explanation = "Las luces de emergencia no autorizan a aparcar en doble fila, pasos de peatones ni vados señalizados; obstaculizar un vado es sancionable con posible retirada por grúa.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_14_7",
            lessonId = 14,
            statement = "Al abandonar la cabina después de estacionar el camión en la vía pública, ¿qué precauciones obligatorias debe tomar el conductor?",
            optionA = "Parar el motor, desconectar el sistema de arranque y, si el vehículo dispone de él, retirar la llave de contacto y asegurar el freno de estacionamiento.",
            optionB = "Dejar el motor encendido al ralentí durante toda la noche para mantener el aire de los calderines.",
            optionC = "Dejar las puertas abiertas sin seguro.",
            correctOption = 0,
            explanation = "Al dejar el vehículo estacionado, el conductor debe parar el motor, desconectar el arranque y adoptar las precauciones necesarias para impedir su uso sin autorización.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_14_8",
            lessonId = 14,
            statement = "¿Está permitido estacionar un camión de 12 toneladas sobre la acera o zona peatonal cuando es ancha y solo va a descargar 5 minutos?",
            optionA = "No, está prohibido parar y estacionar sobre aceras, paseos y demás zonas destinadas al paso de peatones (salvo excepción expresa municipal en zonas señalizadas).",
            optionB = "Sí, si deja al menos 1 metro para peatones.",
            optionC = "Sí, siempre que no rompa las baldosas.",
            correctOption = 0,
            explanation = "Parar o estacionar sobre aceras o zonas peatonales está prohibido y además puede hundir aceras y canalizaciones subterráneas debido al elevado peso por eje de un camión.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_14_9",
            lessonId = 14,
            statement = "¿Cómo deben realizarse las operaciones de carga y descarga respecto al ruido y horario en zonas urbanas?",
            optionA = "Procurando evitar ruidos y molestias innecesarias, sin depositar la mercancía en la vía y respetando las ordenanzas municipales y horarios de las zonas de carga y descarga.",
            optionB = "Con el motor acelerado y música alta para advertir a los vecinos.",
            optionC = "Las normas de carga y descarga solo se aplican en autopistas.",
            correctOption = 0,
            explanation = "El art. 16 del RGC obliga a hacer la carga y descarga con celeridad, sin depositar bultos en calzada o acera y evitando ruidos y molestias innecesarias.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_14_10",
            lessonId = 14,
            statement = "Si un camión tiene que estacionar en un tramo de calle donde la distancia entre el lateral del camión y una línea longitudinal continua es de 2,60 metros, ¿es correcto?",
            optionA = "No, constituye un estacionamiento prohibido que obstaculiza gravemente por dejar menos de 3 metros libres hasta la marca continua o borde opuesto.",
            optionB = "Sí, basta con dejar 2,00 metros.",
            optionC = "Sí, si pliega los espejos retrovisores.",
            correctOption = 0,
            explanation = "Para no obligar a otros conductores a pisar una línea continua o impedir el paso, el espacio libre mínimo entre el vehículo estacionado y el borde opuesto o marca continua debe ser al menos de 3 metros.",
            isTrickQuestion = false
        ),

        // LECCIÓN 15 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_15_1",
            lessonId = 15,
            statement = "Un camión rígido de 18 toneladas tiene exactamente 9 años de antigüedad desde su primera matriculación. ¿Cada cuánto tiempo pasa actualmente la ITV?",
            optionA = "Anual (cada año); al cumplir los 10 años pasará a ser semestral (cada 6 meses).",
            optionB = "Cada 2 años hasta cumplir los 10.",
            optionC = "Semestral desde los 6 años.",
            correctOption = 0,
            explanation = "Para vehículos de mercancías de MMA > 3.500 kg: ITV ANUAL hasta los 10 años de antigüedad, y SEMESTRAL a partir de los 10 años.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_15_2",
            lessonId = 15,
            statement = "¿Cada cuánto tiempo pasa la ITV un camión ligero o furgón de MMA <= 3.500 kg a partir de los 10 años de antigüedad, comparado con uno > 3.500 kg?",
            optionA = "Ambos pasan a tener ITV semestral (cada 6 meses) a partir de los 10 años (aunque los <= 3.500 kg están exentos los 2 primeros años y son bienales hasta los 6, mientras los > 3.500 kg son anuales desde el año 1).",
            optionB = "El camión > 3.500 kg pasa cada 5 años.",
            optionC = "Ninguno pasa ITV a partir de los 10 años.",
            correctOption = 0,
            explanation = "A diferencia de los furgones <= 3.500 kg (exentos 2 años, bienal 2-6, anual 6-10, semestral >10), los camiones > 3.500 kg son anuales desde el principio (1-10 años) y semestrales desde los 10 años.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_15_3",
            lessonId = 15,
            statement = "Si un camión tiene resultado 'Desfavorable' en la ITV y supera el plazo máximo de 2 meses sin volver a pasarla corregido, ¿qué sucede?",
            optionA = "No puede circular en absoluto y la estación ITV comunicará el incumplimiento a Tráfico pudiendo proponerse la baja temporal de oficio.",
            optionB = "Se renueva automáticamente por otros 6 meses.",
            optionC = "Se convierte en ITV Favorable con defecto leve.",
            correctOption = 0,
            explanation = "Durante esos 2 meses el camión solo puede desplazarse al taller y regresar a la estación ITV; agotar el plazo sin subsanar conlleva propuesta de baja de oficio y prohibición total de circular.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_15_4",
            lessonId = 15,
            statement = "¿Qué ocurre si un camión pasa la ITV con resultado 'Favorable con defectos leves'?",
            optionA = "El camión está autorizado a circular normalmente, pero el titular queda obligado a subsanar esos defectos leves en un plazo máximo de 2 meses (sin necesidad de volver a pasar inspección hasta la próxima periódica).",
            optionB = "Debe volver al día siguiente obligatoriamente.",
            optionC = "Tiene prohibido transportar mercancía durante 15 días.",
            correctOption = 0,
            explanation = "Los defectos leves permiten aprobar la ITV, debiendo repararlos el titular sin volver a inspección hasta la siguiente fecha de vencimiento.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_15_5",
            lessonId = 15,
            statement = "En un control de documentación, el agente comprueba que usted presenta una fotocopia compulsada de la Tarjeta ITV en lugar del original o formato electrónico oficial. ¿Es válida la fotocopia?",
            optionA = "Solo es válida si la fotocopia ha sido debidamente cotejada y compulsada por un organismo competente (o si se muestra el original o app oficial miDGT en España).",
            optionB = "Sí, basta una fotocopia simple hecha en casa.",
            optionC = "Nunca sirve ni compulsada ni en miDGT.",
            correctOption = 0,
            explanation = "Una fotocopia simple carece de validez; debe portarse el documento original, el documento electrónico válido en miDGT dentro de España o una copia debidamente cotejada/compulsada.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_15_6",
            lessonId = 15,
            statement = "Un camión realiza una reforma importante sustituyendo su motor por otro de distinta potencia o añadiendo una grúa hidráulica autocargante. ¿De qué plazo dispone para presentar el camión en la ITV?",
            optionA = "Debe pasar inspección técnica extraordinaria antes de circular habitualmente (plazo máximo reglamentario de 15 días tras realizar la reforma en taller autorizado).",
            optionB = "Un año natural completo.",
            optionC = "No hace falta acudir a la ITV si el taller emite factura.",
            correctOption = 0,
            explanation = "Las reformas de importancia requieren proyecto/certificado de taller e inspección técnica extraordinaria en ITV en el plazo de 15 días para quedar anotadas en la Tarjeta ITV.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_15_7",
            lessonId = 15,
            statement = "¿Qué cubre principalmente el Seguro Obligatorio de Responsabilidad Civil (SOA) de un camión?",
            optionA = "Los daños materiales y personales causados a terceros con motivo de la circulación del camión, dentro de los límites legales (NO cubre los daños propios del camión ni lesiones del conductor culpable).",
            optionB = "Cubre siempre cualquier multa de tráfico y el valor de la mercancía propia.",
            optionC = "Cubre exclusivamente el robo del camión.",
            correctOption = 0,
            explanation = "El seguro obligatorio cubre responsabilidad civil frente a terceros (víctimas y bienes ajenos); nunca cubre las lesiones del conductor responsable ni los daños materiales propios del vehículo asegurado ni de la mercancía porteada (para eso existen seguros voluntarios/de carga).",
            isTrickQuestion = true,
            trickWarning = "¡Clásica de seguros! El SOA obligatorio NUNCA cubre los daños propios del camión ni los del conductor causante."
        ),
        QuestionEntity(
            id = "q_26_15_8",
            lessonId = 15,
            statement = "¿Qué consecuencias conlleva circular con un camión de 18 toneladas sin tener contratado el Seguro Obligatorio de Automóviles en vigor?",
            optionA = "Multa económica elevada (hasta 1.500–3.000 € según caso), depósito/inmovilización inmediata del vehículo por cuenta del titular y prohibición de circular.",
            optionB = "Solo una advertencia de 50 euros si no hay accidente.",
            optionC = "Pérdida de 6 puntos del permiso C.",
            correctOption = 0,
            explanation = "Circular sin seguro obligatorio conlleva inmovilización y depósito del camión más una fuerte sanción económica (no resta puntos del permiso, pero impide circular).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_15_9",
            lessonId = 15,
            statement = "Un remolque ligero (MMA <= 750 kg) enganchado a un camión rígido, ¿necesita tener su propio permiso de circulación y matrícula roja independiente?",
            optionA = "No; los remolques <= 750 kg llevan la misma matrícula del camión tractor y carecen de permiso de circulación propio (aunque SÍ tienen su propia Tarjeta ITV).",
            optionB = "Sí, llevan siempre matrícula roja y permiso de circulación aparte.",
            optionC = "No llevan ni siquiera tarjeta de inspección técnica.",
            correctOption = 0,
            explanation = "Solo los remolques y semirremolques > 750 kg de MMA llevan matrícula roja propia, permiso de circulación propio y seguro propio; los <= 750 kg llevan tarjeta ITV pero comparten matrícula y seguro del camión.",
            isTrickQuestion = true,
            trickWarning = "¡Distingue <= 750 kg (solo Tarjeta ITV + matrícula del camión) de > 750 kg (matrícula roja + permiso + seguro propio)!"
        ),
        QuestionEntity(
            id = "q_26_15_10",
            lessonId = 15,
            statement = "Si cambia su domicilio fiscal o residencial, ¿en qué plazo máximo debe comunicarlo a la DGT para actualizar sus permisos de conducir y circulación?",
            optionA = "En un plazo máximo de 15 días naturales.",
            optionB = "No es obligatorio hasta la siguiente renovación de los 5 años.",
            optionC = "En un plazo de 6 meses.",
            correctOption = 0,
            explanation = "Todo titular de permiso de conducir o circulación debe comunicar cualquier variación de domicilio a la Jefatura de Tráfico (también online/miDGT) en el plazo de 15 días.",
            isTrickQuestion = false
        ),

        // LECCIÓN 16 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_16_1",
            lessonId = 16,
            statement = "¿Qué vehículos de transporte de mercancías necesitan autorización administrativa de transporte público (MDP) en España según la LOTT?",
            optionA = "Con carácter general, los vehículos de transporte público por cuenta ajena cuya MMA supere las 2 toneladas (2.000 kg) de MMA (exentos <= 2.000 kg).",
            optionB = "Únicamente camiones de más de 40 toneladas.",
            optionC = "Todo vehículo incluidas bicicletas de reparto.",
            correctOption = 0,
            explanation = "Conforme a la LOTT/ROTT, están exentos de autorización de transporte público los vehículos <= 2.000 kg de MMA y los privados complementarios (MPC) <= 3.500 kg de MMA.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_16_2",
            lessonId = 16,
            statement = "¿Qué diferencia existe entre una autorización de transporte 'MDP' y una 'MPC'?",
            optionA = "MDP habilita para transporte público por cuenta ajena cobrando portes; MPC (Privado Complementario) habilita solo para transportar mercancías propias como complemento de la actividad principal de la empresa.",
            optionB = "MPC es para transporte internacional peligroso y MDP solo urbano.",
            optionC = "MDP es para vehículos <= 3.500 kg únicamente.",
            correctOption = 0,
            explanation = "MDP = Mercancías Discrecional Público (transportistas que cobran a terceros). MPC = Mercancías Privado Complementario (mercancía propia de fábrica/comercio).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_16_3",
            lessonId = 16,
            statement = "Un fontanero autónomo conduce un camión de 6.000 kg de MMA cargado exclusivamente con calderas y herramientas propias que él mismo va a instalar en una obra, siendo la conducción menos del 30% de su jornada. ¿Necesita tarjeta CAP?",
            optionA = "No, está exento del CAP porque transporta material o equipos para uso en su trabajo cuando conducir no constituye su actividad principal.",
            optionB = "Sí, todo camión > 3.500 kg exige CAP sin ninguna excepción laboral.",
            optionC = "Solo necesita el permiso B.",
            correctOption = 0,
            explanation = "El RD 284/2021 (Directiva CAP) exime del CAP al transporte de material, equipos o maquinaria para uso del conductor en el ejercicio de su profesión siempre que conducir no sea su actividad principal.",
            isTrickQuestion = true,
            trickWarning = "¡Exención real del RD CAP! Fontaneros/electricistas/albañiles con material propio de su oficio si conducir no es su actividad principal."
        ),
        QuestionEntity(
            id = "q_26_16_4",
            lessonId = 16,
            statement = "¿Qué significa el código de peligro '33' duplicado en la mitad superior de un panel naranja ADR?",
            optionA = "Líquido muy inflamable (la duplicación de una cifra indica intensificación del peligro correspondiente: 3 = líquido inflamable -> 33 = muy inflamable).",
            optionB = "Gas tóxico radiactivo.",
            optionC = "Sólido inerte sin riesgo.",
            correctOption = 0,
            explanation = "En el código Kemler ADR: 2=gas, 3=líquido inflamable, 4=sólido inflamable, 5=comburente, 6=tóxico, 8=corrosivo. Repetir la cifra (ej. 33, 88) intensifica el peligro (ej. 33 = gasolina/muy inflamable).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_16_5",
            lessonId = 16,
            statement = "Además de la autorización ADR básica para transportar mercancías peligrosas en bultos, ¿qué necesitan los conductores que transportan mercancías peligrosas en vehículos cisterna?",
            optionA = "La autorización especial ADR básica más la ampliación específica para cisternas (y formación especializada para explosivos clase 1 o radiactivos clase 7 si procede).",
            optionB = "Basta con el curso de 35 horas del CAP continuo.",
            optionC = "No hace falta ningún curso para cisternas.",
            correctOption = 0,
            explanation = "El certificado ADR consta del curso básico común (bultos/granel) y especialidades independientes obligatorias para Cisternas, Explosivos (Clase 1) y Radiactivos (Clase 7), renovables cada 5 años.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_16_6",
            lessonId = 16,
            statement = "En un vehículo certificado bajo el convenio ATP (mercancías perecederas), ¿qué significan las siglas 'FRC' en su placa?",
            optionA = "Vehículo Frigorífico Reforzado de clase C (capaz de mantener temperaturas muy bajas hasta -20 °C con aislamiento reforzado).",
            optionB = "Freno de Rueda Central.",
            optionC = "Furgón Rápido Comercial.",
            correctOption = 0,
            explanation = "En códigos ATP: F = Frigorífico (con motor autónomo de frío), R = Reforzado (coeficiente K <= 0,40), C = Clase C (hasta -20 °C para ultracongelados).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_16_7",
            lessonId = 16,
            statement = "¿De cuántas preguntas consta el examen oficial para obtener la cualificación inicial del CAP de mercancías?",
            optionA = "100 preguntas tipo test (acierto +1 punto, fallo -0,5 puntos, mínimo 50 puntos para aprobar).",
            optionB = "20 preguntas con máximo 2 fallos.",
            optionC = "No existe examen para la cualificación inicial CAP.",
            correctOption = 0,
            explanation = "La cualificación inicial (tanto ordinaria 280 h como acelerada 140 h) culmina con examen oficial de 100 preguntas tipo test (+1 acierto, -0,5 error, aprobado con 50 puntos). La continua de 35 h NO tiene examen.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_16_8",
            lessonId = 16,
            statement = "¿Qué debe llevar obligatoriamente a bordo un camión que transporta mercancías peligrosas ADR además de la carta de porte específica?",
            optionA = "Las instrucciones escritas según el ADR en idioma que comprenda el conductor, equipo de extinción, calzos y equipo de protección individual (EPI) obligatorio.",
            optionB = "Únicamente el manual de instrucciones del equipo de radio.",
            optionC = "Solo el permiso B.",
            correctOption = 0,
            explanation = "Todo transporte ADR requiere Carta de Porte ADR, Instrucciones Escritas para caso de accidente (con medidas para la tripulación), chaleco, linterna antichispas, lavaojos y extintores según masa.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_16_9",
            lessonId = 16,
            statement = "Si un conductor dispone ya de permiso C y CAP de mercancías, y posteriormente desea conducir autobuses (permiso D) con CAP de viajeros, ¿debe repetir todo el curso inicial completo de 280/140 h?",
            optionA = "No, puede realizar una cualificación inicial 'puente' reducida (70 h ordinaria / 35 h acelerada) específica de viajeros, con su examen correspondiente.",
            optionB = "Sí, debe repetir exactamente las 280 horas íntegras.",
            optionC = "El CAP de mercancías sirve automáticamente para autobuses sin curso ni examen.",
            correctOption = 0,
            explanation = "Quienes ya poseen el CAP de mercancías acceden al CAP de viajeros (o viceversa) mediante curso puente reducido (35 h acelerado / 70 h ordinario) más examen específico.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_16_10",
            lessonId = 16,
            statement = "¿Puede el documento de control administrativo o carta de porte presentarse actualmente en soporte digital/electrónico durante una inspección en carretera en España?",
            optionA = "Sí, el documento de control administrativo electrónico (e-CMR / documento digital legible) es plenamente válido ante inspección en carretera.",
            optionB = "No, está prohibido el formato digital en transportes.",
            optionC = "Solo es válido si va sellado por correos.",
            correctOption = 0,
            explanation = "La normativa española y europea (Reglamento eFTI / ROTT) admite el documento de control y carta de porte en soporte electrónico verificable por los agentes en carretera.",
            isTrickQuestion = false
        ),

        // LECCIÓN 17 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_17_1",
            lessonId = 17,
            statement = "Desde el 1 de julio de 2026 (Paquete de Movilidad europeo), ¿qué vehículos comerciales ligeros están obligados a equipar tacógrafo inteligente de segunda generación (G2V2)?",
            optionA = "Los vehículos comerciales destinados al transporte internacional de mercancías o cabotaje cuya MMA sea superior a 2,5 toneladas y hasta 3,5 toneladas.",
            optionB = "Únicamente motocicletas de reparto urbano.",
            optionC = "Todos los turismos particulares de más de 5 años.",
            correctOption = 0,
            explanation = "Desde el 1 de julio de 2026 es obligatorio llevar tacógrafo inteligente G2V2 y cumplir los tiempos CE 561/2006 en furgonetas y vehículos de 2,5 a 3,5 toneladas que realicen transporte internacional por cuenta ajena o cabotaje.",
            isTrickQuestion = true,
            trickWarning = "¡Novedad clave de julio 2026! Vehículos de 2,5 a 3,5 t en transporte internacional/cabotaje ya llevan tacógrafo G2V2."
        ),
        QuestionEntity(
            id = "q_26_17_2",
            lessonId = 17,
            statement = "Con la ampliación de la regla de los 56 días a bordo, ¿cuántos días previos además del día en curso debe mostrar el conductor ante una inspección en carretera?",
            optionA = "El día en curso y los 56 días anteriores.",
            optionB = "El día en curso y los 28 días anteriores.",
            optionC = "Solo los últimos 7 días.",
            correctOption = 0,
            explanation = "Desde el 31 de diciembre de 2024 y vigente en todo 2026, el control en carretera exige acreditar la actividad del día en curso y de los 56 días anteriores (la descarga de tarjeta en empresa sigue siendo al menos cada 28 días).",
            isTrickQuestion = true,
            trickWarning = "¡No mezcles 56 con 28! En carretera enseñas 56 días atrás; en la empresa descargas la tarjeta cada 28 días."
        ),
        QuestionEntity(
            id = "q_26_17_3",
            lessonId = 17,
            statement = "En un tacógrafo inteligente de segunda generación (G2V2), ¿qué registra automáticamente sin necesidad de que el conductor pare en la frontera?",
            optionA = "El cruce de fronteras entre países mediante posicionamiento satelital GNSS, además de posiciones al inicio, fin, cada 3 horas de conducción y lugares de carga/descarga.",
            optionB = "La temperatura exacta de los alimentos perecederos.",
            optionC = "El peso exacto de cada paquete.",
            correctOption = 0,
            explanation = "El tacógrafo inteligente G2V2 detecta y graba automáticamente los cruces de frontera vía satélite (GNSS), las cargas/descargas indicadas y permite lectura remota DSRC por las autoridades en marcha.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_17_4",
            lessonId = 17,
            statement = "Un conductor está esperando en el muelle de un cliente durante 1 hora y sabe de antemano con certeza que tardarán exactamente esa hora en terminar de preparar su carga. ¿Qué pictograma debe seleccionar en el tacógrafo?",
            optionA = "Disponibilidad (cuadrado dividido por una línea diagonal).",
            optionB = "Conducción (volante).",
            optionC = "Descanso (cama).",
            correctOption = 0,
            explanation = "Se selecciona 'Disponibilidad' (cuadrado partido) cuando el conductor no está obligado a permanecer en su puesto de trabajo pero debe estar disponible para responder si se le llama, conociendo de antemano la duración previsible de la espera (o acompañando en equipo).",
            isTrickQuestion = true,
            trickWarning = "¡Diferencia fina! Si participas cargando -> Martillos (otros trabajos); si esperas con duración conocida de antemano -> Cuadrado partido (disponibilidad)."
        ),
        QuestionEntity(
            id = "q_26_17_5",
            lessonId = 17,
            statement = "Cuando en el tacógrafo digital aparece un signo de exclamación seguido de una palabra o icono, o cuando se produce un fallo del aparato tacógrafo en ruta, ¿en qué plazo máximo debe ser reparado en un taller autorizado?",
            optionA = "En un plazo máximo de 7 días (una semana) desde que se detectó la avería si no puede regresar antes a la base.",
            optionB = "Hasta la próxima revisión bianual de la ITV.",
            optionC = "En 90 días naturales.",
            correctOption = 0,
            explanation = "Si el tacógrafo se avería o funciona defectuosamente, la empresa debe repararlo en taller autorizado en cuanto lo permitan las circunstancias y, a más tardar, en el plazo de 7 días si el vehículo no puede volver a la sede en una semana.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_17_6",
            lessonId = 17,
            statement = "¿Qué datos debe hacer constar el conductor en el reverso del papel de impresión del tacógrafo si falla la tarjeta o el aparato?",
            optionA = "Sus actividades realizadas (tiempos de conducción, otros trabajos, disponibilidad y pausas/descansos), junto con su nombre y apellidos, número de permiso o tarjeta y su firma.",
            optionB = "Únicamente la matrícula del remolque.",
            optionC = "El precio del gasóleo repostado.",
            correctOption = 0,
            explanation = "Mientras dure la avería del tacógrafo o tarjeta, el conductor debe anotar manualmente las actividades en la cuadrícula del reverso del rollo térmico de impresión, identificándose y firmando.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_17_7",
            lessonId = 17,
            statement = "¿Qué información indica el pictograma del símbolo 'OUT' en la pantalla o tickets de un tacógrafo digital?",
            optionA = "Circulación fuera del ámbito de aplicación del Reglamento (por ejemplo, desplazamientos dentro de recintos privados cerrados, mantenimiento o trayectos exentos).",
            optionB = "Que el conductor ha agotado las 90 horas bisemanales.",
            optionC = "Que el camión está sin freno de estacionamiento.",
            correctOption = 0,
            explanation = "La función OUT ('Fuera de ámbito') se selecciona cuando el vehículo realiza operaciones exentas del Reglamento 561/2006 (ej. circulación en recinto privado o transporte exento).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_17_8",
            lessonId = 17,
            statement = "Un conductor cambia de empresa a mitad de mes. ¿Qué debe hacer con su tarjeta de conductor del tacógrafo digital?",
            optionA = "Llevársela consigo, porque la tarjeta de conductor es estrictamente personal e intransferible y pertenece al conductor (no a la empresa).",
            optionB = "Dejarla dentro del camión de la empresa anterior.",
            optionC = "Destruirla y esperar 6 meses.",
            correctOption = 0,
            explanation = "La tarjeta blanca de conductor es personal del chófer; la tarjeta amarilla de empresa es la que pertenece a la empresa transportista para bloquear/desbloquear sus datos.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_17_9",
            lessonId = 17,
            statement = "Si un conductor dispone ya del permiso B pero conduce un comercial ligero de 3.200 kg dedicado a transporte internacional desde julio de 2026, ¿puede solicitar tarjeta de conductor de tacógrafo?",
            optionA = "Sí, la normativa permite solicitar la tarjeta de conductor acreditando el permiso B en vigor cuando se vaya a conducir vehículos de 2,5 a 3,5 t obligados al tacógrafo en transporte internacional.",
            optionB = "No, las tarjetas de tacógrafo siguen reservadas únicamente al permiso C+E.",
            optionC = "Solo en vehículos eléctricos.",
            correctOption = 0,
            explanation = "Con la reforma normativa de 2026 para comerciales de 2,5 a 3,5 t en internacional/cabotaje, también los titulares de permiso B que desempeñen esa actividad obtienen su tarjeta de conductor.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_17_10",
            lessonId = 17,
            statement = "¿Cuántos rollos de papel de repuesto homologado para la impresora del tacógrafo digital es obligatorio llevar en el camión?",
            optionA = "Suficiente papel homologado de reserva a bordo para poder efectuar impresiones en cualquier momento ante un control o avería de tarjeta.",
            optionB = "Ninguno, si la tarjeta funciona bien.",
            optionC = "Sirve cualquier ticket de caja de supermercado.",
            correctOption = 0,
            explanation = "Es obligatorio llevar rollos de papel térmico homologado adecuados para la impresora del tacógrafo instalado y sustituirlos antes de que se agoten (la falta de papel conlleva sanción).",
            isTrickQuestion = false
        ),

        // LECCIÓN 18 EXTRA (6) -> total 20 (ya tenía 14)
        QuestionEntity(
            id = "q_26_18_1",
            lessonId = 18,
            statement = "En un ciclo semanal un conductor ha realizado ya 2 jornadas de 10 horas de conducción diaria y 3 descansos diarios reducidos de 9 horas. ¿Puede hacer una tercera jornada de 10 horas esa misma semana?",
            optionA = "No, el límite de conducción diaria de 9 horas solo puede ampliarse a 10 horas como máximo DOS veces por semana (de lunes a domingo).",
            optionB = "Sí, porque se puede ampliar hasta 3 veces igual que los descansos reducidos.",
            optionC = "Sí, mientras no supere 56 horas semanales.",
            correctOption = 0,
            explanation = "No confundir ambos límites: las ampliaciones de conducción a 10 horas son máximo 2 veces por semana; los descansos diarios reducidos a 9 h son máximo 3 veces entre dos descansos semanales.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa habitual de números! Conducción 10 h = máx. 2 veces; Descanso reducido 9 h = máx. 3 veces."
        ),
        QuestionEntity(
            id = "q_26_18_2",
            lessonId = 18,
            statement = "Un conductor inicia su conducción a las 06:00 h de la mañana. ¿En qué hora límite máxima debe haber completado su descanso diario (normal de 11 h o reducido de 9 h) si conduce en solitario?",
            optionA = "Antes de las 06:00 h del día siguiente (dentro del periodo de 24 horas desde el final del descanso anterior).",
            optionB = "Dentro de un periodo de 30 horas.",
            optionC = "Cuando complete 18 horas de conducción.",
            correctOption = 0,
            explanation = "Para un solo conductor el ciclo es de 24 horas: en 24 h deben caber jornada + descanso diario completo (ej. con 11 h de descanso normal, la amplitud máxima de jornada es 13 h; con 9 h reducido, máximo 15 h).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_18_3",
            lessonId = 18,
            statement = "En conducción en equipo (dos conductores), ¿de cuántas horas es el ciclo en el que ambos deben haber tomado un nuevo descanso diario, y de cuántas horas mínimo debe ser ese descanso?",
            optionA = "Dentro de cada periodo de 30 horas deben haber tomado un descanso diario de al menos 9 horas consecutivas.",
            optionB = "Dentro de cada periodo de 24 horas al menos 11 horas.",
            optionC = "Cada 48 horas al menos 6 horas.",
            correctOption = 0,
            explanation = "Cuando van 2 conductores a bordo (conducción en equipo; el 2º debe subir antes de 1 h del inicio), el ciclo se amplía de 24 a 30 horas y el descanso diario mínimo en el vehículo estacionado es de 9 horas consecutivas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_18_4",
            lessonId = 18,
            statement = "Si un conductor acompaña el camión a bordo de un transbordador (ferry) o tren y dispone de cabina/litera, ¿cuántas veces puede interrumpirse su descanso diario NORMAL (11 h) por embarque/desembarque?",
            optionA = "Como máximo dos interrupciones por otras actividades que no excedan de 1 hora en total (disponiendo de litera/cama/camarote).",
            optionB = "Nunca puede interrumpirse un descanso en ferry.",
            optionC = "Hasta cinco veces sin límite de tiempo.",
            correctOption = 0,
            explanation = "La regla del ferry/tren permite interrumpir un descanso diario normal (y también semanal reducido según Paquete de Movilidad) máximo 2 veces sin sumar más de 1 hora entre ambas interrupciones, teniendo acceso a litera/camarote.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_18_5",
            lessonId = 18,
            statement = "En dos semanas consecutivas cualesquiera, ¿qué combinación mínima de descansos semanales debe realizar un conductor de transporte nacional?",
            optionA = "Al menos dos descansos semanales normales (45 h + 45 h), O bien un descanso semanal normal (45 h) y un descanso semanal reducido de al menos 24 h (compensando el déficit).",
            optionB = "Dos descansos reducidos de 24 horas seguidos siempre en España.",
            optionC = "Un único descanso de 24 horas al mes.",
            correctOption = 0,
            explanation = "Con carácter general, en dos semanas consecutivas debe haber al menos dos descansos normales (45h) o uno normal (45h) y uno reducido (>= 24h), compensando la reducción antes del fin de la 3ª semana siguiente.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_18_6",
            lessonId = 18,
            statement = "¿Deben recuperarse posteriormente las 2 horas no descansadas cuando un conductor realiza un descanso diario REDUCIDO (de 9 horas en lugar de 11 horas)?",
            optionA = "No, los descansos diarios reducidos (máximo 3 entre semanales) NO tienen que compensarse después; solo se compensan los descansos semanales reducidos.",
            optionB = "Sí, deben sumarse al descanso del día siguiente.",
            optionC = "Sí, antes de terminar la semana.",
            correctOption = 0,
            explanation = "Es fundamental no confundir ambos: el descanso DIARIO reducido (9 h) no se recupera; el descanso SEMANAL reducido (< 45 h, mín. 24 h) SÍ debe compensarse en bloque antes del fin de la 3ª semana siguiente.",
            isTrickQuestion = true,
            trickWarning = "¡Diferencia clave! Descanso DIARIO reducido (9 h) NO se compensa; descanso SEMANAL reducido (24 h) SÍ se compensa."
        ),

        // LECCIÓN 19 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_19_1",
            lessonId = 19,
            statement = "¿Qué sanción administrativa general conlleva circular con un camión > 3.500 kg arrojando una tasa de 0,18 mg/l en aire espirado (hasta el doble del máximo de 0,15 mg/l)?",
            optionA = "Multa de 500 euros y pérdida de 4 puntos del permiso de conducir (pasando a 1.000 € y 6 puntos si supera el doble, > 0,30 mg/l en aire, o es reincidente).",
            optionB = "Únicamente 100 euros sin pérdida de puntos.",
            optionC = "Pérdida de 2 puntos.",
            correctOption = 0,
            explanation = "Para profesionales > 3.500 kg (límite 0,15 mg/l): entre > 0,15 y 0,30 mg/l supone 500 € y 4 puntos; superar 0,30 mg/l (el doble) o reincidir supone 1.000 € y 6 puntos (y > 0,60 mg/l es delito penal).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_19_2",
            lessonId = 19,
            statement = "Un conductor de camión de 16 toneladas arroja 0,65 mg/l en aire espirado en un control. ¿Qué consecuencia jurídica acarrea?",
            optionA = "Constituye un DELITO contra la seguridad vial castigado con penas de prisión o multa/trabajos y privación del derecho a conducir de 1 a 4 años.",
            optionB = "Solo una multa administrativa leve de 200 euros.",
            optionC = "Se le deja continuar tras beber café durante 30 minutos.",
            correctOption = 0,
            explanation = "Superar 0,60 mg/l en aire espirado (1,20 g/l en sangre) —o conducir bajo influencia clara— es delito tipificado en el art. 379 del Código Penal.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_19_3",
            lessonId = 19,
            statement = "¿Qué ocurre si un conductor de camión se niega sin causa justificada a realizar las pruebas de alcoholemia o detección de drogas requeridas por los agentes?",
            optionA = "Incurre en un delito de desobediencia contra la seguridad vial (penado por el Código Penal con prisión de 6 meses a 1 año y retirada del permiso de 1 a 4 años), además de la inmovilización del camión.",
            optionB = "Tiene derecho a negarse pagando solo 100 euros.",
            optionC = "No tiene consecuencias si firma un papel.",
            correctOption = 0,
            explanation = "La negativa a someterse a las pruebas legalmente establecidas de alcohol o drogas es delito (art. 383 CP) y conlleva inmovilización inmediata del camión.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_19_4",
            lessonId = 19,
            statement = "¿Cuál es el efecto real del café, las bebidas energéticas o tomar aire fresco sobre la tasa de alcoholemia en sangre?",
            optionA = "Ninguno: NO reducen el nivel de alcohol en sangre ni aceleran su eliminación (el cuerpo solo metaboliza unos 0,10–0,15 g/l por hora, y pueden dar una falsa sensación de seguridad).",
            optionB = "Bajan la tasa a la mitad en 20 minutos.",
            optionC = "Anulan los efectos del alcohol si se come un bocadillo después.",
            correctOption = 0,
            explanation = "Solo el tiempo permite al hígado eliminar el alcohol lentamente; café, duchas frías o chicles no reducen ni un ápice la tasa en aire espirado.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_19_5",
            lessonId = 19,
            statement = "¿Cómo afecta la velocidad al campo visual útil del conductor (efecto túnel)?",
            optionA = "A medida que aumenta la velocidad se estrecha drásticamente el ángulo de visión periférica ('visión en túnel'), dificultando percibir peligros laterales en incorporaciones o glorietas.",
            optionB = "Cuanto más rápido va el camión, más amplio es el ángulo visual.",
            optionC = "No varía entre 30 km/h y 90 km/h.",
            correctOption = 0,
            explanation = "A 90 km/h el campo visual periférico se reduce notablemente respecto a 40 km/h, exigiendo anticipar la mirada más lejos y mover la vista hacia espejos e intersecciones.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_19_6",
            lessonId = 19,
            statement = "¿En qué horario del día y en qué tramo de conducción es más frecuente la aparición de somnolencia peligrosa y microsueños?",
            optionA = "De madrugada (entre las 03:00 y las 06:00 h) y a primera hora de la tarde tras la comida (14:00–16:00 h), sobre todo en autovías monótonas.",
            optionB = "A las 10:00 de la mañana tras haber dormido 8 horas.",
            optionC = "Solo en carreteras con muchas curvas cerradas.",
            correctOption = 0,
            explanation = "Los ritmos circadianos producen dos picos de sueño crítico: madrugada (3-6 h) y sobremesa (14-16 h). Ante los primeros bostezos o pesadez de párpados hay que parar a descansar.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_19_7",
            lessonId = 19,
            statement = "Un conductor profesional toma un antihistamínico o relajante muscular para la alergia o dolor de espalda. ¿Qué debe verificar siempre antes de coger el camión?",
            optionA = "Si el envase lleva el pictograma de advertencia de conducción (triángulo rojo con un coche) y consultar el prospecto o al médico/farmacéutico sobre somnolencia y reflejos.",
            optionB = "Tomar dosis doble para terminar antes el tratamiento.",
            optionC = "Ningún medicamento vendido en farmacia afecta a la conducción.",
            correctOption = 0,
            explanation = "Muchos fármacos (ansiolíticos, relajantes musculares, antihistamínicos de 1ª generación, opioides) producen somnolencia o visión borrosa equivalentes al alcohol al volante.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_19_8",
            lessonId = 19,
            statement = "¿Cuántos puntos del permiso de conducir conlleva utilizar manualmente el teléfono móvil sujetándolo con la mano mientras se conduce un camión?",
            optionA = "Pérdida de 6 puntos del permiso (y 200 euros de multa).",
            optionB = "Pérdida de 2 puntos únicamente.",
            optionC = "No resta puntos si el camión va a menos de 50 km/h.",
            correctOption = 0,
            explanation = "Desde la reforma de la Ley de Tráfico, sujetar con la mano el teléfono móvil o manipular navegadores en marcha conlleva 6 puntos (y 3 puntos si está en soporte manipulándolo manualmente).",
            isTrickQuestion = true,
            trickWarning = "¡6 puntos por llevar el móvil en la mano aunque vayas en retención o semáforo!"
        ),
        QuestionEntity(
            id = "q_26_19_9",
            lessonId = 19,
            statement = "Al salir de un túnel o cruzar un viaducto elevado en un día de fuerte viento lateral de izquierda a derecha, ¿hacia dónde debe anticipar el control del volante si el camión recibe la ráfaga brusca?",
            optionA = "Sujetar firme el volante corrigiendo suavemente hacia el lado desde el que sopla el viento (contra el viento), evitando volantazos bruscos y reduciendo velocidad.",
            optionB = "Soltar el volante para que el camión encuentre su trazada solo.",
            optionC = "Pisar el freno a fondo en mitad del viaducto.",
            correctOption = 0,
            explanation = "Al acabar el efecto pantalla del túnel o de otro tráiler, la ráfaga empuja lateralmente la caja; hay que sujetar con firmeza y contrarrestar suavemente hacia el lado de donde viene el viento.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_19_10",
            lessonId = 19,
            statement = "En la cabina de un camión, ¿cuál es el impacto de mantener una temperatura excesivamente alta (> 25 °C) en invierno con la calefacción puesta?",
            optionA = "Favorece la aparición temprana de fatiga, pesadez de cabeza y somnolencia; conviene mantenerla en torno a 20–22 °C y renovar el aire periódicamente.",
            optionB = "Aumenta los reflejos un 30%.",
            optionC = "Reduce el consumo de AdBlue.",
            correctOption = 0,
            explanation = "El calor excesivo y el aire viciado en cabina reducen la atención y precipitan la somnolencia al volante.",
            isTrickQuestion = false
        ),

        // LECCIÓN 20 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_20_1",
            lessonId = 20,
            statement = "¿Qué elemento del sistema neumático limita que la presión generada por el compresor supere el valor máximo de trabajo (por ejemplo, 8–10 bares)?",
            optionA = "La válvula reguladora de presión (o válvula de descarga), que desvía el caudal del compresor al alcanzar la presión de corte.",
            optionB = "El filtro de combustible.",
            optionC = "El pedal del acelerador.",
            correctOption = 0,
            explanation = "El compresor gira solidario al motor continuamente; la válvula reguladora de presión mantiene la presión del circuito en el rango óptimo (normalmente 8–10/12 bar) descargando el exceso a la atmósfera.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_20_2",
            lessonId = 20,
            statement = "Un camión permanece parado varios días y pierde parte de la presión en los calderines. Al arrancar el motor, ¿qué ocurre si el conductor intenta salir inmediatamente sin esperar a que suba la presión?",
            optionA = "Los frenos de estacionamiento de muelles acumuladores no se desbloquearán (y el testigo de baja presión sonará), impidiendo mover con seguridad el camión hasta alcanzar la presión de trabajo.",
            optionB = "El camión frena mejor sin presión en los calderines.",
            optionC = "El compresor se rompe instantáneamente.",
            correctOption = 0,
            explanation = "Se necesita presión de aire suficiente para vencer los muelles del freno de emergencia/estacionamiento y recargar los circuitos de servicio antes de iniciar la marcha.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_20_3",
            lessonId = 20,
            statement = "¿Qué es el ralentizador eléctrico (freno eléctrico de Foucault / Telma) montado en la transmisión de algunos camiones?",
            optionA = "Un freno auxiliar sin fricción mecánica que frena el árbol de transmisión mediante campos electromagnéticos generados por corrientes parásitas, sin desgaste de zapatas ni pastillas.",
            optionB = "Un sistema que apaga las luces traseras.",
            optionC = "Un motor de arranque auxiliar.",
            correctOption = 0,
            explanation = "El ralentizador eléctrico crea un campo magnético que frena la transmisión transformando energía cinética en calor disipado por aletas, funcionando en varios puntos escalonados con mando manual o integrado.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_20_4",
            lessonId = 20,
            statement = "¿Por qué los sistemas ralentizadores (retarder hidráulico y freno eléctrico) pierden eficacia cuando se desciende una pendiente muy larga o cuando el camión va casi parado?",
            optionA = "Porque su fuerza de retención depende del giro rápido de la transmisión (a baja velocidad apenas retienen) y el aceite/bobinas pueden calentarse si se exige potencia máxima continua sin marchas cortas.",
            optionB = "Porque solo funcionan con el motor apagado.",
            optionC = "Porque consumen el aire de las ruedas.",
            correctOption = 0,
            explanation = "Tanto el retarder hidráulico como el eléctrico requieren velocidad de giro para generar par frenante; por eso nunca sustituyen al freno de servicio para detener el camión a 0 km/h.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_20_5",
            lessonId = 20,
            statement = "Sobre suelo helado o con nieve muy deslizante, ¿conviene activar el retarder o ralentizador al máximo de golpe?",
            optionA = "No, en calzadas muy deslizantes un par de retención brusco sobre el eje motriz puede bloquear o hacer patinar las ruedas traseras provocando derrape o efecto tijera.",
            optionB = "Sí, ponerlo inmediatamente al máximo punto.",
            optionC = "Es obligatorio bloquear las ruedas traseras en hielo.",
            correctOption = 0,
            explanation = "Aunque los vehículos modernos desconectan el retarder cuando interviene el ABS/EBS, sobre hielo o nieve conviene desactivar o usar muy suavemente los ralentizadores para evitar pérdida de tracción trasera.",
            isTrickQuestion = true,
            trickWarning = "¡Precaución invernal! Sobre nieve o hielo el retarder al máximo puede hacer patinar el eje motor."
        ),
        QuestionEntity(
            id = "q_26_20_6",
            lessonId = 20,
            statement = "¿Qué función cumple el sistema BAS o asistente de frenada de emergencia en camiones actuales?",
            optionA = "Detecta cuando el conductor pisa rápidamente el pedal ante un imprevisto (aunque no aplique toda la fuerza) y eleva instantáneamente la presión de frenado al máximo.",
            optionB = "Desactiva los frenos delanteros en lluvia.",
            optionC = "Activa los limpiaparabrisas únicamente.",
            correctOption = 0,
            explanation = "Muchos conductores reaccionan rápido pero no pisan a fondo el freno en emergencias; el BAS aplica toda la fuerza de frenado neumática posible mientras trabaja junto al ABS/EBS.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_20_7",
            lessonId = 20,
            statement = "¿Qué ventaja principal ofrecen los frenos de disco frente a los antiguos frenos de tambor en camiones modernos?",
            optionA = "Mejor disipación del calor (menor tendencia al efecto fading), menor peso no suspendido y respuesta más lineal y fácil inspección del desgaste.",
            optionB = "No se calientan nunca ni gastan pastillas.",
            optionC = "Funcionan sin aire comprimido.",
            correctOption = 0,
            explanation = "Los discos ventilados evacuan mejor el calor que los tambores cerrados, resistiendo más antes de sufrir fading (aunque también pueden sobrecalentarse si se abusa del pedal en bajadas).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_20_8",
            lessonId = 20,
            statement = "¿Cuándo debe revisarse o cambiarse el cartucho granuloso del secador de aire en un camión?",
            optionA = "Según el intervalo indicado por el fabricante (generalmente anual o antes de invierno) y de inmediato si aparece humedad/agua al purgar los calderines.",
            optionB = "Nunca se sustituye durante la vida del camión.",
            optionC = "Cada semana.",
            correctOption = 0,
            explanation = "Si aparece agua en los calderines pese a tener secador, significa que el cartucho desecante está saturado y debe cambiarse antes de que el hielo en invierno bloquee las válvulas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_20_9",
            lessonId = 20,
            statement = "En un camión con frenos neumáticos que arrastra un remolque con freno de aire comprimido, ¿para qué sirven las dos cabezas de acoplamiento (amarilla y roja)?",
            optionA = "La roja suministra alimentación continua de aire a los calderines del remolque (y dispara el frenado automático si se rompe); la amarilla transmite la señal de mando al pisar el freno de servicio.",
            optionB = "Una lleva gasoil y la otra agua.",
            optionC = "Ambas son exclusivamente cables de iluminación eléctrica.",
            correctOption = 0,
            explanation = "Código internacional: Roja = tubería de alimentación (si se desconecta/corta, el remolque frena de emergencia); Amarilla = tubería de mando/servicio modulada.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_20_10",
            lessonId = 20,
            statement = "¿Por qué es desaconsejable realizar 'frenadas continuas suaves' durante todo un descenso largo de montaña con el pedal de freno?",
            optionA = "Porque el roce constante sin dejar enfriar dispara la temperatura de discos y pastillas provocando efecto fading; es mejor bajar en marcha corta con ralentizador y dar frenadas breves y firmes si hiciera falta.",
            optionB = "Porque gasta más batería del alternador.",
            optionC = "Porque se enciende la baliza V-16.",
            correctOption = 0,
            explanation = "Mantener ligeramente pisado el freno todo el puerto calienta continuamente los elementos de fricción hasta cristalizarlos o hacerlos perder eficacia por completo.",
            isTrickQuestion = false
        ),

        // LECCIÓN 21 EXTRA (9) -> total 20 (ya tenía 11)
        QuestionEntity(
            id = "q_26_21_1",
            lessonId = 21,
            statement = "Si por error humano se introduce AdBlue dentro del depósito de combustible gasóleo de un camión, ¿qué debe hacer el conductor?",
            optionA = "NO arrancar el motor bajo ningún concepto (ni dar al contacto para que la bomba no lo envíe a los inyectores) y avisar a asistencia para vaciar y limpiar el depósito.",
            optionB = "Arrancar el motor rápido para que se queme junto con el gasóleo.",
            optionC = "Llenar el resto con aceite de motor.",
            correctOption = 0,
            explanation = "El AdBlue es altamente corrosivo para bombas de alta presión e inyectores diésel; arrancar el motor tras repostar AdBlue en el gasóleo provoca averías gravísimas en todo el sistema de inyección.",
            isTrickQuestion = true,
            trickWarning = "¡Error fatal de repostaje! Si echas AdBlue en el gasóleo, NO des al contacto ni arranques."
        ),
        QuestionEntity(
            id = "q_26_21_2",
            lessonId = 21,
            statement = "¿Qué significa la inscripción '315/80 R 22.5 156/150 L' grabada en el flanco de un neumático de camión?",
            optionA = "Anchura 315 mm, perfil/serie 80%, construcción Radial (R), llanta 22,5 pulgadas, índice de carga (156 simple / 150 gemela) y código de velocidad L (120 km/h).",
            optionB = "Presión 315 bares y fabricación el día 80.",
            optionC = "Que solo sirve para eje delantero hasta 80 km.",
            correctOption = 0,
            explanation = "En el flanco vienen las cotas (315/80 R 22.5), el índice de capacidad de carga en rueda sencilla (156) o montaje gemelo (150), y el símbolo de velocidad máxima soportada (ej. L = 120 km/h, K = 110 km/h).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_21_3",
            lessonId = 21,
            statement = "¿Qué ocurre si circula con un neumático de camión con presión INFERIOR a la recomendada por el fabricante (subinflado)?",
            optionA = "Se desgasta prematuramente por los hombros o bordes exteriores, aumenta la resistencia a la rodadura (más consumo de combustible), se calienta en exceso y crece el riesgo de reventón.",
            optionB = "Se desgasta solo por el centro.",
            optionC = "Consume menos gasoil en autopista.",
            correctOption = 0,
            explanation = "Poca presión flexiona demasiado los flancos del neumático, dispara su temperatura interna, desgasta ambos hombros laterales y aumenta el consumo.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_21_4",
            lessonId = 21,
            statement = "Un camión sufre un reventón de un neumático trasero del eje gemelo mientras circula en autopista. En comparación con el reventón delantero, ¿qué nota el conductor y cómo actúa?",
            optionA = "Se nota sacudida/ruido trasero y pérdida de tracción o deriva lateral; debe sujetar firme el volante, no frenar bruscamente y detenerse suavemente en lugar seguro fuera de la calzada.",
            optionB = "El camión da una vuelta de campana instantánea inevitable.",
            optionC = "Puede seguir circulando otros 500 km porque lleva otra rueda al lado.",
            correctOption = 0,
            explanation = "Aunque en montaje gemelo la rueda compañera evita una caída brusca inmediata de la carrocería, circular con una rueda reventada sobrecarga la gemela contigua con riesgo grave de incendio o segundo reventón; hay que parar con suavidad y sustituirla.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_21_5",
            lessonId = 21,
            statement = "Al revisar dos ruedas gemelas traseras durante la inspección diaria, ¿por qué es tan peligroso encontrar una piedra encajada entre ambos neumáticos?",
            optionA = "Porque con la velocidad puede salir despedida hacia atrás como un proyectil peligroso o dañar gravemente los flancos internos de las cubiertas provocando un reventón.",
            optionB = "Solo produce un ligero ruido molesto.",
            optionC = "Mejora el agarre sobre barro.",
            correctOption = 0,
            explanation = "Siempre hay que retirar las piedras atrapadas entre ruedas gemelas antes de salir a carretera porque dañan los flancos internos y pueden salir proyectadas contra parabrisas de vehículos posteriores.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_21_6",
            lessonId = 21,
            statement = "¿Qué función cumple el filtro de partículas diésel (DPF / FAP) en el escape de los camiones actuales?",
            optionA = "Retener y quemar periódicamente mediante regeneración el hollín y partículas sólidas contaminantes generadas en la combustión del diésel.",
            optionB = "Inyectar urea AdBlue en el cárter del motor.",
            optionC = "Filtrar el aire del habitáculo de la cabina.",
            correctOption = 0,
            explanation = "El DPF retiene las partículas sólidas (PM) mientras el catalizador SCR con AdBlue neutraliza los óxidos de nitrógeno (NOx).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_21_7",
            lessonId = 21,
            statement = "¿De qué depende que una rueda recién apretada en taller o en carretera no se afloje tras rodar los primeros kilómetros?",
            optionA = "De reapretar las tuercas de la rueda con llave dinamométrica al par especificado tras recorrer aproximadamente 50–100 km (o el plazo indicado por el fabricante).",
            optionB = "De engrasar los espárragos con grasa abundante.",
            optionC = "No es necesario revisar nunca el apriete tras cambiar una rueda.",
            correctOption = 0,
            explanation = "Tras sustituir una rueda pesada de camión, el asentamiento de llanta y buje exige comprobar y reapretar las tuercas tras los primeros 50–100 km (los capuchones indicadores de giro en tuercas ayudan a detectarlo visualmente).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_21_8",
            lessonId = 21,
            statement = "¿Por qué NO debe desinflarse un neumático de camión si al medirlo justo después de un viaje largo marca 0,5 bares más de lo nominal?",
            optionA = "Porque el aire se dilata al calentarse rodando; si lo desinflas en caliente, cuando se enfríe quedará peligrosamente subinflado.",
            optionB = "Porque las válvulas se rompen al pulsarlas en caliente.",
            optionC = "Sí debe desinflarse siempre hasta el valor en frío.",
            correctOption = 0,
            explanation = "El aumento de presión en caliente es totalmente normal por temperatura; la presión se ajusta únicamente con la rueda en frío.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa habitual! Nunca saques aire de una rueda caliente porque marque unas décimas más."
        ),
        QuestionEntity(
            id = "q_26_21_9",
            lessonId = 21,
            statement = "¿Qué precauciones hay que tomar al comprobar el nivel de líquido refrigerante en el vaso de expansión cuando el motor del camión está muy caliente?",
            optionA = "No abrir nunca el tapón del vaso de expansión bruscamente en caliente por riesgo grave de quemaduras por vapor a presión; comprobar en frío entre las marcas MIN y MAX.",
            optionB = "Abrir el tapón de golpe y rellenar con agua helada.",
            optionC = "Comprobarlo solo con el motor a 2.500 rpm.",
            correctOption = 0,
            explanation = "El circuito de refrigeración trabaja presurizado a alta temperatura; abrirlo en caliente proyecta líquido hirviendo. Además, echar agua fría de golpe sobre bloque caliente puede fisurarlo.",
            isTrickQuestion = false
        ),

        // LECCIÓN 22 EXTRA (10) -> total 20
        QuestionEntity(
            id = "q_26_22_1",
            lessonId = 22,
            statement = "Según el Real Decreto 518/2026 (en vigor en octubre de 2026), ¿están exentos de usar el cinturón de seguridad los conductores de reparto de mercancías cuando realizan sucesivas operaciones de carga y descarga a corta distancia en poblado?",
            optionA = "No; el RD 518/2026 suprimió esa antigua exención, siendo obligatorio abrocharse el cinturón de seguridad en todo momento también en reparto urbano.",
            optionB = "Sí, siguen exentos si no superan 40 km/h en ciudad.",
            optionC = "Sí, si la furgoneta o camión pesa más de 3.500 kg.",
            correctOption = 0,
            explanation = "El RD 518/2026 eliminó las exenciones históricas de uso del cinturón de seguridad para distribuidores/repartidores de mercancías en carga y descarga urbana, taxistas y profesores de autoescuela.",
            isTrickQuestion = true,
            trickWarning = "¡Actualización legal clave RD 518/2026! Ya NO existe exención de cinturón para repartidores en ciudad."
        ),
        QuestionEntity(
            id = "q_26_22_2",
            lessonId = 22,
            statement = "Desde el 1 de enero de 2026 en España, ¿qué dispositivo sustituye obligatoriamente a los antiguos triángulos de preseñalización de peligro cuando un camión queda inmovilizado por avería?",
            optionA = "La baliza luminosa V-16 conectada y homologada por la DGT (DGT 3.0), colocada en el punto más alto posible del vehículo sin tener que bajar a caminar por la calzada.",
            optionB = "Dos triángulos reflectantes a 50 metros delante y detrás obligatoriamente.",
            optionC = "Un cono naranja en el arcén.",
            correctOption = 0,
            explanation = "Desde el 1 de enero de 2026 la señal V-16 conectada (con geolocalización a DGT 3.0) es el único medio legal obligatorio de preseñalización de peligro en España, sustituyendo definitivamente a los triángulos.",
            isTrickQuestion = true,
            trickWarning = "¡Vigente desde 01/01/2026! La baliza V-16 conectada sustituye por completo a los triángulos en España."
        ),
        QuestionEntity(
            id = "q_26_22_3",
            lessonId = 22,
            statement = "Un conductor de camión de 12 toneladas sale a comprobar una avería en el arcén de una autovía sin haberse puesto el chaleco reflectante obligatorio. ¿Qué sanción conlleva en España?",
            optionA = "Infracción grave sancionada con multa de 200 euros y pérdida de 4 puntos del permiso de conducir.",
            optionB = "Solo una multa de 80 euros sin puntos.",
            optionC = "No es sancionable si lleva encendida la baliza V-16.",
            correctOption = 0,
            explanation = "Transitar o permanecer en la calzada o arcén de una vía interurbana sin chaleco reflectante de alta visibilidad conlleva 200 € de multa y retirada de 4 puntos (y debe ponerse ANTES de bajarse de la cabina).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_22_4",
            lessonId = 22,
            statement = "En la conducción eficiente de un camión moderno equipado con cambio automatizado o manual, ¿cómo conviene arrancar el motor y comenzar a rodar por la mañana?",
            optionA = "Arrancar sin pisar el acelerador, esperar unos instantes a que cargue la presión de aire/aceite e iniciar la marcha suavemente sin acelerones en vacío.",
            optionB = "Acelerar a fondo en punto muerto durante 5 minutos para calentar el motor.",
            optionC = "Salir siempre en 4ª velocidad desde parado.",
            correctOption = 0,
            explanation = "Calentar el motor acelerando en parado desperdicia combustible y desgasta componentes; basta esperar brevemente a que haya presión de aceite/calderines y empezar a rodar con suavidad en la zona verde.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_22_5",
            lessonId = 22,
            statement = "¿Qué es el 'par motor máximo' y por qué coincide con la zona verde del cuentarrevoluciones en la conducción eficiente?",
            optionA = "Es el rango de revoluciones en el que el motor entrega mayor fuerza de empuje con el menor consumo específico de combustible por kilovatio generado.",
            optionB = "Es la velocidad máxima absoluta a la que corta la inyección a 5.000 rpm.",
            optionC = "Indica que falta aceite en el cárter.",
            correctOption = 0,
            explanation = "Mantener el motor en la franja de par óptimo (zona verde, normalmente aprox. 1.000–1.500 rpm en camiones pesados modernos) maximiza la eficiencia energética y reduce emisiones y ruido.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_22_6",
            lessonId = 22,
            statement = "Un camión de 16 toneladas transporta mercancía general y llega el primero al lugar de un accidente de tráfico en carretera convencional. Según el protocolo PAS, ¿cuál es la PRIMERA acción que debe realizar?",
            optionA = "PROTEGER la escena: estacionar el camión en lugar seguro sin obstruir la llegada de ambulancias, luces de emergencia, ponerse el chaleco antes de bajar, colocar V-16 y apagar motores de vehículos accidentados si es seguro.",
            optionB = "Sacar inmediatamente del coche a todos los heridos aunque no haya fuego.",
            optionC = "Grabar un vídeo con el teléfono antes de llamar al 112.",
            correctOption = 0,
            explanation = "En el protocolo P-A-S (Proteger, Avisar, Socorrer), protegerse uno mismo y señalizar el accidente es siempre el primer paso para evitar nuevos atropellos o colisiones en cadena.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_22_7",
            lessonId = 22,
            statement = "Al llamar al 112 (fase AVISAR del protocolo PAS) ante un accidente en el que está implicado un camión con paneles naranjas ADR, ¿qué dato específico es vital transmitir?",
            optionA = "Los números que figuran en el panel naranja ADR (código de peligro superior y número ONU inferior) o la clase de mercancía peligrosa, junto con ubicación exacta y número/estado de heridos.",
            optionB = "Solo el color de la cabina del camión.",
            optionC = "No colgar hasta contar la carga exacta de palés.",
            correctOption = 0,
            explanation = "Informar del número de peligro y número ONU del panel naranja ADR permite a bomberos y sanitarios acudir con los equipos de protección y agentes extintores adecuados (ej. si lleva 'X', no usar agua).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_22_8",
            lessonId = 22,
            statement = "¿En qué proporción reduce el consumo de combustible realizar una conducción eficiente (zona verde, marchas largas, anticipación e inercia) y llevar las presiones correctas?",
            optionA = "Puede ahorrar entre un 10% y un 15% de combustible (además de reducir desgaste de frenos, embrague y emisiones de CO2).",
            optionB = "No ahorra absolutamente nada en camiones de más de 10 toneladas.",
            optionC = "Aumenta el consumo un 20%.",
            correctOption = 0,
            explanation = "En transporte pesado el combustible supone uno de los mayores costes; anticipar, rodar por inercia con marcha metida y trabajar en zona verde logra ahorros reales del 10–15% y menos accidentes.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_22_9",
            lessonId = 22,
            statement = "En un accidente con un herido consciente en el suelo que respira con normalidad y tiene mucho frío, ¿qué debe hacerse en la fase SOCORRER?",
            optionA = "Mantenerle inmóvil sin darle bebidas ni alimentos, tranquilizarle, aflojar prendas que opriman cuello/pecho y taparle ligeramente con una manta térmica o prenda para evitar pérdida de calor hasta que llegue el 112.",
            optionB = "Darle agua azucarada y sentarle apoyado en la rueda.",
            optionC = "Quitarle los zapatos y obligarle a caminar.",
            correctOption = 0,
            explanation = "A los heridos de accidente NUNCA se les da de comer, beber ni medicamentos, ni se les mueve salvo peligro vital inminente; se les abriga suavemente y acompaña vigilando su respiración y consciencia.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_26_22_10",
            lessonId = 22,
            statement = "¿Qué precaución clave debe recordar respecto al extintor obligatorio de su camión antes de iniciar cualquier viaje?",
            optionA = "Comprobar que el precinto está intacto, el manómetro marca presión en la zona verde, tiene vigente la revisión/retimbrado anual y está sujeto en un soporte de fácil y rápido acceso.",
            optionB = "Guardarlo bajo llave dentro de la caja trasera detrás de los palés.",
            optionC = "Los extintores de polvo nunca caducan ni necesitan revisión.",
            correctOption = 0,
            explanation = "Un extintor caducado, sin presión o bloqueado debajo de la carga es inútil ante un fuego que avanza en segundos y motivo de sanción en carretera o ITV.",
            isTrickQuestion = false
        )
    )
}
