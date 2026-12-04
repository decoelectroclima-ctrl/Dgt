package com.example.data.seed

import com.example.data.model.QuestionEntity

object DgtSeedQuestionsPart2 {

    fun questions(): List<QuestionEntity> = listOf(
        // LECCIÓN 5: Carga, Estiba y Señales V (10 preguntas)
        QuestionEntity(
            id = "q_5_1",
            lessonId = 7,
            statement = "Un camión destinado exclusivamente al transporte de mercancías mide 7 metros de longitud y transporta una viga indivisible. ¿Cuánto puede sobresalir como máximo por delante y por detrás?",
            optionA = "Un tercio de la longitud por cada extremo.",
            optionB = "2 metros por delante y 3 metros por detrás.",
            optionC = "1 metro por delante y 2 metros por detrás.",
            correctOption = 1,
            explanation = "En vehículos destinados exclusivamente al transporte de mercancías de longitud superior a 5 metros, las cargas indivisibles pueden sobresalir hasta 2 metros por delante y 3 metros por detrás.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_2",
            lessonId = 7,
            statement = "Si un vehículo de transporte de mercancías tiene una longitud total de 4,80 metros, ¿cuánto puede sobresalir una carga indivisible por la parte trasera?",
            optionA = "Hasta 3 metros.",
            optionB = "Hasta un tercio de la longitud del vehículo (1,60 m).",
            optionC = "Hasta el 15% de la longitud del vehículo.",
            correctOption = 1,
            explanation = "Cuando el vehículo de mercancías mide 5 metros o menos, el límite para cargas indivisibles es de un tercio (1/3) de la longitud del vehículo por delante y por detrás (4,80 / 3 = 1,60 m).",
            isTrickQuestion = true,
            trickWarning = "¡Lee la longitud del camión! Si mide <= 5 metros NO se aplican los 2 y 3 metros, sino 1/3 de la longitud."
        ),
        QuestionEntity(
            id = "q_5_3",
            lessonId = 7,
            statement = "Cuando la carga indivisible sobresale por la parte posterior de un camión ocupando todo el ancho del vehículo, ¿cuántos paneles V-20 deben colocarse?",
            optionA = "Un único panel V-20 centrado.",
            optionB = "Dos paneles V-20 colocados transversalmente en cada extremo formando una V invertida.",
            optionC = "Un panel V-20 a la izquierda y una luz naranja a la derecha.",
            correctOption = 1,
            explanation = "Si la carga sobresale longitudinalmente por toda la anchura de la parte posterior del vehículo, se colocarán transversalmente dos paneles V-20, uno en cada extremo de la carga, formando sus franjas una geometría de V invertida.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa habitual! Un solo panel vale si no ocupa todo el ancho; si ocupa todo el ancho, son DOS paneles V-20."
        ),
        QuestionEntity(
            id = "q_5_4",
            lessonId = 5,
            statement = "¿A partir de qué longitud total es obligatorio instalar en la parte trasera la señal V-6 (Vehículo Largo)?",
            optionA = "Más de 10 metros.",
            optionB = "Más de 12 metros.",
            optionC = "Más de 16,50 metros.",
            correctOption = 1,
            explanation = "La señal V-6 (placas rectangulares amarillas reflectantes con borde rojo) advierte de que el vehículo o conjunto de vehículos tiene una longitud superior a 12 metros.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_5",
            lessonId = 7,
            statement = "En un camión cuya anchura es de 2,40 metros, ¿cuánto puede sobresalir la carga por cada lateral?",
            optionA = "Como máximo hasta alcanzar 2,55 metros de anchura total (0,075 m por lado si va centrada).",
            optionB = "Siempre 0,40 metros por cada lado sin importar el ancho total.",
            optionC = "Nunca puede sobresalir lateralmente en ningún camión.",
            correctOption = 0,
            explanation = "La carga puede sobresalir lateralmente hasta 0,40 m por cada lado en vehículos de anchura inferior a 2,55 m, pero con la condición estricta de que el ancho total no supere 2,55 m (en este caso solo podría sobresalir 0,075 m por lado si es simétrica).",
            isTrickQuestion = true,
            trickWarning = "¡Cuidado! Aunque la norma cita 0,40 m por lado, la suma total de vehículo + carga jamás puede superar 2,55 m."
        ),
        QuestionEntity(
            id = "q_5_6",
            lessonId = 5,
            statement = "Circulando de noche con carga que sobresale por la parte delantera del camión, ¿qué señalización luminosa específica es obligatoria en el extremo delantero?",
            optionA = "Una luz amarilla auto.",
            optionB = "Una luz blanca.",
            optionC = "Ninguna luz, basta el panel V-20.",
            correctOption = 1,
            explanation = "Entre la puesta y la salida del sol (o con visibilidad reducida), la carga que sobresale por delante debe señalizarse con una luz blanca delantera (y por detrás con panel V-20 y luz roja).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_7",
            lessonId = 7,
            statement = "¿Qué mercancía es la única que está autorizada a sobresalir por la parte delantera de un camión de transporte de mercancías?",
            optionA = "Cualquier carga debidamente sujeta con cinchas.",
            optionB = "Únicamente cargas indivisibles (vigas, postes, tubos, etc.).",
            optionC = "Cualquier carga paletizada que no reste visibilidad al conductor.",
            correctOption = 1,
            explanation = "Como norma general, la carga no debe sobresalir de la proyección en planta del vehículo. Solo por excepción en vehículos de mercancías se permite que sobresalgan cargas INDIVISIBLES.",
            isTrickQuestion = true,
            trickWarning = "¡Palabra clave! Si la carga se puede dividir (ej. cajas, sacos, ladrillos), NO puede sobresalir."
        ),
        QuestionEntity(
            id = "q_5_8",
            lessonId = 14,
            statement = "Al estacionar un camión de 16 toneladas en una calle con pendiente descendente pronunciada y bordillo, ¿hacia dónde debe orientar las ruedas delanteras?",
            optionA = "Hacia el centro de la calzada.",
            optionB = "Hacia el bordillo.",
            optionC = "Totalmente rectas.",
            correctOption = 1,
            explanation = "En pendiente descendente, las ruedas directrices se apoyan hacia el bordillo para que, en caso de fallo del freno, el bordillo detenga el vehículo hacia la acera y no invada la calzada. En subida, hacia el centro de la calzada.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_9",
            lessonId = 5,
            statement = "¿Qué indica la señal V-2 instalada en la parte superior de ciertos camiones?",
            optionA = "Que transporta mercancías peligrosas.",
            optionB = "Vehículo obstáculo en la vía, vehículo especial, de auxilio o transporte especial que supera masas o dimensiones.",
            optionC = "Que el camión circula en periodo de aprendizaje.",
            correctOption = 1,
            explanation = "La señal luminosa V-2 (rotativo amarillo auto) advierte de la presencia en la vía de vehículos en servicio de obras, limpieza, auxilio en carretera o transportes especiales que superan masas/dimensiones máximas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_10",
            lessonId = 14,
            statement = "Durante las operaciones de carga y descarga en la vía pública, ¿por qué lado debe efectuarse preferentemente la descarga?",
            optionA = "Por el lado del vehículo más próximo al borde de la calzada.",
            optionB = "Indistintamente por el lado izquierdo o trasero.",
            optionC = "Siempre por el lado izquierdo para ver el tráfico.",
            correctOption = 0,
            explanation = "Las operaciones de carga y descarga en la vía pública deben realizarse sin ocasionar peligros ni perturbaciones, por el lado del vehículo más próximo al borde de la calzada y sin depositar la mercancía en el suelo.",
            isTrickQuestion = false
        ),

        // LECCIÓN 6: Señales Específicas y Circulación (10 preguntas)
        QuestionEntity(
            id = "q_6_1",
            lessonId = 13,
            statement = "Encuentra una señal circular de prohibición con un camión negro en su interior y la inscripción '5,5 t' (R-107). Su camión tiene una MMA de 7.500 kg, pero circula vacío pesando en ese momento 3.900 kg. ¿Puede entrar?",
            optionA = "Sí, porque en ese momento pesa menos de 5,5 toneladas.",
            optionB = "No, porque la señal R-107 prohíbe el acceso según la MMA del vehículo.",
            optionC = "Sí, si solo va a realizar carga y descarga local.",
            correctOption = 1,
            explanation = "La señal R-107 prohíbe la entrada a vehículos destinados al transporte de mercancías cuya MMA supere la cifra indicada (5,5 t), con independencia de que circulen vacíos o cargados.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa número 1 de la DGT! R-107 mira la MMA (ficha técnica), aunque el camión vaya vacío."
        ),
        QuestionEntity(
            id = "q_6_2",
            lessonId = 13,
            statement = "Ante una señal circular de prohibición con la inscripción '10 t' sin dibujo de camión (R-201), su camión tiene una MMA de 14 toneladas, pero en ese momento su masa en carga real es de 8 toneladas. ¿Puede pasar?",
            optionA = "No, porque su MMA es de 14 toneladas.",
            optionB = "Sí, porque la señal R-201 limita la masa en carga real en ese momento.",
            optionC = "No, salvo que sea residente.",
            correctOption = 1,
            explanation = "La señal R-201 (sin icono de camión) prohíbe el paso a los vehículos cuya masa en carga (peso real en el momento de pasar) supere la indicada en toneladas. Como pesa 8 t (< 10 t), sí puede pasar.",
            isTrickQuestion = true,
            trickWarning = "¡La otra cara de la trampa! R-201 mira la masa EN CARGA real en báscula; R-107 mira la MMA."
        ),
        QuestionEntity(
            id = "q_6_3",
            lessonId = 13,
            statement = "¿A qué vehículos prohíbe la entrada la señal R-106 (camión negro dentro de círculo rojo, sin ninguna cifra)?",
            optionA = "Solo a los camiones de MMA superior a 3.500 kg.",
            optionB = "A todos los vehículos destinados al transporte de mercancías, cualquiera que sea su masa.",
            optionC = "A camiones y autobuses de más de 10 metros.",
            correctOption = 1,
            explanation = "La señal R-106 prohíbe el acceso a vehículos destinados al transporte de mercancías (camiones y furgones), sea cual sea su MMA (incluidos los de <= 3.500 kg).",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! R-106 afecta incluso a furgones ligeros de 3.500 kg o menos si transportan mercancías."
        ),
        QuestionEntity(
            id = "q_6_4",
            lessonId = 8,
            statement = "Circulando con un camión de 12.000 kg por una autopista fuera de poblado que tiene 3 carriles para su sentido, ¿qué carriles puede utilizar?",
            optionA = "Cualquiera de los 3 carriles si va a adelantar.",
            optionB = "Únicamente el carril derecho y, cuando las circunstancias lo aconsejen, el inmediato (central).",
            optionC = "Solo el carril derecho en todo momento.",
            correctOption = 1,
            explanation = "En calzadas con 3 o más carriles para el mismo sentido fuera de poblado, los camiones con MMA > 3.500 kg y conjuntos > 7 m circularán normalmente por el carril derecho, pudiendo usar el inmediato, pero nunca el tercero ni siguientes.",
            isTrickQuestion = true,
            trickWarning = "¡Cuidado! No está prohibido adelantar usando el 2º carril, lo prohibido es pasar al 3º carril."
        ),
        QuestionEntity(
            id = "q_6_5",
            lessonId = 12,
            statement = "En un tramo de vía estrecho sin señalizar en terreno llano coinciden un camión rígido y un turismo con remolque ligero (conjunto de vehículos). ¿Quién tiene prioridad?",
            optionA = "El camión, por tener mayor MMA.",
            optionB = "El turismo con remolque ligero, porque los conjuntos de vehículos tienen preferencia sobre los vehículos rígidos.",
            optionC = "El que entre primero por la derecha.",
            correctOption = 1,
            explanation = "Según el orden de prioridad en estrechamientos sin señalizar: 1º vehículos especiales > 2º conjuntos de vehículos > 3º tracción animal > 4º turismos con remolque ligero y autocaravanas > 5º autobuses > 6º camiones/furgones > 7º turismos.",
            isTrickQuestion = true,
            trickWarning = "¡Supertrampa DGT! Un turismo con remolque ligero (conjunto) tiene prioridad en estrechamiento frente a un camión rígido."
        ),
        QuestionEntity(
            id = "q_6_6",
            lessonId = 8,
            statement = "Un camión de 10 toneladas viaja con 4 ocupantes en la cabina. ¿Puede utilizar un carril VAO habilitado para '2 o más ocupantes'?",
            optionA = "Sí, porque supera el mínimo de 2 ocupantes.",
            optionB = "No, los carriles VAO están prohibidos para camiones de MMA superior a 3.500 kg.",
            optionC = "Sí, salvo en horas punta.",
            correctOption = 1,
            explanation = "La utilización de los carriles VAO está reservada a motocicletas, turismos y vehículos mixtos adaptables (<= 3.500 kg) con el número mínimo de ocupantes, quedando prohibida para camiones > 3.500 kg.",
            isTrickQuestion = true,
            trickWarning = "¡No importa cuántas personas vayan en cabina! Un camión > 3.500 kg no puede entrar al VAO."
        ),
        QuestionEntity(
            id = "q_6_7",
            lessonId = 13,
            statement = "La señal R-205 indica una limitación de altura de 3,8 metros. Su camión mide 3,60 m de carrocería, pero lleva un contenedor que alcanza los 3,90 m. ¿Puede pasar?",
            optionA = "Sí, porque la estructura del camión mide menos de 3,80 m.",
            optionB = "No, porque las limitaciones de dimensiones (R-203, R-204, R-205) incluyen siempre la carga.",
            optionC = "Sí, circulando por el centro del arco a baja velocidad.",
            correctOption = 1,
            explanation = "Todas las señales de limitación de longitud, anchura y altura prohíben el paso a los vehículos cuya dimensión total, incluida la carga, supere la indicada.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_8",
            lessonId = 12,
            statement = "En un tramo de carretera estrecho con gran pendiente (al menos 7% de inclinación) y sin señalizar, coinciden un camión que sube y un turismo que baja. ¿Quién tiene prioridad?",
            optionA = "El turismo que baja, por ser más ágil.",
            optionB = "El camión que sube, salvo que pudiera llegar antes a un apartadero.",
            optionC = "Siempre el vehículo más pesado.",
            correctOption = 1,
            explanation = "En tramos de gran pendiente (>= 7%) sin señalización, la preferencia corresponde al vehículo que circula en sentido ascendente, salvo si este pudiera llegar antes a un apartadero establecido al efecto.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_9",
            lessonId = 8,
            statement = "Un camión de MMA 7.500 kg sufre una avería que le obliga a circular a velocidad anormalmente reducida por una autovía, perturbando gravemente la circulación. ¿Por dónde deberá circular hasta la primera salida?",
            optionA = "Por el arcén derecho.",
            optionB = "Por el carril derecho, ya que los vehículos > 3.500 kg tienen prohibido circular por el arcén.",
            optionC = "Por el arcén izquierdo.",
            correctOption = 0,
            explanation = "Por razones de emergencia, todo vehículo (incluido un camión > 3.500 kg) que por avería circule a velocidad anormalmente reducida perturbando gravemente la circulación debe circular por el arcén derecho y abandonar la autovía en la primera salida.",
            isTrickQuestion = true,
            trickWarning = "¡Lee bien! La prohibición de arcén para > 3.500 kg es en circulación normal; por AVERÍA grave que perturbe el tráfico, sí debe usar el arcén derecho hasta la primera salida."
        ),
        QuestionEntity(
            id = "q_6_10",
            lessonId = 12,
            statement = "¿Qué indica la señal de peligro P-16a con una cifra '10%'?",
            optionA = "Fuerte pendiente descendente del 10%.",
            optionB = "Subida con fuerte pendiente del 10%.",
            optionC = "Peralte máximo de la curva del 10%.",
            correctOption = 0,
            explanation = "En la señal P-16a la inclinación desciende de izquierda a derecha (bajada peligrosa). En la P-16b asciende de izquierda a derecha (subida pronunciada).",
            isTrickQuestion = false
        ),

        // LECCIÓN 7: Mecánica, Frenos y Neumáticos (10 preguntas)
        QuestionEntity(
            id = "q_7_1",
            lessonId = 20,
            statement = "¿Cómo se previene principalmente el denominado 'efecto fading' al descender un puerto de montaña largo con un camión cargado?",
            optionA = "Bombeando rápida y repetidamente el pedal de freno.",
            optionB = "Utilizando marchas cortas junto con el freno motor y el ralentizador (retarder/intarder).",
            optionC = "Poniendo punto muerto para que no se caliente el motor.",
            correctOption = 1,
            explanation = "El efecto fading se produce por sobrecalentamiento de zapatas/pastillas al abusar del freno de servicio. Usar marchas cortas, freno motor y ralentizadores descarga al freno de servicio y mantiene su eficacia.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_2",
            lessonId = 20,
            statement = "En un sistema de frenos neumáticos de camión, ¿qué misión tiene el secador de aire?",
            optionA = "Refrigerar las zapatas de freno.",
            optionB = "Eliminar la humedad y el aceite del aire comprimido para evitar la corrosión y la congelación de las válvulas.",
            optionC = "Aumentar la presión máxima del turbo.",
            correctOption = 1,
            explanation = "El aire comprimido por el compresor contiene vapor de agua. El secador de aire absorbe esa humedad antes de que llegue a los calderines y válvulas, evitando averías por oxidación o hielo.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_3",
            lessonId = 20,
            statement = "Si durante la marcha cae peligrosamente la presión de aire en el circuito del freno de estacionamiento/emergencia de un camión con frenos neumáticos, ¿qué sucede?",
            optionA = "El camión se queda totalmente sin frenos.",
            optionB = "Los cilindros de muelle (acumuladores) actúan automáticamente y bloquean las ruedas.",
            optionC = "Solo funciona el freno delantero.",
            correctOption = 1,
            explanation = "En los frenos neumáticos modernos, el aire comprimido mantiene comprimidos los muelles del freno de emergencia; si la presión cae por debajo del umbral de seguridad, los muelles se expanden y frenan automáticamente el vehículo.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa mecánica! En el camión la falta total de aire NO deja el vehículo libre, sino que activa los muelles bloqueando las ruedas."
        ),
        QuestionEntity(
            id = "q_7_4",
            lessonId = 21,
            statement = "¿Cuál es la profundidad mínima legal del dibujo en la banda de rodadura de los neumáticos de un camión de MMA superior a 3.500 kg?",
            optionA = "1,0 milímetro.",
            optionB = "1,6 milímetros.",
            optionC = "3,0 milímetros.",
            correctOption = 1,
            explanation = "La profundidad mínima legal en los surcos principales de rodadura para camiones (> 3.500 kg) es de 1,6 mm, igual que para los turismos (aunque se recomienda sustituir antes por seguridad).",
            isTrickQuestion = true,
            trickWarning = "¡Muchos fallan marcando 2 mm o 3 mm por ser vehículo pesado! El mínimo legal es 1,6 mm."
        ),
        QuestionEntity(
            id = "q_7_5",
            lessonId = 21,
            statement = "Si un camión sufre un reventón en un neumático del eje delantero mientras circula a 80 km/h, ¿qué debe hacer el conductor?",
            optionA = "Pisar el freno a fondo inmediatamente para detenerse lo antes posible.",
            optionB = "Sujetar el volante con firmeza, no frenar bruscamente y reducir la velocidad usando el freno motor.",
            optionC = "Girar el volante hacia el lado contrario al reventón de golpe.",
            correctOption = 1,
            explanation = "Ante un reventón delantero, frenar de golpe provoca una pérdida total de control direccional. Hay que sujetar el volante con ambas manos con fuerza, soltar el acelerador y detenerse suavemente.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_6",
            lessonId = 20,
            statement = "¿Qué función cumple la válvula de protección de cuatro vías en el circuito neumático de frenado?",
            optionA = "Asegurar que, en caso de fuga en un circuito, el resto de circuitos independientes mantengan presión para seguir frenando.",
            optionB = "Regular la altura de la suspensión neumática en curvas.",
            optionC = "Lubricar las levas del freno de tambor.",
            correctOption = 0,
            explanation = "La válvula de cuatro vías distribuye el aire comprimido entre los distintos circuitos independientes (eje delantero, eje trasero, estacionamiento, auxiliares) y aísla el circuito averiado en caso de fuga.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_7",
            lessonId = 21,
            statement = "¿Por qué motivo es peligroso circular con una presión de inflado insuficiente en las ruedas gemelas (dobles) de un camión?",
            optionA = "Porque disminuye el consumo de combustible.",
            optionB = "Porque las paredes laterales de ambos neumáticos pueden rozarse entre sí, sobrecalentarse y provocar un reventón o incendio.",
            optionC = "Porque se bloquea el sistema ABS automáticamente.",
            correctOption = 1,
            explanation = "En ruedas gemelas, una rueda baja de presión se deforma más, llega a rozar con la rueda contigua generando fricción extrema, riesgo de reventón e incluso incendio del neumático.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_8",
            lessonId = 20,
            statement = "¿Qué ventaja ofrece el ralentizador hidráulico (retarder) respecto al freno de servicio en un camión?",
            optionA = "Detiene por completo el camión hasta 0 km/h en cualquier distancia.",
            optionB = "Permite mantener controlada la velocidad en pendientes descendentes sin desgaste ni calentamiento de los frenos de rueda.",
            optionC = "Sustituye al freno de estacionamiento.",
            correctOption = 1,
            explanation = "El retarder es un freno auxiliar continuo que absorbe energía mediante aceite en la transmisión; reduce la velocidad sin desgastar zapatas/discos, pero no inmoviliza el camión por completo.",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! El ralentizador NO detiene el vehículo a 0 km/h ni sustituye al freno de servicio en paradas totales."
        ),
        QuestionEntity(
            id = "q_7_9",
            lessonId = 21,
            statement = "¿Dónde debe comprobarse la presión de los neumáticos del camión?",
            optionA = "En caliente, justo tras recorrer 50 km en autopista.",
            optionB = "En frío, antes de iniciar la marcha.",
            optionC = "Solo cuando se observe que la rueda está visiblemente aplastada.",
            correctOption = 1,
            explanation = "La presión de inflado debe comprobarse siempre en frío; si se mide en caliente la presión es superior por dilatación del aire y no debe desinflarse salvo emergencia.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_10",
            lessonId = 20,
            statement = "¿Qué indica en el tablero el testigo de baja presión de aire en los calderines acompañado de aviso acústico?",
            optionA = "Que puede continuar circulando hasta llegar a destino.",
            optionB = "Que debe detener el vehículo de inmediato en lugar seguro, pues la capacidad de frenado está comprometida.",
            optionC = "Que el nivel de AdBlue es bajo.",
            correctOption = 1,
            explanation = "Si falta presión en los calderines del sistema neumático, existe riesgo inminente de fallo de frenado o bloqueo automático de los frenos de emergencia; hay que detenerse inmediatamente.",
            isTrickQuestion = false
        ),

        // LECCIÓN 8: Seguridad Vial, Alcohol y Emergencias (10 preguntas)
        QuestionEntity(
            id = "q_8_1",
            lessonId = 19,
            statement = "¿Cuál es la tasa máxima de alcoholemia permitida para el conductor de un camión de MMA superior a 3.500 kg con 10 años de experiencia?",
            optionA = "0,25 mg/l en aire espirado.",
            optionB = "0,15 mg/l en aire espirado.",
            optionC = "0,30 mg/l en aire espirado.",
            correctOption = 1,
            explanation = "Los conductores de vehículos destinados al transporte de mercancías con MMA superior a 3.500 kg tienen siempre una tasa máxima de 0,15 mg/l en aire espirado (0,30 g/l en sangre), sin importar su antigüedad.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa clásica! No confundas 0,30 g/l en SANGRE con 0,15 mg/l en AIRE espirado."
        ),
        QuestionEntity(
            id = "q_8_2",
            lessonId = 19,
            statement = "Un conductor de 19 años que ya posee el CAP ordinario y el permiso C conduce un camión de 12 toneladas. ¿Cuál es su tasa máxima de alcohol en aire espirado?",
            optionA = "0,0 mg/l por tener menos de 21 años.",
            optionB = "0,15 mg/l en aire espirado.",
            optionC = "0,25 mg/l en aire espirado.",
            correctOption = 1,
            explanation = "La tasa 0,0 mg/l aplica a conductores menores de 18 años. Con 19 años conduciendo un camión > 3.500 kg, su tasa máxima es de 0,15 mg/l en aire espirado.",
            isTrickQuestion = true,
            trickWarning = "¡Ojo a la edad! La tasa 0,0 es para menores de 18 años, no menores de 21."
        ),
        QuestionEntity(
            id = "q_8_3",
            lessonId = 14,
            statement = "¿Cómo influye en la estabilidad del camión colocar la mercancía más pesada en la parte superior de la caja?",
            optionA = "Mejora el agarre en frenadas.",
            optionB = "Eleva el centro de gravedad y aumenta gravemente el riesgo de vuelco en las curvas.",
            optionC = "Reduce el desgaste de los neumáticos delanteros.",
            correctOption = 1,
            explanation = "La carga pesada debe ir en el suelo de la caja y lo más centrada posible; elevarla sube el centro de gravedad y multiplica el riesgo de vuelco lateral.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_4",
            lessonId = 22,
            statement = "Para practicar una conducción eficiente con un camión moderno, ¿en qué zona del cuentarrevoluciones conviene mantener el motor?",
            optionA = "En la zona roja para tener máxima potencia.",
            optionB = "En la zona verde, donde el motor entrega su par máximo con mínimo consumo.",
            optionC = "Por debajo del ralentí en las bajadas.",
            correctOption = 1,
            explanation = "La zona verde indica el régimen óptimo de par motor y menor consumo específico de combustible; mantener ahí las revoluciones reduce gasto y emisiones.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_5",
            lessonId = 22,
            statement = "¿Es obligatorio llevar al menos un extintor de incendios en un camión de 9.000 kg de MMA?",
            optionA = "No, solo si transporta mercancías peligrosas.",
            optionB = "Sí, todo vehículo de transporte de mercancías de MMA superior a 3.500 kg debe llevar dotación de extintores homologados.",
            optionC = "Solo en recorridos internacionales.",
            correctOption = 1,
            explanation = "Todos los vehículos a motor y conjuntos destinados al transporte de mercancías con MMA > 3.500 kg están obligados a llevar equipo homologado de extinción de incendios acorde a su MMA.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_6",
            lessonId = 22,
            statement = "Si un camión sufre una avería en carretera de noche y el conductor debe bajar a la calzada para revisar una rueda, ¿cuándo debe ponerse el chaleco reflectante?",
            optionA = "Una vez haya bajado y rodeado la cabina.",
            optionB = "Antes de salir de la cabina del vehículo.",
            optionC = "Solo si no lleva encendida la luz de emergencia.",
            correctOption = 1,
            explanation = "El chaleco reflectante de alta visibilidad debe llevarse guardado en la cabina y ponerse SIEMPRE antes de salir del vehículo a la calzada o arcén.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_7",
            lessonId = 22,
            statement = "Al atacar un conato de incendio en los frenos o neumáticos de un camión con un extintor portátil, ¿hacia dónde debe dirigirse el chorro del agente extintor?",
            optionA = "A la parte más alta de las llamas.",
            optionB = "A la base de las llamas haciendo un barrido en zigzag.",
            optionC = "Directamente sobre el depósito de combustible cerrado.",
            correctOption = 1,
            explanation = "Para extinguir un fuego eficazmente hay que situarse a favor del viento (de espaldas al viento) y dirigir el agente extintor a la base de las llamas realizando un movimiento en zigzag.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_8",
            lessonId = 19,
            statement = "El viento lateral fuerte que sopla de forma racheada afecta de manera muy peligrosa a los camiones con caja cerrada (furgón). ¿Por qué?",
            optionA = "Porque su gran superficie lateral ofrece mucha resistencia aerodinámica y puede desviar o volcar el vehículo.",
            optionB = "Porque enfría en exceso el motor.",
            optionC = "Porque bloquea la dirección asistida.",
            correctOption = 0,
            explanation = "Un camión con caja cerrada o lona ofrece efecto vela frente al viento lateral racheado, especialmente si circula vacío (poco peso para contrarrestar). Debe reducirse la velocidad y sujetar el volante con firmeza.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_9",
            lessonId = 22,
            statement = "En un accidente con heridos inconscientes dentro de otro vehículo, ¿debe retirarse el casco a un motorista o mover al herido por precaución?",
            optionA = "Sí, siempre para que respire mejor.",
            optionB = "No, salvo peligro inminente de incendio, explosión o asfixia; hay que seguir el orden PAS (Proteger, Avisar, Socorrer).",
            optionC = "Sí, darle agua inmediatamente.",
            correctOption = 1,
            explanation = "Nunca se debe mover a un herido ni quitar el casco a un motorista accidentado (salvo riesgo vital inmediato o personal sanitario especializado), para evitar agravar lesiones medulares.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_10",
            lessonId = 17,
            statement = "¿Cuál es el efecto principal de circular con la presión incorrecta o el tacógrafo manipulado respecto a la responsabilidad administrativa?",
            optionA = "Solo amonestación verbal en el primer año.",
            optionB = "La manipulación del tacógrafo constituye infracción muy grave con multa elevada, pérdida de puntos e inmovilización del vehículo.",
            optionC = "Únicamente afecta al seguro en caso de robo.",
            correctOption = 1,
            explanation = "Manipular el tacógrafo o el limitador de velocidad es una infracción muy grave sancionada con multas elevadas, pérdida de 6 puntos del permiso y la inmovilización inmediata del vehículo.",
            isTrickQuestion = false
        )
    )
}
