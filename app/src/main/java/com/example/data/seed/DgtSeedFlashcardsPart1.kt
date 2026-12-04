package com.example.data.seed

import com.example.data.model.FlashcardEntity

object DgtSeedFlashcardsPart1 {

    fun flashcards(): List<FlashcardEntity> = listOf(
        // Lección 1: El Permiso C, C1 y Requisitos
        FlashcardEntity(
            id = "fc_1_1",
            lessonId = 1,
            title = "Alcance del Permiso C",
            frontQuestion = "¿Qué vehículos y remolques autoriza a conducir el permiso de la clase C?",
            backAnswer = "Automóviles distintos de D1/D cuya MMA exceda de 3.500 kg, diseñados para no más de 8 pasajeros además del conductor (9 plazas totales). Pueden arrastrar un remolque ligero (MMA <= 750 kg).",
            mnemonicTip = "Ojo: hasta 8 pasajeros + conductor = 9 plazas en total, y remolque solo hasta 750 kg.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_1_2",
            lessonId = 1,
            title = "Edad mínima para el Permiso C",
            frontQuestion = "¿Cuál es la edad mínima para obtener el permiso C?",
            backAnswer = "21 años con carácter general. Se puede obtener a los 18 años si el titular posee el Certificado de Aptitud Profesional (CAP) en cualificación inicial ordinaria (280 h).",
            mnemonicTip = "21 normal, 18 con CAP ordinario (NO con CAP acelerado de 140 h).",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_1_3",
            lessonId = 1,
            title = "Renovación del Permiso C",
            frontQuestion = "¿Cada cuánto tiempo se renueva el permiso de conducir de la clase C?",
            backAnswer = "Cada 5 años mientras el titular no cumpla los 65 años de edad, y cada 3 años a partir de los 65 años.",
            mnemonicTip = "Profesionales: 5 años (<65) y 3 años (>=65). ¡Nunca 10 años como el B!",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_1_4",
            lessonId = 1,
            title = "Permiso C1 vs. Permiso C",
            frontQuestion = "¿Qué diferencia el permiso C1 del permiso C?",
            backAnswer = "El C1 está limitado a camiones con MMA superior a 3.500 kg y hasta 7.500 kg (edad mínima 18 años). El permiso C no tiene límite superior de 7.500 kg.",
            mnemonicTip = "C1 = tope 7.500 kg | C = sin límite de masa superior (y obtener el C concede el C1).",
            isTrapFocus = false
        ),

        // Lección 2: Definiciones y Tipos de Vehículos
        FlashcardEntity(
            id = "fc_2_1",
            lessonId = 2,
            title = "Camión vs. Furgón",
            frontQuestion = "¿Qué diferencia legal existe entre un Camión y un Furgón?",
            backAnswer = "El Camión tiene la cabina NO integrada en el resto de la carrocería. El Furgón tiene la cabina integrada en la carrocería (máximo 9 plazas en ambos casos).",
            mnemonicTip = "Cabina separada = Camión | Cabina integrada = Furgón.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_2_2",
            lessonId = 2,
            title = "Tara vs. Masa en Orden de Marcha",
            frontQuestion = "¿Qué diferencia hay entre la Tara y la Masa en Orden de Marcha (MOM)?",
            backAnswer = "La Tara es la masa del vehículo en vacío sin combustible ni conductor. La Masa en Orden de Marcha incluye además al conductor (75 kg) y los depósitos llenos al menos al 90%.",
            mnemonicTip = "Truco: MOM = vehículo listo para 'Marchar' (con conductor + combustible).",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_2_3",
            lessonId = 2,
            title = "MMA vs. MMTA vs. Masa en Carga",
            frontQuestion = "¿Qué diferencia hay entre MMTA, MMA y Masa en Carga?",
            backAnswer = "MMTA es el límite técnico del fabricante. MMA es el límite legal administrativo (nunca > MMTA). Masa en Carga es el peso efectivo real en un momento dado.",
            mnemonicTip = "MMTA (fábrica) >= MMA (ley) >= Masa en Carga (báscula).",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_2_4",
            lessonId = 2,
            title = "Tractocamión, Articulado y Tren",
            frontQuestion = "¿Qué es un vehículo articulado frente a un tren de carretera?",
            backAnswer = "Vehículo articulado (tráiler): tractocamión + semirremolque. Tren de carretera: automóvil (camión rígido) + remolque enganchado.",
            mnemonicTip = "Tractocamión + semirremolque = Articulado | Camión + remolque = Tren.",
            isTrapFocus = false
        ),

        // Lección 3: Masas Máximas y Carga por Eje
        FlashcardEntity(
            id = "fc_3_1",
            lessonId = 3,
            title = "MMA Camión Rígido 2 y 3 ejes",
            frontQuestion = "¿Cuál es la MMA máxima en España de un camión rígido de 2 ejes y de 3 ejes?",
            backAnswer = "2 ejes: 18 toneladas. 3 ejes: 25 toneladas (ampliable a 26 t si el eje motor lleva neumáticos dobles y suspensión neumática o equivalente).",
            mnemonicTip = "2 ejes = 18 t | 3 ejes = 25 t (+1 t con doble neumático y aire).",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_3_2",
            lessonId = 3,
            title = "MMA Camión Rígido 4 ejes",
            frontQuestion = "¿Cuál es la MMA máxima de un camión rígido de 4 ejes con dos ejes direccionales?",
            backAnswer = "31 toneladas con carácter general, o 32 toneladas si el eje motor está equipado con neumáticos dobles y suspensión neumática.",
            mnemonicTip = "4 ejes = 31 t (32 t con doble rueda + suspensión neumática).",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_3_3",
            lessonId = 3,
            title = "Masa máxima por eje simple (2026)",
            frontQuestion = "¿Cuál es la masa máxima autorizada sobre un eje simple motor y sobre un eje simple no motor (Orden PJC/780/2025)?",
            backAnswer = "Eje simple motor: 12 toneladas (actualizado desde 11,5 t por Orden PJC/780/2025). Eje simple no motor: 10 toneladas.",
            mnemonicTip = "Ley actual 2026: eje que empuja (motor) = 12 toneladas redondas; eje libre (no motor) = 10 toneladas.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_3_4",
            lessonId = 3,
            title = "Tándem Triaxial y Carga Útil",
            frontQuestion = "¿Cómo se calcula la carga útil y cuál es el límite de un tándem triaxial (1,30 a <1,40 m)?",
            backAnswer = "Carga útil = MMA - Tara. Un tándem triaxial de vehículo de motor soporta 24 t si la separación entre ejes está entre 1,30 m y < 1,40 m (21 t si < 1,30 m).",
            mnemonicTip = "Carga útil = MMA menos Tara.",
            isTrapFocus = false
        ),

        // Lección 4: Dimensiones y Transportes Especiales
        FlashcardEntity(
            id = "fc_4_1",
            lessonId = 4,
            title = "Longitudes Máximas en España",
            frontQuestion = "¿Cuál es la longitud máxima de un camión rígido, un articulado y un tren de carretera?",
            backAnswer = "Camión rígido: 12,00 m. Vehículo articulado (tráiler): 16,50 m. Tren de carretera: 18,75 m (portavehículos cargados hasta 20,55 m).",
            mnemonicTip = "12,00 m rígido | 16,50 m tráiler | 18,75 m tren.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_4_2",
            lessonId = 4,
            title = "Anchura y Altura Máxima (2026)",
            frontQuestion = "¿Cuál es la anchura y altura máxima general de un camión y qué excepciones alcanzan los 4,50 metros?",
            backAnswer = "Altura general: 4,00 m. Excepciones a 4,50 m (Orden PJC/780/2025): portavehículos, grúas de auxilio, contenedores cerrados intermodales, animales vivos, paja/forrajes y suministros industriales < 50 km. Anchura: 2,55 m (2,60 m frigo >= 45 mm).",
            mnemonicTip = "4 m general; 4,50 m incluye ahora animales vivos, paja/forrajes y recorridos < 50 km; 2,55 m normal y 2,60 m 'frigo'.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_4_3",
            lessonId = 4,
            title = "Vehículo Acondicionado",
            frontQuestion = "¿Qué significa exactamente 'vehículo acondicionado' en la normativa DGT?",
            backAnswer = "Vehículo con superestructura isotermo, refrigerante o frigorífica cuyas paredes laterales (incluido aislamiento) tengan al menos 45 mm de espesor.",
            mnemonicTip = "No es tener aire acondicionado en cabina: es caja frigorífica con pared >= 45 mm.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_4_4",
            lessonId = 4,
            title = "Transportes Especiales (Autorización)",
            frontQuestion = "¿Qué se necesita si una carga indivisible obliga a superar masas o dimensiones máximas?",
            backAnswer = "Obtener una Autorización Complementaria de Circulación y señalizar el vehículo con luz rotativa amarillo auto (V-2) y paneles adecuados.",
            mnemonicTip = "Sin autorización complementaria nunca se pueden superar masas/dimensiones máximas.",
            isTrapFocus = false
        ),

        // Lección 5: Alumbrado, Luces de Gálibo y Señales Luminosas
        FlashcardEntity(
            id = "fc_5_1",
            lessonId = 5,
            title = "Luces de Gálibo (> 2,10 m)",
            frontQuestion = "¿Cuándo son obligatorias las luces de gálibo y de qué color son?",
            backAnswer = "Son obligatorias en vehículos de anchura superior a 2,10 metros: dos luces blancas delante y dos luces rojas detrás, colocadas en la parte más alta y exterior.",
            mnemonicTip = "Gálibo > 2,10 m: BLANCAS delante, ROJAS detrás.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_5_2",
            lessonId = 5,
            title = "Luces y Catadióptricos Laterales (> 6 m)",
            frontQuestion = "¿Qué señalización lateral es obligatoria en camiones de más de 6 metros de longitud?",
            backAnswer = "Luces de posición laterales y catadióptricos laterales no triangulares de color amarillo auto repartidos a lo largo de los flancos.",
            mnemonicTip = "> 6 metros = luces/reflectantes laterales ÁMBAR (amarillo auto).",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_5_3",
            lessonId = 5,
            title = "Señal V-6 de Vehículo Largo (> 12 m)",
            frontQuestion = "¿Qué vehículos están obligados a llevar la señal V-6 trasera?",
            backAnswer = "Los vehículos o conjuntos de vehículos cuya longitud total supere los 12 metros (placas rectangulares amarillas con borde rojo).",
            mnemonicTip = "V-6 = > 12 metros en la parte trasera.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_5_4",
            lessonId = 5,
            title = "Señal V-2 y Antiniebla Trasera",
            frontQuestion = "¿Cuándo se usa el rotativo V-2 y cuándo es obligatoria la luz antiniebla trasera?",
            backAnswer = "La V-2 (amarillo auto) advierte de vehículos obstáculo, auxilio, obras o transportes especiales. La antiniebla trasera es obligatoria con niebla espesa, lluvia muy intensa, nevada fuerte o nubes densas de polvo/humo.",
            mnemonicTip = "Antiniebla trasera solo con condiciones MUY intensas/espesas para no deslumbrar.",
            isTrapFocus = true
        ),

        // Lección 6: Espejos Retrovisores, Protecciones y Limitador
        FlashcardEntity(
            id = "fc_6_1",
            lessonId = 6,
            title = "Espejos Obligatorios en Camiones",
            frontQuestion = "¿Qué retrovisores obligatorios equipan los camiones modernos para eliminar ángulos muertos?",
            backAnswer = "Principales exteriores (clase II), gran angular (clase IV), de proximidad lateral/bordillo derecho (clase V) y frontal (clase VI).",
            mnemonicTip = "II normal | IV gran angular | V bordillo | VI frontal.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_6_2",
            lessonId = 6,
            title = "Protecciones Antiempotramiento",
            frontQuestion = "¿Para qué sirven las protecciones laterales y la barra trasera antiempotramiento en camiones > 3.500 kg?",
            backAnswer = "Las laterales evitan que ciclistas, motoristas o peatones queden atrapados bajo las ruedas entre ejes; la barra trasera evita que un turismo se empotre debajo del chasis en un alcance.",
            mnemonicTip = "Obligatorias en camiones > 3.500 kg para proteger a usuarios vulnerables y turismos.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_6_3",
            lessonId = 6,
            title = "Limitador de Velocidad (90 km/h)",
            frontQuestion = "¿A qué velocidad máxima debe estar tarado el limitador de velocidad de un camión > 3.500 kg?",
            backAnswer = "A 90 km/h (impidiendo que el motor acelere por encima de esa velocidad). Manipularlo es infracción muy grave con pérdida de 6 puntos.",
            mnemonicTip = "Limitador camión = 90 km/h (en autobuses es 100 km/h).",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_6_4",
            lessonId = 6,
            title = "Sistemas Antiproyección y Avisador",
            frontQuestion = "¿Qué función cumplen los faldones antiproyección y la señal acústica de marcha atrás?",
            backAnswer = "Los dispositivos antiproyección (guardabarros) reducen la nube de agua pulverizada con lluvia; el avisador acústico de marcha atrás alerta a peatones en zonas de ángulo muerto trasero.",
            mnemonicTip = "En cabina también puede exigirse cámara trasera o avisador acústico.",
            isTrapFocus = false
        ),

        // Lección 7: La Carga, Estiba y Señales V-20
        FlashcardEntity(
            id = "fc_7_1",
            lessonId = 7,
            title = "Carga que sobresale en camión > 5 m",
            frontQuestion = "¿Cuánto puede sobresalir una carga indivisible en un camión de mercancías de longitud > 5 metros?",
            backAnswer = "Hasta 2 metros por la parte delantera y hasta 3 metros por la parte trasera. Las cargas divisibles NO pueden sobresalir nada.",
            mnemonicTip = "Regla 2-3 en > 5 m (solo carga INDIVISIBLE). ¡Divisible = 0 metros!",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_7_2",
            lessonId = 7,
            title = "Carga que sobresale en vehículo <= 5 m",
            frontQuestion = "¿Cuánto puede sobresalir la carga indivisible si el camión mide 5 metros o menos?",
            backAnswer = "Como máximo un tercio (1/3) de la longitud del vehículo por cada extremo (delantero y trasero).",
            mnemonicTip = "Si mide <= 5 m, olvida los 2/3 metros: aplica 1/3 de la longitud.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_7_3",
            lessonId = 7,
            title = "Señalización V-20 de carga posterior",
            frontQuestion = "¿Cómo se señaliza una carga que sobresale por detrás (de día y de noche)?",
            backAnswer = "Siempre con el panel V-20 (2 paneles en V invertida si ocupa todo el ancho). De noche o baja visibilidad, además luz roja detrás (y luz blanca delante si sobresale por delante).",
            mnemonicTip = "Nunca hay V-20 delante; delante solo luz blanca de noche.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_7_4",
            lessonId = 7,
            title = "Carga lateral y Lonas para áridos",
            frontQuestion = "¿Cuánto puede sobresalir la carga lateralmente y cómo se transportan áridos/polvo?",
            backAnswer = "Lateralmente hasta 0,40 m por cada lado en vehículos < 2,55 m siempre que el ancho total no supere 2,55 m. Los áridos o materias que puedan caer deben ir totalmente cubiertos con lona.",
            mnemonicTip = "Máx. 0,40 m por lado y nunca superar 2,55 m totales.",
            isTrapFocus = true
        ),

        // Lección 8: Uso de Carriles, Arcén y Vías Públicas
        FlashcardEntity(
            id = "fc_8_1",
            lessonId = 8,
            title = "Uso del 3º carril en autopista",
            frontQuestion = "¿Puede un camión > 3.500 kg circular por el 3º carril en una calzada de 3 o más carriles por sentido fuera de poblado?",
            backAnswer = "No. Debe circular por el carril derecho y puede usar el inmediato (2º carril) cuando las circunstancias lo aconsejen, pero tiene prohibido pasar al 3º carril.",
            mnemonicTip = "Tercer carril PROHIBIDO fuera de poblado para MMA > 3.500 kg o > 7 m.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_8_2",
            lessonId = 8,
            title = "Carriles en Ciudad vs. Carretera",
            frontQuestion = "¿Qué carril puede usar un camión en una vía urbana con dos o más carriles por sentido delimitados?",
            backAnswer = "El carril que mejor convenga a su destino (sin quedar restringido al carril derecho ni a la regla del 3º carril de carretera).",
            mnemonicTip = "En ciudad con líneas pintadas: el carril que mejor convenga a tu destino.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_8_3",
            lessonId = 8,
            title = "Prohibición de Carriles VAO y Reversibles",
            frontQuestion = "¿Puede un camión > 3.500 kg usar un carril VAO o un carril habilitado en sentido contrario por fluidez?",
            backAnswer = "No. Los carriles VAO están prohibidos para camiones > 3.500 kg (aunque lleven varios ocupantes) y los carriles en sentido contrario por fluidez suelen limitarse a turismos y motos.",
            mnemonicTip = "Carril VAO = prohibido para camiones > 3.500 kg.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_8_4",
            lessonId = 8,
            title = "Circulación por el Arcén por Avería",
            frontQuestion = "¿Cuándo debe circular un camión > 3.500 kg por el arcén derecho de una autovía?",
            backAnswer = "Únicamente si por razones de emergencia/avería circula a velocidad anormalmente reducida perturbando gravemente el tráfico, debiendo salir en la primera salida.",
            mnemonicTip = "Normalmente prohibido el arcén; por avería grave que perturbe, obligatorio el arcén derecho hasta la primera salida.",
            isTrapFocus = true
        ),

        // Lección 9: Límites de Velocidad Específicos
        FlashcardEntity(
            id = "fc_9_1",
            lessonId = 9,
            title = "Velocidad en Autopista y Autovía",
            frontQuestion = "¿Cuál es la velocidad máxima y mínima de un camión (> 3.500 kg) en autopista, y qué pasa si lleva remolque?",
            backAnswer = "Camión solo: 90 km/h máx (60 km/h mín). Si lleva enganchado cualquier remolque (incluso <= 750 kg), pasa a ser conjunto y su límite baja a 80 km/h.",
            mnemonicTip = "Camión solo 90 | Con remolque 80 | Autopista dentro de poblado 80.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_9_2",
            lessonId = 9,
            title = "Velocidad en Carretera Convencional",
            frontQuestion = "¿Cuál es la velocidad máxima de un camión (> 3.500 kg) en carretera convencional?",
            backAnswer = "80 km/h en TODAS las carreteras convencionales, con independencia del ancho del arcén o de si hay separación física de sentidos.",
            mnemonicTip = "Trampa DGT: ni el arcén de 1,50 m ni la mediana suben el límite de 80 km/h.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_9_3",
            lessonId = 9,
            title = "Velocidades en Vía Urbana y Travesía",
            frontQuestion = "¿Qué límites genéricos aplican a un camión en vías urbanas y travesías?",
            backAnswer = "50 km/h en vías de 2+ carriles por sentido y travesías; 30 km/h en vías de 1 único carril por sentido; 20 km/h en plataforma única.",
            mnemonicTip = "Ciudad: 50 / 30 / 20 igual que turismos.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_9_4",
            lessonId = 9,
            title = "Velocidad con Mercancías Peligrosas",
            frontQuestion = "¿Cómo cambian los límites si el camión transporta mercancías peligrosas?",
            backAnswer = "Se reducen en 10 km/h fuera de poblado (80 autopista, 70 convencional) y máximo 40 km/h dentro de poblado.",
            mnemonicTip = "ADR/Peligrosas: -10 km/h fuera de poblado y máx. 40 km/h en ciudad.",
            isTrapFocus = false
        ),

        // Lección 10: Distancias de Seguridad y Túneles
        FlashcardEntity(
            id = "fc_10_1",
            lessonId = 10,
            title = "Distancia mínima de 50 metros",
            frontQuestion = "¿Cuándo debe un camión (> 3.500 kg o > 10 m) guardar al menos 50 metros con el vehículo delantero?",
            backAnswer = "Fuera de poblado, en vías de 1 carril por sentido donde esté permitido adelantar, cuando no pretenda adelantar y el tráfico no esté saturado.",
            mnemonicTip = "4 excepciones a los 50 m: poblado, 2+ carriles, prohibido adelantar y atasco.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_10_2",
            lessonId = 10,
            title = "Distancia en Túneles (> 3.500 kg)",
            frontQuestion = "¿Qué distancia mínima debe guardar un camión > 3.500 kg dentro de un túnel cuando no pretende adelantar?",
            backAnswer = "150 metros o un intervalo de seguridad de al menos 6 segundos (para turismos son 100 m o 4 segundos).",
            mnemonicTip = "Túnel camión > 3.500 kg = 150 metros o 6 segundos.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_10_3",
            lessonId = 10,
            title = "Distancia de Frenado vs. Velocidad",
            frontQuestion = "¿Cómo aumenta la distancia de frenado cuando se duplica la velocidad del camión?",
            backAnswer = "Aumenta proporcionalmente al cuadrado de la velocidad (aproximadamente 4 veces mayor al duplicar la velocidad).",
            mnemonicTip = "Doble velocidad = 4 veces más metros para frenar.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_10_4",
            lessonId = 10,
            title = "Avería o Detención en Túnel",
            frontQuestion = "¿Cómo actuar si el camión queda detenido por avería o retención dentro de un túnel?",
            backAnswer = "Encender luces de posición y emergencia, apartar a la derecha (o apartadero), no dar marcha atrás ni cambiar sentido; si hay incendio apagar el motor y acudir al refugio o poste SOS.",
            mnemonicTip = "En túnel: posición + emergencia siempre; nunca marcha atrás.",
            isTrapFocus = false
        ),

        // Lección 11: Maniobras: Adelantamientos y Giros
        FlashcardEntity(
            id = "fc_11_1",
            lessonId = 11,
            title = "Límite de Velocidad al Adelantar",
            frontQuestion = "¿Puede un camión rebasar los 80 km/h en carretera convencional para adelantar más rápido?",
            backAnswer = "No. Ningún vehículo puede superar la velocidad máxima genérica de la vía para adelantar.",
            mnemonicTip = "Nunca se pueden rebasar los límites para adelantar.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_11_2",
            lessonId = 11,
            title = "Facilitar el Adelantamiento",
            frontQuestion = "¿Qué debe hacer el conductor de un camión pesado cuando va despacio formando cola detrás?",
            backAnswer = "Ceñirse todo lo posible al borde derecho de la calzada e incluso apartarse al arcén o detenerse si fuera preciso para dejar paso a los vehículos que le siguen.",
            mnemonicTip = "Facilitar el paso: ceñirse a la derecha o apartarse si es seguro.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_11_3",
            lessonId = 11,
            title = "Giros en Calle Estrecha y Voladizo",
            frontQuestion = "¿Qué precaución especial exige un giro cerrado a la derecha con un camión de gran batalla?",
            backAnswer = "Abrir ligeramente la trayectoria o avanzar más antes de girar para que el eje trasero no suba a la acera, vigilando el barrido del voladizo trasero y el ángulo muerto derecho.",
            mnemonicTip = "El eje trasero recorta el giro por dentro y el voladizo barre hacia fuera.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_11_4",
            lessonId = 11,
            title = "Ciclistas e Inmovilizados (RD 518/2026)",
            frontQuestion = "¿Qué separación lateral y reducción de velocidad exige el RD 518/2026 al adelantar a ciclistas o rebasar vehículos inmovilizados?",
            backAnswer = "Mínimo 1,50 metros laterales (cambiando de carril si hay 2+ carriles) Y reducir la velocidad al menos 20 km/h por debajo del límite genérico de la vía. En marcha atrás sin visibilidad, usar observador.",
            mnemonicTip = "Regla doble RD 518/2026: 1,50 m + bajar 20 km/h del límite de la vía (ciclistas e inmovilizados).",
            isTrapFocus = true
        )
    )
}
