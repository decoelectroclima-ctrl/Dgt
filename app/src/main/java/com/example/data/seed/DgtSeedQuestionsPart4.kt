package com.example.data.seed

import com.example.data.model.QuestionEntity

object DgtSeedQuestionsPart4 {

    fun questions(): List<QuestionEntity> = listOf(
        // LECCIÓN 5 EXTRA: Carga, Estiba y Señales V (10 preguntas nuevas)
        QuestionEntity(
            id = "q_5_11",
            lessonId = 7,
            statement = "Si un camión transporta una carga indivisible que sobresale por detrás 2 metros y circula durante el día con buena visibilidad, ¿qué señalización debe llevar?",
            optionA = "Únicamente una luz roja en el extremo.",
            optionB = "El panel V-20 de franjas diagonales rojas y blancas (sin necesidad de encender la luz roja de día).",
            optionC = "Un trapo rojo colgado del extremo de la carga.",
            correctOption = 1,
            explanation = "Siempre que la carga sobresalga por detrás debe llevar el panel V-20 homologado (nunca un trapo rojo). La luz roja trasera adicional solo es obligatoria entre la puesta y la salida del sol o con visibilidad reducida.",
            isTrickQuestion = true,
            trickWarning = "¡El trapo rojo está prohibido desde hace décadas! Siempre panel homologado V-20."
        ),
        QuestionEntity(
            id = "q_5_12",
            lessonId = 5,
            statement = "¿Qué indica la señal V-6 colocada en la parte posterior de un camión rígido o conjunto?",
            optionA = "Vehículo con carga peligrosa.",
            optionB = "Vehículo o conjunto de vehículos de longitud superior a 12 metros.",
            optionC = "Vehículo lento que no supera los 40 km/h.",
            correctOption = 1,
            explanation = "La señal V-6 (una placa larga o dos placas amarillas reflectantes con borde rojo) indica que el vehículo o conjunto supera los 12 metros de longitud.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_13",
            lessonId = 7,
            statement = "¿Cómo se identifica en carretera un camión que transporta mercancías que producen polvo o pueden caer sobre la calzada (áridos, arena, escombros)?",
            optionA = "Debe cubrir la carga total y eficazmente con lonas o dispositivos adecuados para evitar caídas y dispersión.",
            optionB = "Basta con regar la arena antes de salir.",
            optionC = "Puede llevarla descubierta si no supera la altura de la cartola.",
            correctOption = 0,
            explanation = "Las materias que puedan producir polvo o caer deben ir totalmente cubiertas de forma eficaz (toldo o lona) para no ensuciar ni poner en peligro a otros usuarios.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_14",
            lessonId = 7,
            statement = "¿Qué ocurre si la carga transportada oculta parcialmente la placa de matrícula trasera o los catadióptricos del camión?",
            optionA = "Está permitido si se coloca el panel V-20.",
            optionB = "Está totalmente prohibido: la carga no puede ocultar los dispositivos de alumbrado, señalización luminosa ni placas obligatorias.",
            optionC = "Se permite solo en trayectos urbanos.",
            correctOption = 1,
            explanation = "La carga nunca puede ocultar las luces, reflectantes, placas de matrícula ni distintivos obligatorios del vehículo; si fuera necesario, deben duplicarse en un soporte exterior homologado.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_15",
            lessonId = 14,
            statement = "En un camión estacionado en una pendiente ascendente pronunciada con bordillo, ¿hacia dónde deben quedar orientadas las ruedas delanteras?",
            optionA = "Hacia el bordillo.",
            optionB = "Hacia el centro de la calzada.",
            optionC = "Indiferentemente en cualquier posición.",
            correctOption = 1,
            explanation = "En subida con bordillo, las ruedas directrices se giran hacia el centro de la calzada: si el camión retrocediera, la parte trasera de las ruedas delanteras chocaría contra el bordillo frenando la caída.",
            isTrickQuestion = true,
            trickWarning = "¡No confundas subida y bajada! Bajada = hacia el bordillo. Subida = hacia el centro de la calzada."
        ),
        QuestionEntity(
            id = "q_5_16",
            lessonId = 7,
            statement = "Un camión mide 6 metros de largo y transporta palés de ladrillos (carga divisible). ¿Cuánto pueden sobresalir por la parte trasera?",
            optionA = "Hasta 3 metros con panel V-20.",
            optionB = "Nada (0 metros): las cargas divisibles no pueden sobresalir de la proyección en planta del camión.",
            optionC = "Hasta un 10% de la longitud.",
            correctOption = 1,
            explanation = "Los límites de 2 m delante / 3 m detrás (en vehículos > 5 m) aplican EXCLUSIVAMENTE a cargas indivisibles. Las cargas divisibles (cajas, palés, sacos) jamás pueden sobresalir.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa habitual! Si la carga es divisible (ladrillos, cajas, palés), NO puede sobresalir ni un centímetro."
        ),
        QuestionEntity(
            id = "q_5_17",
            lessonId = 16,
            statement = "¿Qué significa una placa rectangular de color naranja con dos números negros en la parte delantera y trasera de un camión?",
            optionA = "Que transporta mercancías perecederas (ATP).",
            optionB = "Que transporta mercancías peligrosas (ADR): el número superior indica el peligro y el inferior el número ONU de la materia.",
            optionC = "Que es un vehículo de más de 12 metros.",
            correctOption = 1,
            explanation = "El panel naranja identifica el transporte de mercancías peligrosas (ADR); si lleva cifras, la superior es el código de peligro y la inferior el código ONU del producto.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_18",
            lessonId = 14,
            statement = "¿Cuántos calzos adecuados a sus dimensiones debe llevar como mínimo un camión de MMA superior a 3.500 kg si su MMA no excede de determinado umbral o está obligado por normativa?",
            optionA = "Al menos un calzo adecuado (y utilizarlos al estacionar en pendiente sensible).",
            optionB = "Ninguno, los calzos solo son obligatorios para autobuses.",
            optionC = "Siempre cuatro calzos de acero.",
            correctOption = 0,
            explanation = "Los camiones de MMA > 3.500 kg deben ir provistos de calzos adecuados y utilizarlos obligatoriamente para inmovilizar el vehículo al estacionar en pendiente sensible.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_5_19",
            lessonId = 7,
            statement = "En un vehículo de mercancías de más de 5 metros de longitud, si la carga indivisible sobresale 1,5 metros por delante de día, ¿es obligatorio colocar el panel V-20 en la parte delantera?",
            optionA = "Sí, V-20 delante y detrás siempre.",
            optionB = "No, el panel V-20 solo es obligatorio para la carga que sobresale por detrás; por delante solo se exige luz blanca de noche o con baja visibilidad.",
            optionC = "Sí, un panel V-20 verde en la parte delantera.",
            correctOption = 1,
            explanation = "La señal V-20 se coloca exclusivamente en la extremidad posterior de la carga sobresaliente. Por la parte delantera solo se señaliza de noche o con visibilidad reducida mediante una luz blanca.",
            isTrickQuestion = true,
            trickWarning = "¡Ojo! No existe señal V-20 delantera; solo se señaliza por detrás (y luz blanca delante de noche)."
        ),
        QuestionEntity(
            id = "q_5_20",
            lessonId = 14,
            statement = "¿Dónde debe situarse preferentemente la carga pesada dentro de la caja del camión?",
            optionA = "Lo más atrás posible junto a las puertas traseras.",
            optionB = "Lo más baja posible, repartida uniformemente sobre la superficie y centrada entre los ejes para mantener estable el centro de gravedad.",
            optionC = "Apoyada totalmente sobre el eje delantero para tener más dirección.",
            correctOption = 1,
            explanation = "Concentrar peso en el extremo trasero descarga el eje delantero (pérdida de dirección) y sobrecarga el eje trasero. Lo correcto es repartir el peso bajo y centrado entre ejes sin superar la carga por eje.",
            isTrickQuestion = false
        ),

        // LECCIÓN 6 EXTRA: Señales Específicas y Circulación (10 preguntas nuevas)
        QuestionEntity(
            id = "q_6_11",
            lessonId = 13,
            statement = "En una señal circular de prohibición aparece la cifra '4,5 t' sobre un eje de dos ruedas (R-202). Su camión tiene una MMA total de 12 toneladas, pero su eje trasero pesa 5 toneladas en carga. ¿Puede pasar?",
            optionA = "Sí, porque la señal solo afecta a remolques.",
            optionB = "No, la señal R-202 prohíbe el paso si la masa sobre CUALQUIER eje supera la cifra indicada (4,5 t).",
            optionC = "Sí, si la media de sus dos ejes es inferior a 4,5 t.",
            correctOption = 1,
            explanation = "La señal R-202 limita la masa máxima por eje: ningún eje individual del camión puede superar las 4,5 toneladas en ese punto.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_12",
            lessonId = 13,
            statement = "¿Qué prohíbe exactamente la señal circular de prohibición con dos flechas horizontales enfrentadas y la cifra '2,30 m' (R-204)?",
            optionA = "El paso a vehículos cuya anchura total, incluida la carga, supere los 2,30 metros.",
            optionB = "El paso a vehículos de longitud superior a 2,30 metros.",
            optionC = "La circulación con espejos retrovisores desplegados únicamente.",
            correctOption = 0,
            explanation = "La señal R-204 prohíbe el paso a los vehículos cuya anchura máxima, incluida la carga (y superestructura), supere la indicada.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_13",
            lessonId = 13,
            statement = "La señal R-203 muestra un camión alargado con una cifra '10 m'. Su camión rígido mide 9,50 m, pero lleva una carga indivisible que sobresale 1,50 m por detrás (total 11 m). ¿Puede pasar?",
            optionA = "Sí, porque la longitud del vehículo sin carga es de 9,50 m.",
            optionB = "No, porque la limitación de longitud de R-203 incluye la carga (11 m > 10 m).",
            optionC = "Sí, si lleva puesto el panel V-20.",
            correctOption = 1,
            explanation = "La señal R-203 limita la longitud total del vehículo o conjunto INCLUIDA su carga. Al medir 11 m totales, supera los 10 m permitidos.",
            isTrickQuestion = true,
            trickWarning = "¡Regla fija! Todas las señales de dimensiones (R-203, R-204, R-205) incluyen la carga."
        ),
        QuestionEntity(
            id = "q_6_14",
            lessonId = 8,
            statement = "Un camión rígido de 18 toneladas circula por una autovía de 3 carriles por sentido fuera de poblado. ¿Puede adelantar a otro camión que va por el carril derecho utilizando el segundo carril?",
            optionA = "No, los camiones > 3.500 kg tienen prohibido adelantar en autovía.",
            optionB = "Sí, puede usar el carril derecho y el inmediato (2º carril) para adelantar, teniendo prohibido pasar al 3º carril.",
            optionC = "Sí, y también el 3º carril si va más rápido.",
            correctOption = 1,
            explanation = "Los camiones > 3.500 kg y conjuntos > 7 m tienen prohibido usar el 3º carril y sucesivos fuera de poblado, pero SÍ pueden utilizar el 2º carril (inmediato al derecho) para adelantar o cuando las circunstancias del tráfico lo aconsejen.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_15",
            lessonId = 8,
            statement = "Al circular con un camión de 10 metros de largo por una vía urbana con dos carriles por sentido delimitados por marcas longitudinales, ¿qué carril debe utilizar?",
            optionA = "Siempre obligatoriamente el carril derecho.",
            optionB = "El carril que mejor convenga a su destino en vías urbanas con carriles delimitados.",
            optionC = "Solo el carril izquierdo.",
            correctOption = 1,
            explanation = "En calzadas urbanas con al menos dos carriles reservados para el mismo sentido delimitados por marcas longitudinales, los conductores (incluidos los de camiones) pueden circular por el carril que mejor convenga a su destino.",
            isTrickQuestion = true,
            trickWarning = "¡Diferencia clave ciudad vs carretera! La prohibición del 3º carril es FUERA DE POBLADO; en ciudad con carriles pintados usas el que mejor convenga a tu destino."
        ),
        QuestionEntity(
            id = "q_6_16",
            lessonId = 8,
            statement = "¿Qué indica la señal rectangular azul S-15a o S-15b con la inscripción de un camión y flechas hacia un carril?",
            optionA = "Obligación de desviarse por la siguiente salida.",
            optionB = "Preseñalización de bifurcación o carril adicional/reservado para vehículos lentos o camiones.",
            optionC = "Prohibición de circular por toda la autovía.",
            correctOption = 1,
            explanation = "Las señales cuadradas/rectangulares azules son informativas o de indicación de carriles (como bifurcación o carril para vehículos lentos), nunca prohibiciones.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_17",
            lessonId = 13,
            statement = "¿Qué prohíbe la señal R-301 con '80' y un panel complementario debajo con el dibujo de un camión?",
            optionA = "Prohíbe circular a más de 80 km/h únicamente a los vehículos de mercancías (camiones y furgones).",
            optionB = "Obliga a todos los camiones a ir a 80 km/h como mínimo.",
            optionC = "Prohíbe el paso a camiones de más de 80 toneladas.",
            correctOption = 0,
            explanation = "El panel complementario S-860 con silueta de camión bajo una señal R-301 indica que el límite máximo de velocidad de 80 km/h afecta exclusivamente a los vehículos de transporte de mercancías.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_18",
            lessonId = 11,
            statement = "¿Cómo debe realizar un camión de 12 metros un giro cerrado a la derecha en una calle estrecha urbana?",
            optionA = "Pegándose totalmente al bordillo derecho antes de iniciar el giro.",
            optionB = "Abriéndose ligeramente hacia la izquierda (si es seguro y sin sorprender) o avanzando más antes de girar para evitar que las ruedas traseras suban a la acera, vigilando los espejos.",
            optionC = "Realizando el giro dando marcha atrás.",
            correctOption = 1,
            explanation = "Por la mayor batalla del camión, el eje trasero recorta la trayectoria interior del giro; el conductor debe abrir la trayectoria lo necesario vigilando ambos lados para no invadir la acera ni golpear con el voladizo trasero.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_19",
            lessonId = 13,
            statement = "¿Qué indica una señal circular azul (R-407 / obligación) con la silueta de un camión?",
            optionA = "Calzada obligatoria para automóviles excepto camiones.",
            optionB = "Calzada o vía reservada obligatoriamente para vehículos de mercancías (camiones).",
            optionC = "Prohibición de entrada a camiones.",
            correctOption = 1,
            explanation = "Las señales circulares de fondo azul con pictograma blanco son de OBLIGACIÓN: obligan a los camiones a circular por esa vía o carril reservado.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_6_20",
            lessonId = 10,
            statement = "Un camión de 8.000 kg circula detrás de otro camión de igual masa en una carretera convencional de un carril por sentido donde está permitido adelantar. ¿Qué distancia mínima debe dejar si no va a adelantar?",
            optionA = "25 metros.",
            optionB = "50 metros.",
            optionC = "100 metros.",
            correctOption = 1,
            explanation = "Todos los vehículos de MMA > 3.500 kg (o > 10 m de largo) deben mantener al menos 50 metros respecto al vehículo precedente cuando no pretendan adelantar.",
            isTrickQuestion = false
        ),

        // LECCIÓN 7 EXTRA: Mecánica, Frenos y Neumáticos (10 preguntas nuevas)
        QuestionEntity(
            id = "q_7_11",
            lessonId = 20,
            statement = "En un camión antiguo sin secador de aire automático, ¿qué mantenimiento periódico debe realizarse en los calderines?",
            optionA = "Purgado frecuente para evacuar el agua y aceite condensados en el fondo del calderín.",
            optionB = "Llenarlos con líquido de frenos DOT-4.",
            optionC = "Sustituir los calderines cada 5.000 km.",
            correctOption = 0,
            explanation = "El aire comprimido condensa humedad que se acumula en los calderines; si no hay secador automático, deben purgarse tirando de las válvulas inferiores para evitar corrosión o hielo en el circuito.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_12",
            lessonId = 20,
            statement = "¿Qué ventaja principal aporta el sistema EBS (Sistema de Frenado Electrónico) frente al freno neumático convencional en camiones?",
            optionA = "Reduce el tiempo de respuesta de los frenos traseros y distribuye electrónicamente la fuerza de frenado según la carga de cada eje.",
            optionB = "Elimina por completo la necesidad de aire comprimido.",
            optionC = "Impide que el camión necesite pastillas o zapatas.",
            correctOption = 0,
            explanation = "En el EBS la señal del pedal viaja electrónicamente casi al instante hasta las válvulas moduladoras de cada eje, acortando la distancia de frenado y equilibrando el desgaste según la carga.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_13",
            lessonId = 20,
            statement = "¿Cuál es el objetivo del sistema ABS en un camión?",
            optionA = "Aumentar la velocidad punta en bajadas.",
            optionB = "Evitar el bloqueo de las ruedas durante una frenada de emergencia para conservar la capacidad de dirección y estabilidad.",
            optionC = "Sustituir al ralentizador hidráulico.",
            correctOption = 1,
            explanation = "El ABS impide que las ruedas queden bloqueadas patinando sobre el asfalto, permitiendo al conductor mantener el control direccional del volante mientras frena a fondo.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_14",
            lessonId = 21,
            statement = "¿Qué significa la inscripción '11 R 22.5' en el flanco de un neumático de camión?",
            optionA = "Que soporta 11 toneladas y caduca en el año 22.",
            optionB = "Anchura nominal en pulgadas (11), construcción radial (R) y diámetro de llanta de 22,5 pulgadas.",
            optionC = "Presión máxima de inflado de 11 bares.",
            correctOption = 1,
            explanation = "En neumáticos de camión: el primer número indica la anchura nominal (11 pulgadas o en mm como 315/80), la 'R' construcción Radial y '22.5' el diámetro interior de la llanta en pulgadas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_15",
            lessonId = 20,
            statement = "Para utilizar con máxima eficacia el freno motor (mariposa en el escape) en un camión diésel, ¿qué conviene hacer?",
            optionA = "Pisar el embrague mientras actúa el freno motor.",
            optionB = "No pisar el embrague ni el acelerador y llevar el motor a un régimen alto de revoluciones (sin entrar en la zona roja).",
            optionC = "Circular en punto muerto.",
            correctOption = 1,
            explanation = "El freno motor actúa reteniendo los gases de escape dentro del cilindro y transmitiendo la retención a las ruedas a través de la transmisión; si se pisa el embrague o se pone punto muerto, deja de retener el camión.",
            isTrickQuestion = true,
            trickWarning = "¡Error frecuente! Si pisas el embrague desconectas el motor de las ruedas y pierdes toda la retención del freno motor."
        ),
        QuestionEntity(
            id = "q_7_16",
            lessonId = 21,
            statement = "¿Qué consecuencias tiene circular con una presión excesiva (sobreinflado) en los neumáticos de un camión?",
            optionA = "Desgaste prematuro por los bordes laterales.",
            optionB = "Desgaste rápido en la zona central de la banda de rodadura, menor superficie de contacto y mayor riesgo de reventón por impactos.",
            optionC = "Aumento de la adherencia en suelo mojado.",
            correctOption = 1,
            explanation = "El exceso de presión abomba el centro del neumático provocando desgaste central prematuro, rebote de la suspensión, menor agarre y menor capacidad para absorber baches.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_17",
            lessonId = 21,
            statement = "¿Para qué sirve el sistema AdBlue (urea automotriz) en los motores diésel modernos Euro VI de los camiones?",
            optionA = "Para aumentar la potencia mezclándolo directamente con el gasóleo en el mismo depósito.",
            optionB = "Para reducir drásticamente las emisiones contaminantes de óxidos de nitrógeno (NOx) en el catalizador SCR (lleva su propio depósito separado).",
            optionC = "Para refrigerar la caja de cambios.",
            correctOption = 1,
            explanation = "El AdBlue se almacena en un depósito independiente (tapón azul) y se inyecta en el tubo de escape (sistema SCR) para transformar los nocivos óxidos de nitrógeno en nitrógeno y vapor de agua.",
            isTrickQuestion = true,
            trickWarning = "¡Nunca se mezcla con el gasóleo! Lleva depósito propio independiente para el sistema SCR."
        ),
        QuestionEntity(
            id = "q_7_18",
            lessonId = 21,
            statement = "¿Qué ocurre si se queda totalmente vacío el depósito de AdBlue en un camión Euro VI?",
            optionA = "El motor funciona exactamente igual pero consume un 2% más.",
            optionB = "El sistema electrónico limita progresivamente la potencia del motor y, tras detener el vehículo, puede impedir un nuevo arranque hasta rellenar AdBlue.",
            optionC = "Se enciende únicamente la luz de cruce.",
            correctOption = 1,
            explanation = "Por normativa anticontaminación, si se agota el AdBlue el vehículo reduce su par/velocidad y bloquea el siguiente arranque del motor hasta reponer el nivel.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_19",
            lessonId = 21,
            statement = "¿Qué ventajas aporta la suspensión neumática en los camiones modernos?",
            optionA = "Mantiene constante la altura de la carrocería con independencia de la carga, protege la mercancía y reduce el deterioro del firme.",
            optionB = "Elimina la necesidad de frenos en el eje trasero.",
            optionC = "Permite superar la altura máxima de 4,50 metros en túneles.",
            correctOption = 0,
            explanation = "La suspensión neumática regula automáticamente la presión de los fuelles de aire manteniendo estable la altura al suelo, facilitando además la nivelación en muelles de carga.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_7_20",
            lessonId = 21,
            statement = "¿Puede montarse un neumático recauchutado o reesculturado (regroovable) en un camión?",
            optionA = "Nunca están permitidos en España.",
            optionB = "Sí, los neumáticos reesculturados están autorizados en vehículos pesados si indican en el flanco 'REGROOVABLE' (aunque nunca en el eje direccional delantero como buena práctica/seguridad y respetando homologación).",
            optionC = "Solo en las ruedas delanteras directrices.",
            correctOption = 1,
            explanation = "El reesculturado solo puede hacerse en neumáticos diseñados expresamente por el fabricante con la marca 'REGROOVABLE', evitando hacerlo en el eje direccional delantero por seguridad.",
            isTrickQuestion = false
        ),

        // LECCIÓN 8 EXTRA: Seguridad Vial, Alcohol y Emergencias (10 preguntas nuevas)
        QuestionEntity(
            id = "q_8_11",
            lessonId = 19,
            statement = "Un conductor de camión de 14 toneladas da 0,18 mg/l en aire espirado en un control preventivo. ¿Supera la tasa permitida?",
            optionA = "No, porque el límite general es 0,25 mg/l.",
            optionB = "Sí, porque para camiones > 3.500 kg la tasa máxima permitida es 0,15 mg/l en aire espirado.",
            optionC = "Solo si tiene menos de dos años de antigüedad en el permiso.",
            correctOption = 1,
            explanation = "Para vehículos de transporte de mercancías > 3.500 kg el límite es siempre 0,15 mg/l en aire espirado (0,18 mg/l ya constituye positivo sancionable).",
            isTrickQuestion = true,
            trickWarning = "¡No apliques el 0,25 mg/l de turismos! Con camión > 3.500 kg el tope siempre es 0,15 mg/l."
        ),
        QuestionEntity(
            id = "q_8_12",
            lessonId = 22,
            statement = "¿Cómo se conoce el peligroso fenómeno que ocurre cuando al frenar o girar en firme deslizante el eje trasero patina lateralmente adelantando a la parte delantera o bloqueando la trayectoria?",
            optionA = "Efecto aquaplaning únicamente.",
            optionB = "Derrape o pérdida de estabilidad direccional (y efecto tijera si lleva remolque/semirremolque).",
            optionC = "Efecto fading térmico.",
            correctOption = 1,
            explanation = "El bloqueo o pérdida de adherencia del eje trasero provoca derrape (sobreviraje) y en conjuntos articulados el peligroso efecto tijera; el ABS/ESP ayudan a evitarlo.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_13",
            lessonId = 19,
            statement = "Al circular con un camión por una glorieta o rotonda, ¿dónde tienen mayor riesgo los ciclistas y motoristas respecto al ángulo muerto?",
            optionA = "Justo delante de la luna panorámica.",
            optionB = "En el lateral derecho de la cabina y caja (ángulo muerto derecho), especialmente cuando el camión gira a la derecha.",
            optionC = "Detrás del eje trasero a 20 metros.",
            correctOption = 1,
            explanation = "El ángulo muerto del lado derecho es el más crítico en vehículos pesados al girar a la derecha en intersecciones y glorietas; hay que comprobar siempre los espejos de proximidad (clase V) y gran angular (clase IV).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_14",
            lessonId = 22,
            statement = "¿Qué debe comprobar antes de iniciar la marcha si el camión ha permanecido estacionado durante la noche?",
            optionA = "Únicamente que haya combustible.",
            optionB = "Dar una vuelta alrededor del camión inspeccionando neumáticos, luces, matrícula, sujeción de la carga/lona, ausencia de fugas y que no haya personas u obstáculos cerca.",
            optionC = "Solo encender la radio y el GPS.",
            correctOption = 1,
            explanation = "La inspección visual perimetral previa ('walk-around check') detecta pinchazos, pérdidas de aire/aceite, puertas mal cerradas u obstáculos bajos en ángulos muertos antes de mover las 18+ toneladas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_15",
            lessonId = 22,
            statement = "Para ahorrar combustible en la conducción de un camión moderno al acercarse a una rotonda o semáforo en rojo con pendiente suave favorable, ¿qué técnica es más eficiente?",
            optionA = "Poner punto muerto para no frenar el camión.",
            optionB = "Dejar de acelerar con una marcha engranada aprovechando la inercia (corte de inyección = consumo cero).",
            optionC = "Reducir bruscamente hasta 1ª velocidad desde 70 km/h.",
            correctOption = 1,
            explanation = "Con una marcha metida sin pisar el acelerador, la gestión electrónica corta el suministro de combustible (consumo 0,0 l/100 km) y conserva el freno motor; en punto muerto consume combustible al ralentí y se pierde seguridad.",
            isTrickQuestion = true,
            trickWarning = "¡Trampa ecológica! En punto muerto SÍ gasta combustible (ralentí); con marcha engranada sin acelerar el consumo es CERO."
        ),
        QuestionEntity(
            id = "q_8_16",
            lessonId = 19,
            statement = "¿Qué efecto tiene la fatiga acumulada al volante de un camión de gran tonelaje?",
            optionA = "Mejora la concentración nocturna.",
            optionB = "Aumenta el tiempo de reacción, provoca microsueños y reduce la percepción de riesgos y señales.",
            optionC = "Reduce la distancia de frenado.",
            correctOption = 1,
            explanation = "La fatiga y el sueño multiplican el tiempo de reacción y causan microsueños de varios segundos (a 90 km/h un camión recorre 25 metros cada segundo sin control).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_17",
            lessonId = 19,
            statement = "A 90 km/h, ¿cuántos metros recorre aproximadamente un camión durante 1 segundo de distracción o tiempo de reacción?",
            optionA = "Unos 10 metros.",
            optionB = "Unos 25 metros.",
            optionC = "Unos 50 metros.",
            correctOption = 1,
            explanation = "90 km/h equivale a 90 / 3,6 = 25 metros por segundo. Mirar el móvil o distraerse 3 segundos supone recorrer 75 metros completamente a ciegas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_18",
            lessonId = 22,
            statement = "En un incendio en el compartimento del motor de un camión, ¿cómo debe abrirse el capó o calandra para usar el extintor?",
            optionA = "Abrirlo de golpe completamente antes de preparar el extintor.",
            optionB = "Preparar primero el extintor y entreabrir mínimamente lo justo para introducir la boquilla, evitando aportar aire brusco que avive las llamas.",
            optionC = "Echar cubos de agua directamente sobre el alternador encendido.",
            correctOption = 1,
            explanation = "Si abres el capó de golpe entra mucho oxígeno y se produce una llamarada violenta. Hay que tener el extintor listo y abrir solo una rendija para descargar el agente extintor.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_19",
            lessonId = 10,
            statement = "¿A qué distancia mínima del borde derecho de la calzada debe colocarse la señal luminosa V-16 o señalizarse un camión detenido en túnel por avería?",
            optionA = "En túneles se enciende la luz de emergencia y de posición, colocando además el dispositivo V-16 en el punto más alto del techo y acudiendo al refugio o teléfono SOS.",
            optionB = "Se apagan todas las luces para no deslumbrar.",
            optionC = "Se deja el motor en marcha y se permanece dentro de la cabina.",
            correctOption = 0,
            explanation = "En avería dentro de túnel: encender emergencia y posición, parar lo más a la derecha posible (o en apartadero), apagar el motor si hay humo/incendio y usar el poste SOS / salida de emergencia.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_8_20",
            lessonId = 21,
            statement = "¿Está permitido circular con un camión de MMA superior a 3.500 kg por una vía con señal de obligatoriedad de cadenas para nieve sin llevarlas colocadas cuando está nevando?",
            optionA = "Sí, porque el peso del camión ya da suficiente agarre.",
            optionB = "No, los camiones deben utilizar cadenas (o neumáticos de invierno homologados) en las ruedas motrices cuando sea obligatorio.",
            optionC = "Solo deben ponerlas en el eje delantero no motriz.",
            correctOption = 1,
            explanation = "Cuando es obligatorio el uso de cadenas o neumáticos de invierno, ningún vehículo puede continuar sin ellos; en un camión las cadenas deben colocarse al menos en las ruedas del eje motriz.",
            isTrickQuestion = false
        )
    )
}
