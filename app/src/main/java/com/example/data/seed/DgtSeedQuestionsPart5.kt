package com.example.data.seed

import com.example.data.model.QuestionEntity

object DgtSeedQuestionsPart5 {

    fun questions(): List<QuestionEntity> = listOf(
        // LECCIÓN 2 NUEVAS (4) -> total 10
        QuestionEntity(
            id = "q_n_2_1",
            lessonId = 2,
            statement = "¿Qué diferencia legal define a un 'Furgón' frente a un 'Camión' en el Reglamento General de Vehículos?",
            optionA = "El furgón tiene la cabina integrada en el resto de la carrocería, mientras que en el camión la cabina no está integrada.",
            optionB = "El furgón solo puede tener dos ruedas traseras.",
            optionC = "El furgón no puede superar los 3.500 kg de MMA nunca.",
            correctOption = 0,
            explanation = "Según el Anexo II del RGV, el furgón es el automóvil de 4+ ruedas para mercancías cuya cabina está integrada en la carrocería; en el camión no está integrada.",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! Existen furgones de más de 3.500 kg de MMA; la diferencia es la integración de la cabina."
        ),
        QuestionEntity(
            id = "q_n_2_2",
            lessonId = 2,
            statement = "¿Qué es un 'Vehículo articulado'?",
            optionA = "Un camión rígido que arrastra un remolque de eje central.",
            optionB = "Un automóvil constituido por un tractocamión acoplado a un semirremolque.",
            optionC = "Un autobús urbano con fuelle central exclusivamente.",
            correctOption = 1,
            explanation = "En el Reglamento de Vehículos, el conjunto formado por una cabeza tractora (tractocamión) y un semirremolque se denomina vehículo articulado.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_2_3",
            lessonId = 2,
            statement = "¿Qué es la 'Tara' de un camión según la normativa de tráfico?",
            optionA = "La masa del vehículo con su equipo fijo autorizado, sin personal de servicio, pasajeros ni carga, y sin combustible.",
            optionB = "La masa del vehículo con conductor de 75 kg y depósito al 90%.",
            optionC = "La masa máxima que puede cargar sobre el eje trasero.",
            correctOption = 0,
            explanation = "La Tara es el peso del vehículo en vacío sin combustible ni conductor. Quien añade al conductor de 75 kg y el depósito al 90% es la Masa en Orden de Marcha (MOM).",
            isTrickQuestion = true,
            trickWarning = "¡No confundas Tara (en vacío sin conductor) con MOM (con conductor y combustible al 90%)!"
        ),
        QuestionEntity(
            id = "q_n_2_4",
            lessonId = 2,
            statement = "¿Qué diferencia un 'Semirremolque' de un 'Remolque' convencional?",
            optionA = "El semirremolque carece de eje delantero y parte sustancial de su masa reposa sobre el tractocamión acoplado.",
            optionB = "El semirremolque nunca supera los 750 kg de MMA.",
            optionC = "El semirremolque dispone siempre de motor propio auxiliar.",
            correctOption = 0,
            explanation = "El semirremolque se acopla sobre la quinta rueda del tractocamión transmitiéndole parte importante de su peso y carga, a diferencia del remolque completo.",
            isTrickQuestion = false
        ),

        // LECCIÓN 3 NUEVA (1) -> total 10
        QuestionEntity(
            id = "q_n_3_1",
            lessonId = 3,
            statement = "¿Cuál es la masa máxima autorizada por eje para un eje simple NO motor en un camión?",
            optionA = "10 toneladas.",
            optionB = "12 toneladas.",
            optionC = "9 toneladas.",
            correctOption = 0,
            explanation = "Un eje simple no motor (como el delantero direccional habitual) soporta como máximo 10 toneladas, mientras que el eje simple motor puede alcanzar 12 toneladas tras la Orden PJC/780/2025.",
            isTrickQuestion = false
        ),

        // LECCIÓN 4 NUEVAS (5) -> total 10
        QuestionEntity(
            id = "q_n_4_1",
            lessonId = 4,
            statement = "¿Cuál es la longitud máxima autorizada con carácter general para un vehículo articulado (tractocamión + semirremolque)?",
            optionA = "12,00 metros.",
            optionB = "16,50 metros.",
            optionC = "18,75 metros.",
            correctOption = 1,
            explanation = "Un vehículo articulado tiene una longitud máxima general de 16,50 metros (12,00 m el camión rígido y 18,75 m el tren de carretera).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_4_2",
            lessonId = 4,
            statement = "¿Cuál es la anchura máxima autorizada con carácter general para un camión rígido NO acondicionado (caja abierta o lona estándar)?",
            optionA = "2,50 metros.",
            optionB = "2,55 metros.",
            optionC = "2,60 metros.",
            correctOption = 1,
            explanation = "La anchura máxima general es de 2,55 metros. Únicamente los vehículos acondicionados (isotermos/frigoríficos con paredes >= 45 mm) pueden alcanzar 2,60 metros.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_4_3",
            lessonId = 4,
            statement = "Conforme a la Orden PJC/780/2025, ¿en qué transportes específicos se permite alcanzar una altura máxima de 4,50 metros incluida la carga?",
            optionA = "En portavehículos, grúas de auxilio, contenedores cerrados intermodales, animales vivos, paja/forrajes y suministros industriales en recorridos < 50 km.",
            optionB = "En cualquier camión cisterna de combustible de más de 2 ejes.",
            optionC = "En todos los camiones rígidos de 4 ejes por autopista.",
            correctOption = 0,
            explanation = "Aunque la altura máxima general es de 4,00 metros, la Orden PJC/780/2025 amplió la excepción de 4,50 m (además de portavehículos, grúas y contenedores intermodales) a animales vivos, paja/forrajes y suministros a industrias en trayectos predeterminados inferiores a 50 km.",
            isTrickQuestion = true,
            trickWarning = "¡Novedad 2025-2026! A portavehículos, grúas y contenedores a 4,50 m se suman animales vivos, paja/forrajes y suministros < 50 km."
        ),
        QuestionEntity(
            id = "q_n_4_4",
            lessonId = 4,
            statement = "Si un transporte de una pieza industrial indivisible supera las masas o dimensiones máximas establecidas en el Reglamento, ¿puede circular?",
            optionA = "Sí, siempre que obtenga previamente una Autorización Complementaria de Circulación y cumpla sus condiciones y señalización.",
            optionB = "Sí, circulando únicamente de noche sin ningún permiso especial.",
            optionC = "No, está absolutamente prohibido en cualquier circunstancia.",
            correctOption = 0,
            explanation = "Los transportes especiales que superan masas o dimensiones máximas por cargas indivisibles requieren una Autorización Complementaria de Circulación emitida por el órgano competente (DGT).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_4_5",
            lessonId = 4,
            statement = "¿Qué señales son características en un vehículo que realiza un transporte especial excediendo masas o dimensiones máximas?",
            optionA = "Señal luminosa V-2 (rotativo amarillo auto) y señales/paneles de anchura o longitud especial (V-4, V-5 o paneles blanquirrojos según autorización).",
            optionB = "Únicamente luces antiniebla delanteras encendidas.",
            optionC = "Un banderín verde en el espejo izquierdo.",
            correctOption = 0,
            explanation = "Los vehículos en régimen de transporte especial deben llevar encendida la señal luminosa V-2 amarillo auto y la señalización de gálibo/velocidad indicada en su autorización.",
            isTrickQuestion = false
        ),

        // LECCIÓN 5 NUEVAS (6) -> total 10
        QuestionEntity(
            id = "q_n_5_1",
            lessonId = 5,
            statement = "¿A partir de qué anchura del camión es obligatorio equipar luces de gálibo delanteras y traseras?",
            optionA = "Cuando su anchura total sea superior a 2,10 metros.",
            optionB = "Cuando su anchura supere los 1,80 metros.",
            optionC = "Únicamente si supera los 2,55 metros.",
            correctOption = 0,
            explanation = "Las luces de gálibo son obligatorias en vehículos de anchura superior a 2,10 m (y opcionales entre 1,80 m y 2,10 m).",
            isTrickQuestion = true,
            trickWarning = "¡No confundas 2,10 m (gálibo) con 2,55 m (anchura máxima general)!"
        ),
        QuestionEntity(
            id = "q_n_5_2",
            lessonId = 5,
            statement = "¿De qué color deben ser las luces de gálibo situadas en la parte superior delantera y trasera de un camión?",
            optionA = "Blancas las delanteras y rojas las traseras.",
            optionB = "Amarillas auto tanto delante como detrás.",
            optionC = "Rojas las delanteras y blancas las traseras.",
            correctOption = 0,
            explanation = "Las luces de gálibo indican la anchura total del vehículo: blancas en la parte delantera y rojas en la parte trasera.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_5_3",
            lessonId = 5,
            statement = "¿Cuándo es obligatorio que un camión lleve luces de posición laterales y catadióptricos laterales de color amarillo auto?",
            optionA = "Cuando su longitud total sea superior a 6 metros.",
            optionB = "Únicamente cuando supere los 12 metros.",
            optionC = "Solo si transporta mercancías peligrosas.",
            correctOption = 0,
            explanation = "Todos los vehículos (salvo cabinas con bastidor) cuya longitud supere los 6 metros deben llevar luces de posición laterales y catadióptricos laterales no triangulares de color amarillo auto.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_5_4",
            lessonId = 5,
            statement = "¿De qué forma deben ser obligatoriamente los catadióptricos traseros de un camión rígido?",
            optionA = "Triangulares con el vértice hacia arriba.",
            optionB = "No triangulares de color rojo (los triangulares están reservados exclusivamente a remolques y semirremolques).",
            optionC = "Circulares de color blanco.",
            correctOption = 1,
            explanation = "Los catadióptricos traseros triangulares identifican exclusivamente a los remolques y semirremolques. Un camión rígido lleva siempre catadióptricos traseros rojos NO triangulares.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa de identificación visual! Triángulos detrás = remolque/semirremolque; camión rígido = no triangulares."
        ),
        QuestionEntity(
            id = "q_n_5_5",
            lessonId = 5,
            statement = "¿Cuándo es obligatorio encender la luz antiniebla trasera en un camión?",
            optionA = "Con cualquier llovizna ligera aunque haya buena visibilidad.",
            optionB = "Únicamente en condiciones meteorológicas o ambientales especialmente desfavorables: niebla espesa, lluvia muy intensa, fuerte nevada o nubes densas de polvo o humo.",
            optionC = "Siempre que se circule de noche por autopista sin farolas.",
            correctOption = 1,
            explanation = "La luz antiniebla trasera tiene gran intensidad y deslumbra; por eso solo es obligatoria con condiciones MUY desfavorables (niebla espesa, lluvia muy intensa, fuerte nevada o humo/polvo denso).",
            isTrickQuestion = true,
            trickWarning = "¡Lee el adjetivo! Con niebla ligera o lluvia normal está PROHIBIDO usar la antiniebla trasera."
        ),
        QuestionEntity(
            id = "q_n_5_6",
            lessonId = 5,
            statement = "Circulando con un camión durante el día con perfecta visibilidad solar por un túnel suficientemente iluminado, ¿qué alumbrado debe llevar encendido?",
            optionA = "Ninguno si el túnel está bien iluminado.",
            optionB = "Al menos las luces de posición y el alumbrado de cruce (corto alcance).",
            optionC = "Solo las luces de conducción diurna.",
            correctOption = 1,
            explanation = "En todo túnel, paso inferior o tramo señalizado con la señal de túnel es obligatorio llevar encendido el alumbrado de cruce (y posición), aunque sea de día y esté iluminado.",
            isTrickQuestion = false
        ),

        // LECCIÓN 6 NUEVAS (9) -> total 10
        QuestionEntity(
            id = "q_n_6_1",
            lessonId = 6,
            statement = "¿Qué zona permite observar el espejo retrovisor de clase V (de proximidad) obligatorio en camiones?",
            optionA = "El carril izquierdo a 100 metros por detrás.",
            optionB = "La zona lateral próxima a la puerta del acompañante y rueda delantera derecha (bordillo), reduciendo el ángulo muerto derecho.",
            optionC = "Únicamente el interior de la caja de carga.",
            correctOption = 1,
            explanation = "El espejo de proximidad lateral (clase V), situado encima de la ventanilla derecha, permite ver peatones o ciclistas pegados al lateral derecho de la cabina.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_6_2",
            lessonId = 6,
            statement = "¿Para qué sirve el espejo frontal o antevisor (clase VI) situado sobre el parabrisas delantero de un camión?",
            optionA = "Para controlar la zona inmediatamente delante de la cabina que queda oculta por la altura del salpicadero y paragolpes.",
            optionB = "Para vigilar al conductor desde el exterior.",
            optionC = "Para ver la parte trasera del semirremolque.",
            correctOption = 0,
            explanation = "El espejo frontal clase VI elimina el ángulo muerto delantero justo frente al frontal del camión, vital al arrancar en pasos de peatones o atascos.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_6_3",
            lessonId = 6,
            statement = "¿Qué función cumplen las barras de protección lateral antiempotramiento obligatorias en camiones > 3.500 kg?",
            optionA = "Aumentar la carga útil del bastidor.",
            optionB = "Evitar que peatones, ciclistas o motoristas caigan en el espacio entre los ejes y queden atropellados por las ruedas traseras.",
            optionC = "Sujetar la lona lateral únicamente.",
            correctOption = 1,
            explanation = "Las protecciones laterales impiden que usuarios vulnerables de la vía se introduzcan bajo el chasis entre los ejes delantero y trasero.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_6_4",
            lessonId = 6,
            statement = "¿Para qué es obligatorio el dispositivo de protección trasera antiempotramiento en camiones?",
            optionA = "Para evitar que, en una colisión por alcance trasera, otro vehículo (como un turismo) se introduzca por debajo del chasis del camión.",
            optionB = "Para apoyar la mercancía al descargar.",
            optionC = "Para mejorar el frenado en nieve.",
            correctOption = 0,
            explanation = "Debido a la mayor altura del bastidor de un camión, la barra trasera antiempotramiento frena al turismo contra su estructura evitando que entre bajo la caja.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_6_5",
            lessonId = 6,
            statement = "¿Qué función tienen los dispositivos antiproyección (faldones y pasos de rueda especiales) en camiones de gran masa?",
            optionA = "Reducir la pulverización de agua y barro proyectada por las ruedas sobre los parabrisas de vehículos que adelantan o siguen detrás.",
            optionB = "Impedir que entren piedras en el tubo de escape.",
            optionC = "Refrigerar el diferencial trasero.",
            correctOption = 0,
            explanation = "Los sistemas antiproyección minimizan la nube de agua que levantan las grandes ruedas del camión con lluvia, mejorando la visibilidad del resto de conductores.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_6_6",
            lessonId = 6,
            statement = "¿Qué clase de retrovisores exteriores constituyen los espejos principales (planos o ligeramente convexos) a ambos lados de la cabina del camión?",
            optionA = "Clase I.",
            optionB = "Clase II.",
            optionC = "Clase VI.",
            correctOption = 1,
            explanation = "En los vehículos pesados, los retrovisores principales exteriores derecho e izquierdo corresponden a la Clase II (Clase IV es el gran angular).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_6_7",
            lessonId = 6,
            statement = "¿Qué ocurre si un agente detecta que el limitador de velocidad de un camión de 18 toneladas ha sido manipulado para superar los 90 km/h?",
            optionA = "Es una infracción muy grave sancionada con multa económica, pérdida de 6 puntos del permiso y posible inmovilización.",
            optionB = "Solo conlleva una advertencia para revisarlo en la próxima ITV.",
            optionC = "Únicamente se multa si además superaba los 120 km/h.",
            correctOption = 0,
            explanation = "Manipular el limitador de velocidad o el tacógrafo es una infracción muy grave que conlleva pérdida de 6 puntos para el conductor y cuantiosas sanciones.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_6_8",
            lessonId = 6,
            statement = "¿Qué distancia debe guardarse al regular el asiento y el volante de un camión?",
            optionA = "Una postura en la que los pies lleguen cómodamente al fondo de los pedales con las rodillas ligeramente flexionadas y la parte superior de la muñeca alcance la parte alta del volante sin despegar la espalda del respaldo.",
            optionB = "El respaldo totalmente tumbado para descansar la lumbar.",
            optionC = "Lo más pegado posible al volante para ganar visibilidad del morro.",
            correctOption = 0,
            explanation = "Una posición ergonómica correcta previene la fatiga, permite ejercer máxima fuerza en una frenada de emergencia y garantiza control del volante sin lesiones en caso de impacto.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_6_9",
            lessonId = 6,
            statement = "¿Por qué muchos camiones pesados equipan una señal acústica al engranar la marcha atrás?",
            optionA = "Para advertir a peatones y operarios situados en el amplio ángulo muerto trasero del desplazamiento hacia atrás del camión.",
            optionB = "Para avisar al tacógrafo del cambio de sentido.",
            optionC = "Para desconectar automáticamente el ABS trasero.",
            correctOption = 0,
            explanation = "La zona inmediatamente posterior a la caja de un camión es un ángulo muerto total desde los retrovisores; el avisador acústico alerta a las personas del entorno antes de iniciar la maniobra.",
            isTrickQuestion = false
        ),

        // LECCIÓN 8 NUEVAS (4) -> total 10
        QuestionEntity(
            id = "q_n_8_1",
            lessonId = 8,
            statement = "En una autovía fuera de poblado con dos carriles para su sentido, ¿por qué carril debe circular normalmente un camión de 16 toneladas?",
            optionA = "Por el carril derecho, pudiendo utilizar el izquierdo únicamente para adelantar o cuando las circunstancias del tráfico o de la vía lo aconsejen.",
            optionB = "Por el carril izquierdo siempre que circule a 90 km/h.",
            optionC = "Indistintamente por cualquiera de los dos.",
            correctOption = 0,
            explanation = "Fuera de poblado en vías de dos o más carriles por sentido se circula normalmente por el derecho, usando el contiguo solo para adelantar o si el tráfico lo exige.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_8_2",
            lessonId = 8,
            statement = "¿Puede un camión de MMA superior a 3.500 kg circular por un carril habilitado en sentido contrario al habitual por razones de fluidez del tráfico?",
            optionA = "No, salvo autorización expresa, esos carriles quedan reservados exclusivamente para turismos sin remolque y motocicletas.",
            optionB = "Sí, cualquier vehículo de hasta 12 metros puede entrar.",
            optionC = "Sí, si no supera los 60 km/h.",
            correctOption = 0,
            explanation = "Los carriles adicionales circunstanciales y los habilitados en sentido contrario por fluidez están restringidos generalmente a turismos sin remolque y motocicletas (prohibidos a camiones > 3.500 kg).",
            isTrickQuestion = true,
            trickWarning = "¡Recuerda! En carriles habilitados por fluidez solo entran turismos sin remolque y motos (salvo señal expresa de obras)."
        ),
        QuestionEntity(
            id = "q_n_8_3",
            lessonId = 8,
            statement = "Un camión de 12 toneladas se pasa la salida en una autovía. ¿Puede recorrer 30 metros marcha atrás por el arcén para tomar la salida?",
            optionA = "No, está terminantemente prohibido circular marcha atrás en autopistas y autovías bajo cualquier circunstancia.",
            optionB = "Sí, si enciende las luces de emergencia y no viene nadie.",
            optionC = "Sí, hasta un máximo de 15 metros por el arcén.",
            correctOption = 0,
            explanation = "En autopistas y autovías está prohibido dar marcha atrás y cambiar el sentido de la marcha (debe continuar hasta la siguiente salida).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_8_4",
            lessonId = 8,
            statement = "Al incorporarse a una autopista por un carril de aceleración con un camión muy cargado, ¿qué debe hacer si se acercan vehículos por el carril derecho?",
            optionA = "Cederles el paso, llegando incluso a detenerse al principio del carril de aceleración si es preciso hasta encontrar un hueco seguro para alcanzar velocidad adecuada.",
            optionB = "Entrar inmediatamente obligando a frenar a los turismos por tener mayor tamaño.",
            optionC = "Circular por el arcén derecho durante 1 km hasta ganar velocidad.",
            correctOption = 0,
            explanation = "Quien se incorpora por un carril de aceleración siempre debe ceder el paso a los vehículos que ya circulan por la vía principal, teniendo en cuenta la menor capacidad de aceleración de un camión cargado.",
            isTrickQuestion = false
        ),

        // LECCIÓN 10 NUEVA (1) -> total 10
        QuestionEntity(
            id = "q_n_10_1",
            lessonId = 10,
            statement = "¿Qué dos tramos componen la 'Distancia de detención' total de un camión ante un imprevisto?",
            optionA = "La distancia de reacción (recorrida mientras el conductor percibe el peligro y pisa el freno) más la distancia de frenado (desde que actúan los frenos hasta parar).",
            optionB = "Únicamente la distancia que marcan las huellas de frenado.",
            optionC = "La longitud del camión más 50 metros.",
            correctOption = 0,
            explanation = "Distancia de detención = Distancia de reacción (que aumenta con fatiga, alcohol o distracciones) + Distancia de frenado (que aumenta con el cuadrado de la velocidad y carga/firme).",
            isTrickQuestion = false
        ),

        // LECCIÓN 11 NUEVAS (8) -> total 10
        QuestionEntity(
            id = "q_n_11_1",
            lessonId = 11,
            statement = "Un camión circula muy lento subiendo un puerto de montaña por una carretera convencional de un carril por sentido con una larga fila de vehículos detrás. ¿Qué debe hacer?",
            optionA = "Ceñirse todo lo posible al borde derecho de la calzada e incluso apartarse o detenerse en lugar seguro si es necesario para facilitar el adelantamiento.",
            optionB = "Circular por el centro del carril para evitar que le adelanten.",
            optionC = "Encender los cuatro intermitentes y seguir sin apartarse.",
            correctOption = 0,
            explanation = "Los vehículos pesados y lentos están obligados a facilitar el adelantamiento ciñéndose al borde derecho y, cuando la densidad del tráfico lo impida, apartándose al arcén o deteniéndose si es posible con seguridad.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_11_2",
            lessonId = 11,
            statement = "Según el RD 518/2026, ¿qué separación lateral mínima y qué velocidad debe respetar un camión fuera de poblado al adelantar a un ciclista?",
            optionA = "Al menos 1,50 metros laterales (cambiando de carril si hay 2+ por sentido) Y circular al menos 20 km/h por debajo del límite genérico de la vía.",
            optionB = "Al menos 1,50 metros manteniendo sin variaciones los 80 km/h máximos.",
            optionC = "La que quepa dentro del propio carril sin reducir velocidad.",
            correctOption = 0,
            explanation = "El Real Decreto 518/2026 exige, además de los 1,50 m de separación lateral (y cambio completo de carril si hay 2+ carriles por sentido), circular como máximo 20 km/h por debajo del límite genérico de la vía durante el adelantamiento a ciclistas en vías interurbanas.",
            isTrickQuestion = true,
            trickWarning = "¡Reforma RD 518/2026! Ya no basta con 1,50 m: también debes reducir la velocidad 20 km/h bajo el límite de la vía."
        ),
        QuestionEntity(
            id = "q_n_11_3",
            lessonId = 11,
            statement = "¿Está permitido adelantar con un camión dentro de un túnel que solo dispone de un carril para cada sentido de circulación?",
            optionA = "No, está prohibido adelantar en los túneles y pasos inferiores que dispongan de un solo carril por sentido.",
            optionB = "Sí, si el vehículo delantero circula a menos de 40 km/h.",
            optionC = "Sí, si el túnel está iluminado.",
            correctOption = 0,
            explanation = "En túneles con un solo carril por sentido (o donde haya un solo carril en nuestro sentido) está estrictamente prohibido adelantar (salvo vehículos de dos ruedas sin invadir el sentido contrario si la línea lo permite, nunca invadiendo sentido contrario).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_11_4",
            lessonId = 11,
            statement = "Antes de realizar un cambio de dirección o un adelantamiento con un camión, ¿cuándo debe activarse la señal luminosa indicadora de dirección?",
            optionA = "Con antelación suficiente antes de iniciar la maniobra y mantenerla encendida hasta que finalice el desplazamiento lateral.",
            optionB = "Justo en el momento en que ya se ha invadido el carril contiguo.",
            optionC = "Solo en vías urbanas.",
            correctOption = 0,
            explanation = "Las advertencias con los intermitentes deben realizarse con la antelación suficiente para que los demás usuarios perciban la intención antes de que el camión empiece a desplazarse.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_11_5",
            lessonId = 11,
            statement = "En un giro cerrado hacia la derecha en una calle urbana, ¿qué peligro específico genera la parte trasera (voladizo trasero) de un camión rígido largo?",
            optionA = "Al girar las ruedas delanteras hacia la derecha, el extremo trasero izquierdo barre hacia el carril contiguo izquierdo pudiendo golpear a otros vehículos o farolas.",
            optionB = "El voladizo trasero siempre se desplaza hacia dentro de la acera derecha únicamente.",
            optionC = "No produce ningún desplazamiento lateral.",
            correctOption = 0,
            explanation = "Mientras el eje trasero recorta el giro por el interior (subiendo al bordillo si no te abres), la parte que sobresale detrás del eje trasero (voladizo) barre hacia el lado exterior izquierdo.",
            isTrickQuestion = true,
            trickWarning = "¡Física del camión! Eje trasero recorta por DENTRO; voladizo trasero barre por FUERA."
        ),
        QuestionEntity(
            id = "q_n_11_6",
            lessonId = 11,
            statement = "Al necesitar dar marcha atrás con un camión de caja cerrada en una zona donde no tiene visibilidad directa hacia atrás, ¿cómo debe proceder?",
            optionA = "Apearse para comprobar la zona o seguir las indicaciones de otra persona (observador) situada en lugar seguro.",
            optionB = "Hacerlo rápidamente tocando el claxon de forma continua.",
            optionC = "Confiar exclusivamente en que los peatones se apartarán al oír el motor.",
            correctOption = 0,
            explanation = "Cuando la visibilidad trasera sea nula o insuficiente, el conductor debe bajarse a comprobar la ausencia de obstáculos o valerse de las indicaciones de otra persona antes y durante la maniobra.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_11_7",
            lessonId = 11,
            statement = "¿Está permitido adelantar a un tractor agrícola lento en una curva de visibilidad reducida si hay línea continua, invadiendo parcialmente el sentido contrario?",
            optionA = "No, porque solo se puede rebasar línea continua si se trata de ciclistas, ciclos, peatones, animales o vehículos de tracción animal (nunca a un tractor agrícola).",
            optionB = "Sí, los tractores agrícolas siempre permiten pisar la línea continua.",
            optionC = "Sí, si el tractor va a menos de 20 km/h.",
            correctOption = 0,
            explanation = "Para rebasar línea continua en tramo prohibido solo existe excepción para adelantar a ciclos/ciclomotores, peatones, animales o tracción animal (y vehículos inmovilizados), NUNCA a vehículos a motor como un tractor.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa habitual! Se permite rebasar línea continua para ciclistas, NO para tractores."
        ),
        QuestionEntity(
            id = "q_n_11_8",
            lessonId = 11,
            statement = "¿Está permitido realizar un cambio de sentido de la marcha en una autopista o autovía?",
            optionA = "No, está prohibido; debe salirse de la vía principal y realizarlo en un enlace o paso a distinto nivel habilitado.",
            optionB = "Sí, utilizando los pasos de mediana reservados a conservación si no vienen coches.",
            optionC = "Sí, en las zonas de descanso.",
            correctOption = 0,
            explanation = "Los pasos entre calzadas en la mediana están reservados exclusivamente a vehículos de emergencia y conservación; los demás conductores tienen prohibido cambiar de sentido dentro de autopistas/autovías.",
            isTrickQuestion = false
        )
    )
}
