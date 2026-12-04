package com.example.data.seed

object DgtAudioGuidesPart2 {

    fun guides(): List<LessonAudioGuide> = listOf(
        // LECCIÓN 9
        LessonAudioGuide(
            lessonId = 9,
            estimatedAudioMinutes = 6,
            overview = "Clase en audio sobre todos los límites de velocidad genéricos del camión: autopistas (90/80/60), convencionales (80), ciudad y ADR (-10).",
            sections = listOf(
                AudioSection(
                    title = "1. Autopistas y autovías fuera y dentro de poblado",
                    spokenText = "Bienvenido al Tema 9, los límites de velocidad específicos del camión. En autopistas y autovías fuera de poblado, un camión rígido o tractocamión sin remolque de más de tres mil quinientos kilos tiene un límite máximo genérico de noventa kilómetros por hora y un mínimo de sesenta kilómetros por hora. ¡Ojo a la gran trampa! Si ese mismo camión engancha cualquier remolque o semirremolque, incluso un remolque ligero de setecientos cincuenta kilos o menos, su velocidad máxima en autopista y autovía baja de golpe a ochenta kilómetros por hora. Y si la autopista o autovía discurre DENTRO de poblado, el límite genérico para todos es de ochenta kilómetros por hora, salvo que una señal fije otro distinto."
                ),
                AudioSection(
                    title = "2. Carreteras convencionales: 80 km/h siempre",
                    spokenText = "En carreteras convencionales fuera de poblado, la norma actual tras la reforma DGT es facilísima para camiones: la velocidad máxima genérica es de ochenta kilómetros por hora en TODAS las carreteras convencionales, tanto si tienen arcén ancho pavimentado de uno coma cinco metros o más como si no tienen arcén, y tanto si tienen dos carriles como si tienen separación física de sentidos. La única forma de subir de ochenta en convencional sería para turismos con separación física y señal expresa, pero para camiones el tope en convencional sigue siendo ochenta kilómetros por hora, con velocidad mínima de la mitad de la genérica, es decir, cuarenta kilómetros por hora."
                ),
                AudioSection(
                    title = "3. Travesías y vías urbanas: 50, 30 y 20 km/h",
                    spokenText = "Entramos en zona urbana. En travesías, que son los tramos de carretera que atraviesan un poblado, la velocidad máxima genérica es de cincuenta kilómetros por hora. En vías urbanas ordinarias rigen los tres límites vigentes: cincuenta kilómetros por hora en vías con dos o más carriles por sentido; treinta kilómetros por hora en vías con un único carril por sentido de circulación; y veinte kilómetros por hora en calles de plataforma única donde calzada y acera están al mismo nivel."
                ),
                AudioSection(
                    title = "4. Mercancías peligrosas (ADR) y casos especiales",
                    spokenText = "Si transportas mercancías peligrosas con paneles naranjas ADR, debes restar diez kilómetros por hora a las velocidades máximas genéricas fuera de poblado: por tanto, ochenta en autopista y autovía, y setenta en carretera convencional. Y en vías urbanas o travesías, los vehículos de mercancías peligrosas no pueden superar nunca los cuarenta kilómetros por hora. Por último, recuerda dos normas universales: un camión NUNCA puede rebasar la velocidad máxima para adelantar, y si lleva varios discos detrás, como el de ochenta por remolque y el de noventa de limitador, siempre manda la velocidad más restrictiva."
                ),
                AudioSection(
                    title = "5. Trucos de memoria para no dudar en el test",
                    spokenText = "Memoriza esta escalera rápida: Camión solo en autopista, noventa. Con cualquier remolque o en convencional o en autopista urbana, ochenta. En travesía o avenida urbana ancha, cincuenta; un carril, treinta; plataforma única, veinte. Y con ADR, resta diez en carretera y quédate en cuarenta en ciudad."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Escalera de velocidad",
                    title = "90 (solo) · 80 (con remolque / convencional / autopista urbana)",
                    trick = "En autopista fuera de poblado: 90 sin remolque, 80 con CUALQUIER remolque (hasta <=750 kg). En todas las convencionales: 80.",
                    example = "Camión + remolque de 600 kg por autovía -> máximo 80 km/h (no 90)."
                ),
                MemorizationTechnique(
                    label = "Ciudad 50-30-20",
                    title = "2+ carriles = 50 · 1 carril = 30 · Plataforma única = 20",
                    trick = "Cuenta carriles por sentido en ciudad: muchos (2+) -> 50, uno solo -> 30, sin bordillo -> 20. Travesía siempre 50.",
                    example = "Calle residencial sin diferencia de altura entre acera y calzada: 20 km/h."
                ),
                MemorizationTechnique(
                    label = "Regla ADR",
                    title = "-10 km/h en carretera · 40 km/h máx en poblado",
                    trick = "Mercancías peligrosas: resta 10 km/h a la genérica interurbana (80 autopista, 70 convencional) y tope 40 en ciudad/travesía.",
                    example = "ADR en carretera convencional: 80 - 10 = 70 km/h."
                )
            )
        ),

        // LECCIÓN 10
        LessonAudioGuide(
            lessonId = 10,
            estimatedAudioMinutes = 6,
            overview = "Explicación de las distancias de seguridad obligatorias para vehículos >3.500 kg o >10 m: 50 metros, sus 4 excepciones, 150 m / 6 s en túneles y física del frenado.",
            sections = listOf(
                AudioSection(
                    title = "1. La regla de los 50 metros en carretera",
                    spokenText = "En el Tema 10 estudiamos las distancias de seguridad, que en un camión cargado son cuestión de vida o muerte porque la masa multiplica la inercia. En primer lugar, todo vehículo está obligado a dejar una distancia frontal que le permita detenerse en caso de frenado brusco del de delante. Pero además, para facilitar el adelantamiento y evitar caravanas imposibles de rebasar, los vehículos cuya MMA supere los tres mil quinientos kilogramos y los vehículos o conjuntos de longitud superior a diez metros deben guardar una separación mínima obligatoria de CINCUENTA metros respecto al vehículo que les precede cuando no pretendan adelantar."
                ),
                AudioSection(
                    title = "2. Las 4 excepciones a la regla de los 50 metros",
                    spokenText = "La DGT pregunta con muchísima frecuencia cuándo NO se exige dejar esa separación de cincuenta metros. Existen exactamente cuatro excepciones lógicas: primera, dentro de poblado; segunda, donde esté prohibido el adelantamiento; tercera, donde haya más de un carril destinado a la circulación en el mismo sentido, porque quien quiera adelantar ya tiene otro carril libre; y cuarta, cuando la circulación sea tan saturada que no permita el adelantamiento. Fuera de esos cuatro supuestos, en carretera convencional de un carril por sentido donde se permite adelantar, estás obligado a dejar al menos cincuenta metros."
                ),
                AudioSection(
                    title = "3. Distancia reforzada en túneles: 150 metros o 6 segundos",
                    spokenText = "Cuando entras en un túnel o paso inferior, la regla cambia por completo y se endurece. Para vehículos de más de tres mil quinientos kilogramos de MMA, cuando no pretendan adelantar, la distancia mínima de seguridad en el interior de túneles y pasos inferiores pasa a ser de CIENTO CINCUENTA metros o un intervalo mínimo de SEIS segundos respecto al vehículo delantero. Para turismos es cien metros o cuatro segundos, así que no caigas en la trampa de mezclar ambas cifras. Además, si sufres una avería o incendio dentro del túnel, enciende emergencia y posición, arrima a la derecha sin dar marcha atrás nunca, apaga el motor y acude al poste SOS o salida de emergencia."
                ),
                AudioSection(
                    title = "4. Velocidad y distancia de frenado al cuadrado",
                    spokenText = "Por último, comprende la física de la frenada. La distancia de reacción depende de los reflejos y crece de forma lineal con la velocidad: a noventa kilómetros por hora recorres veinticinco metros en un solo segundo mientras piensas en frenar. En cambio, la distancia de frenado crece con el CUADRADO de la velocidad: si duplicas la velocidad, la distancia que necesita el camión para detenerse desde que pisas el freno aumenta aproximadamente CUATRO veces. Si además el asfalto está mojado o llevas sobrecarga, la distancia se alarga todavía más."
                ),
                AudioSection(
                    title = "5. Claves mnemotécnicas del Tema 10",
                    spokenText = "Recuerda dos cifras y un cuadrado: en carretera convencional para facilitar adelantamientos, cincuenta metros salvo las cuatro excepciones; en túnel para camiones pesados, ciento cincuenta metros o seis segundos; y si doblas la velocidad, cuadruplicas la distancia de frenado."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Dúo de distancias",
                    title = "Carretera 50 m · Túnel 150 m o 6 s",
                    trick = "Vehículo >3.500 kg o >10 m: 50 m en convencional normal; en túnel sube por 3 -> 150 m (o 6 segundos). Turismos son 100 m / 4 s.",
                    example = "Si el test pregunta por camión en túnel, descarta 100 m / 4 s y marca 150 m / 6 s."
                ),
                MemorizationTechnique(
                    label = "4 Excepciones",
                    title = "Poblado · Prohibido · Varios carriles · Saturado",
                    trick = "Solo aplicas los 50 m cuando alguien te podría adelantar en carretera de doble sentido con 1 carril por sentido.",
                    example = "En autovía (2+ carriles por sentido) NO aplica la obligación fija de 50 m, solo la distancia prudencial de frenado."
                ),
                MemorizationTechnique(
                    label = "Física de frenado",
                    title = "Doble velocidad = x4 distancia de frenado",
                    trick = "La energía cinética va al cuadrado: 2 al cuadrado = 4. A 90 km/h recorres 25 metros cada segundo.",
                    example = "Pasar de 40 a 80 km/h multiplica por 4 los metros de frenado."
                )
            )
        ),

        // LECCIÓN 11
        LessonAudioGuide(
            lessonId = 11,
            estimatedAudioMinutes = 6,
            overview = "Lección en audio sobre maniobras del camión: cómo adelantar sin superar la máxima, facilitar adelantamientos, ciclistas a 1,50 m, giros y marcha atrás.",
            sections = listOf(
                AudioSection(
                    title = "1. Prohibición de superar la velocidad máxima al adelantar",
                    spokenText = "En el Tema 11 analizamos las maniobras más delicadas al volante de un camión. Empezamos por adelantar: ningún vehículo puede rebasar la velocidad máxima genérica de la vía para efectuar un adelantamiento en España; esa antigua excepción de sumar veinte kilómetros por hora quedó suprimida incluso para turismos, y para camiones jamás existió. Además, antes de adelantar con un vehículo pesado debes valorar tu menor aceleración y tu gran longitud, comprobando por el espejo que nadie detrás ha iniciado la maniobra."
                ),
                AudioSection(
                    title = "2. Facilitar el adelantamiento cuando somos un vehículo lento",
                    spokenText = "Muchísimas veces será el camión quien vaya más despacio, por ejemplo subiendo una cuesta o en carretera convencional a ochenta. El reglamento establece que todo vehículo pesado o lento que, por sus características o las de su carga, impida ser adelantado con facilidad y seguridad formando una fila de vehículos detrás, debe ceñirse todo lo posible al borde derecho de la calzada e incluso apartarse al arcén o detenerse en lugar seguro si fuera necesario para dejar paso al resto de conductores. No hacerlo es una falta de cortesía y una infracción."
                ),
                AudioSection(
                    title = "3. Adelantar a ciclistas y rebasar inmovilizados (RD 518/2026)",
                    spokenText = "Punto de máxima prioridad actualizado por el Real Decreto quinientos dieciocho barra dos mil veintiséis: al adelantar fuera de poblado a bicicletas o ciclomotores, además de dejar una separación lateral mínima de UNO COMA CINCUENTA metros y cambiar por completo de carril si hay más de uno por sentido, es OBLIGATORIO reducir la velocidad y circular al menos VEINTE kilómetros por hora por debajo del límite genérico de la vía. Por ejemplo, en convencional de ochenta para camiones, como máximo a sesenta al pasar junto al ciclista. Exactamente la misma obligación de bajar al menos veinte kilómetros por hora y dejar uno coma cincuenta metros laterales aplica al rebasar vehículos inmovilizados por avería, accidente o servicios de auxilio en la calzada o arcén."
                ),
                AudioSection(
                    title = "4. Giros con voladizo trasero y marcha atrás con observador",
                    spokenText = "Al girar en intersecciones urbanas o rotondas con un camión rígido largo, el eje trasero describe una curva mucho más cerrada que el delantero, tendiendo a invadir el bordillo interior. Por ello debes abrir ligeramente la trayectoria antes de girar, vigilando al mismo tiempo el barrido del voladizo trasero hacia el exterior para no golpear farolas, señales o vehículos del carril contiguo. Por último, la marcha atrás está prohibida salvo que no sea posible seguir hacia delante ni cambiar de sentido, y si careces de visibilidad directa completa debes bajarte a comprobar o recurrir a la ayuda e indicaciones de otro observador."
                ),
                AudioSection(
                    title = "5. Síntesis práctica del Tema 11",
                    spokenText = "Graba cuatro ideas: cero exceso de velocidad al adelantar; si creas cola, céñete o apártate; con ciclistas o vehículos inmovilizados en interurbanas, uno coma cincuenta metros laterales Y veinte kilómetros por hora por debajo del límite de la vía; y al girar, vigila el eje trasero por dentro y el voladizo por fuera."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "RD 518/2026",
                    title = "Ciclistas e inmovilizados: 1,50 m + -20 km/h",
                    trick = "Siempre >= 1,50 m lateral (carril entero si 2+ carriles) Y circular >= 20 km/h por debajo del límite genérico de la vía.",
                    example = "En convencional (tope 80 km/h camión), adelanta al ciclista o rebasa la grúa a máx. 60 km/h."
                ),
                MemorizationTechnique(
                    label = "Geometría de giro",
                    title = "Eje trasero cierra · Voladizo barre fuera",
                    trick = "Al girar a la derecha: las ruedas traseras pisan la acera interior, mientras la esquina trasera izquierda barre hacia el carril izquierdo.",
                    example = "Ábrete lo justo sin invadir demasiado otros carriles y mira los espejos II y V."
                ),
                MemorizationTechnique(
                    label = "Cola detrás",
                    title = "Ceñirse a la derecha o apartarse/detenerse",
                    trick = "Si llevas cola y no puedes ir más rápido, facilita el paso arrimándote o parando donde no haya peligro.",
                    example = "Nunca aceleres mientras te están adelantando; al revés, facilita la vuelta a su carril."
                )
            )
        ),

        // LECCIÓN 12
        LessonAudioGuide(
            lessonId = 12,
            estimatedAudioMinutes = 6,
            overview = "Explicación de prioridad en pasos estrechos sin señalizar, orden jerárquico completo de vehículos, desempates y tramos de gran pendiente >= 7%.",
            sections = listOf(
                AudioSection(
                    title = "1. Señales R-5, R-6 y regla en obra",
                    spokenText = "El Tema 12 trata sobre los estrechamientos de calzada y puentes estrechos donde no caben dos vehículos a la vez. Si hay señales, manda la señal: R-5 es circular con borde rojo y nuestra flecha roja más corta, lo que significa prioridad en sentido contrario, prohibido entrar si obligas a detenerse al otro; en cambio R-6 es cuadrada azul con nuestra flecha blanca larga, lo que te da prioridad de paso. En estrechamientos por obras, aunque la norma no cambie si no hay señal o semáforo, si ya hay personal de obra regulando con paletas, debes obedecerles siempre por encima de las reglas generales."
                ),
                AudioSection(
                    title = "2. Orden de prioridad en tramos llanos sin señal",
                    spokenText = "Si el tramo estrecho es llano, tiene menos del siete por ciento de inclinación y no hay señales ni agente, y ambos vehículos llegan a la vez, la norma fija un orden estricto según la dificultad para dar marcha atrás. Primero pasan los vehículos especiales o en régimen de transporte especial; segundo, los conjuntos de vehículos salvo turismos con remolque ligero; tercero, los vehículos de tracción animal; cuarto, los turismos que arrastran remolque de hasta setecientos cincuenta kilos y las autocaravanas; quinto, los autobuses; sexto, los camiones, tractocamiones y furgones; y séptimo, los turismos y demás vehículos ligeros. ¡Ojo a la trampa! Un autobús y una autocaravana pasan ANTES que un camión rígido."
                ),
                AudioSection(
                    title = "3. Reglas de desempate en igualdad de categoría",
                    spokenText = "Antes de aplicar esa tabla recuerda la regla número uno: si uno de los dos vehículos ya ha entrado primero en el estrechamiento, pasa quien entró primero. Si llegan a la vez y son del mismo tipo, por ejemplo dos camiones, tiene prioridad el que tenga que recorrer MAYOR distancia marcha atrás. Y si también la distancia marcha atrás es igual, gana el de mayor anchura, luego mayor longitud y finalmente mayor Masa Máxima Autorizada."
                ),
                AudioSection(
                    title = "4. Tramos de gran pendiente (>= 7%): prioridad al que sube",
                    spokenText = "Cuidado cuando el estrechamiento tiene pendiente. Si la inclinación alcanza o supera el SIETE por ciento, la DGT lo considera tramo de gran pendiente. Aquí desaparece la tabla de tipos de vehículos: sin señalización que indique otra cosa, tiene preferencia absoluta el vehículo que SUBE en sentido ascendente, aunque sea un turismo pequeño frente a un tráiler que baja, porque arrancar cuesta arriba desde parado es mucho más difícil. Solo pierde la prioridad el que sube si llega antes a un apartadero disponible para dejar pasar al que baja."
                ),
                AudioSection(
                    title = "5. Cómo memorizar la lista sin fallar nunca",
                    spokenText = "Utiliza este truco para la lista en llano: arriba del todo los gigantes especiales y conjuntos; en medio los animales, caravanas y viajeros en autobús; y abajo del todo, justo antes de los coches, vamos los camiones. Y en cuesta del siete por ciento o más, siempre manda el que sube salvo apartadero."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Lista de 7 puestos",
                    title = "Es-Con-Ani-AutoCa-Bus-Ca-Tu",
                    trick = "1º Especiales > 2º Conjuntos > 3º Tracción animal > 4º Turismos+rem. ligero/Autocaravanas > 5º Autobuses > 6º CAMIONES > 7º Turismos.",
                    example = "Camión vs. Autobús en puente llano: pasa el AUTOBÚS. Camión vs. Turismo: pasa el CAMIÓN."
                ),
                MemorizationTechnique(
                    label = "Desempate",
                    title = "1º Quien entró -> 2º Más distancia atrás -> 3º Ancho/Largo/MMA",
                    trick = "Entre dos camiones iguales: da marcha atrás el que tenga menos metros hasta la salida; pasa quien tendría que recular más.",
                    example = "Camión A a 5 m de salir vs Camión B a 20 m: pasa el B (tienen que evitarle 20 m atrás)."
                ),
                MemorizationTechnique(
                    label = "Pendiente >= 7%",
                    title = "En subida >= 7% manda el que SUBE (salvo apartadero)",
                    trick = "Desde el 7% ya es gran pendiente: olvida la tabla de camiones y deja subir al que asciende.",
                    example = "Señal P-16a: cifra baja hacia la derecha (bajada); P-16b: cifra sube hacia la derecha (subida)."
                )
            )
        ),

        // LECCIÓN 13
        LessonAudioGuide(
            lessonId = 13,
            estimatedAudioMinutes = 7,
            overview = "Análisis detallado de todas las señales específicas de camiones: R-106 vs R-107 vs R-201, dimensiones R-202 a R-205, ADR R-108/R-109 y paneles S-860.",
            sections = listOf(
                AudioSection(
                    title = "1. El trío mortal de examen: R-106, R-107 y R-201",
                    spokenText = "El Tema 13 es probablemente el más rentable del examen porque las preguntas sobre señales R-106, R-107 y R-201 se repiten en casi todas las convocatorias. Empecemos por la señal R-106: es un círculo rojo con la silueta de un camión negro SIN ninguna cifra encima. Prohíbe la entrada a TODOS los vehículos destinados al transporte de mercancías, entendiendo como tales los camiones y los furgones, CON INDEPENDENCIA DE SU MASA, incluso si pesan menos de tres mil quinientos kilos o van vacíos. No prohíbe sin embargo a un turismo o un autobús."
                ),
                AudioSection(
                    title = "2. R-107 (MMA en ficha) frente a R-201 (Peso real en báscula)",
                    spokenText = "Ahora compara la R-107 y la R-201. La R-107 muestra la silueta de un camión acompañada de una cifra en toneladas sobre la caja, por ejemplo cinco coma cinco toneladas. Esta señal prohíbe el acceso a vehículos de mercancías cuya MMA, es decir, la Masa Máxima Autorizada que figura en su tarjeta ITV, sea SUPERIOR a la cifra indicada. ¡Ojo! Aunque el camión vaya completamente vacío y pese solo cuatro toneladas en báscula, si su MMA en papeles es de doce toneladas, NO puede pasar la R-107 de cinco coma cinco toneladas. En cambio, la señal R-201 NO lleva silueta de camión: es únicamente una cifra en toneladas dentro del círculo rojo, por ejemplo cinco coma cinco t. La R-201 prohíbe el paso a CUALQUIER vehículo, incluido un autobús, cuya MASA EN CARGA, es decir, el peso real efectivo en ese momento en báscula, supere la cifra indicada. Así que con la R-201 sí importa si vas vacío o cargado."
                ),
                AudioSection(
                    title = "3. R-202 (Eje), R-203 (Largo), R-204 (Ancho) y R-205 (Alto)",
                    spokenText = "El resto de señales de limitación técnica también miden valores REALES incluida la carga. La R-202 limita la masa por eje: ningún eje del vehículo puede superar en ese momento las toneladas marcadas. La R-203 prohíbe pasar si la longitud total del vehículo o conjunto, incluida la carga que sobresale, excede los metros indicados. La R-204 limita la anchura máxima incluida la carga. Y la R-205 limita la altura máxima incluida la carga, frecuente ante puentes y túneles. Recuerda que si llevas mercancía que sobresale, esa medida extra cuenta para respetar estas señales."
                ),
                AudioSection(
                    title = "4. Mercancías peligrosas (R-108, R-109), S-860 y obligación",
                    spokenText = "Otras tres señales imprescindibles: la R-108 muestra un camión visto por detrás con techo naranja y llamas, prohibiendo el paso a vehículos que transporten mercancías peligrosas; la R-109 prohíbe el paso a vehículos que transporten mercancías explosivas o inflamables; y la R-110 prohíbe el paso a mercancías contaminantes del agua. Si debajo de una señal de prohibición, como un límite de velocidad de sesenta, aparece el panel complementario rectangular S-860 con la silueta de un camión, esa limitación afecta EXCLUSIVAMENTE a los vehículos de mercancías, no a los turismos ni autobuses. Y si ves la señal circular azul de obligación con un camión dentro, obliga a los vehículos de mercancías a usar esa vía, aunque no prohíbe que entren turismos salvo que otra señal lo diga."
                ),
                AudioSection(
                    title = "5. Regla visual definitiva para no fallar jamás",
                    spokenText = "Grábate este contraste: si hay dibujo de camión con cifra, R-107, mira los PAPELES porque es MMA. Si solo hay cifra sin dibujo, R-201, mira la BÁSCULA porque es peso real en carga. Y si hay dibujo de camión sin cifra, R-106, fuera camiones y furgones de cualquier peso."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Contraste estrella",
                    title = "R-107 (con camión) = PAPELES (MMA) | R-201 (sin camión) = BÁSCULA",
                    trick = "Si la señal dibuja un camión con toneladas (R-107), prohíbe por MMA de la ficha técnica (da igual ir vacío). Si solo pone toneladas sin dibujo (R-201), prohíbe por masa real en carga a todo vehículo.",
                    example = "Camión de MMA 10 t circulando vacío (4 t reales) ante R-201 de 5,5 t -> SÍ puede pasar. Ante R-107 de 5,5 t -> NO puede."
                ),
                MemorizationTechnique(
                    label = "R-106 sin cifra",
                    title = "Silueta sola = Prohibido camiones y furgones (hasta <3.500 kg)",
                    trick = "R-106 no entiende de toneladas: afecta a todo vehículo de mercancías, desde una furgoneta de reparto hasta un tráiler.",
                    example = "Un autobús o un turismo SÍ pueden entrar tras una R-106."
                ),
                MemorizationTechnique(
                    label = "Panel S-860",
                    title = "Panel camión debajo = Solo afecta a mercancías",
                    trick = "El panel blanco S-860 bajo un 70 o un prohibido adelantar restringe la señal solo a camiones/furgones.",
                    example = "Un autobús puede ignorar la restricción si debajo hay un panel S-860 de mercancías."
                )
            )
        ),

        // LECCIÓN 14
        LessonAudioGuide(
            lessonId = 14,
            estimatedAudioMinutes = 5,
            overview = "Guía de parada, estacionamiento y carga/descarga: orientación de ruedas, uso de calzos, marcha engranada, obstaculización (<3 m) y lugares prohibidos.",
            sections = listOf(
                AudioSection(
                    title = "1. Calzos y marchas al estacionar en pendiente sensible",
                    spokenText = "En el Tema 14 repasamos cómo inmovilizar con seguridad un vehículo pesado. Cuando estaciones un camión de más de tres mil quinientos kilogramos de MMA, un conjunto de vehículos o un autobús en una pendiente sensible, no basta solo con accionar el freno de estacionamiento neumático. La norma te obliga además a dejar colocada una velocidad adecuada: primera marcha si el vehículo apunta cuesta arriba, o marcha atrás si apunta cuesta abajo. Y además es obligatorio calzar el vehículo mediante el empleo de CALZOS homologados, o bien apoyar una de las ruedas directrices en el bordillo si existe."
                ),
                AudioSection(
                    title = "2. Orientación exacta de las ruedas hacia el bordillo",
                    spokenText = "Cuidado con hacia dónde giras el volante cuando apoyas la rueda en el bordillo: es pregunta trampa habitual. Si el camión está estacionado cuesta ABAJO, es decir, en pendiente descendente, debes orientar las ruedas directrices HACIA EL BORDILLO o centro fuera de la calzada, de modo que si fallaran los frenos el camión se apoyaría contra la acera. Por el contrario, si estás estacionado cuesta ARRIBA, en pendiente ascendente, debes orientar las ruedas directrices HACIA EL CENTRO de la calzada, de forma que si el camión se escurriera hacia atrás su rueda delantera choque de inmediato contra el bordillo. Y algo muy importante: está totalmente prohibido usar piedras o trozos de madera improvisados como calzos, y cuando reanudes la marcha debes retirar los calzos de la calzada."
                ),
                AudioSection(
                    title = "3. Normas de carga y descarga en vía pública",
                    spokenText = "Las operaciones de carga y descarga deben efectuarse, siempre que sea posible, fuera de la vía. Cuando no quede más remedio que realizarlas en la vía pública, deben hacerse sin ocasionar peligros ni perturbaciones graves, por el lado del vehículo más próximo al borde de la calzada, empleando los medios necesarios para acelerar la operación y procurando evitar ruidos y molestias innecesarias. Queda terminantemente prohibido depositar la mercancía en la calzada, el arcén o la zona peatonal."
                ),
                AudioSection(
                    title = "4. Cuándo se obstaculiza gravemente y prohibiciones totales",
                    spokenText = "Constituye parada o estacionamiento que obstaculiza gravemente la circulación dejar el camión cuando la distancia entre el vehículo y el borde opuesto de la calzada o una marca longitudinal continua sea inferior a TRES metros, cuando se impida incorporarse a otro vehículo parado, se obstaculice la utilización normal de un vado señalizado, se efectúe en doble fila sin conductor o se oculte la visibilidad de señales de tráfico. Además, está prohibido parar y estacionar en curvas y cambios de rasante de visibilidad reducida, en túneles, pasos inferiores, pasos para peatones y carriles bus."
                ),
                AudioSection(
                    title = "5. Trucos rápidos del Tema 14",
                    spokenText = "Recuerda la regla del volante en cuesta: en bajada, ruedas hacia el bordillo; en subida, ruedas hacia la calzada para que al caer hacia atrás tropiecen con la acera. Nunca uses piedras de calzo, nunca dejes mercancía en el suelo de la calle y deja siempre al menos tres metros libres de paso."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Giro de ruedas",
                    title = "Bajada -> Al bordillo | Subida -> Al centro",
                    trick = "Piensa hacia dónde iría el morro si falla el freno: en bajada va hacia delante (que choque contra el bordillo); en subida cae hacia atrás (rueda girada al centro hace tope atrás con el bordillo).",
                    example = "Además: 1ª en subida, marcha atrás en bajada, y calzos homologados (nunca piedras)."
                ),
                MemorizationTechnique(
                    label = "Paso libre",
                    title = "Menos de 3 metros = Obstáculo grave",
                    trick = "Si entre tu camión y la línea continua o acera opuesta quedan < 3 m, el estacionamiento obstaculiza gravemente.",
                    example = "En calles estrechas donde no pasen vehículos de 2,55 m + margen, no estaciones."
                ),
                MemorizationTechnique(
                    label = "Carga y descarga",
                    title = "Lado pegado al borde y CERO bultos en el suelo",
                    trick = "Descarga siempre por el lado más cercano a la acera/borde y jamás deposites palés o cajas en calzada, arcén o acera.",
                    example = "Pasa directamente del camión al local o con carretilla sin dejar mercancía abandonada en la vía."
                )
            )
        ),

        // LECCIÓN 15
        LessonAudioGuide(
            lessonId = 15,
            estimatedAudioMinutes = 6,
            overview = "Explicación de documentos obligatorios a bordo, pegatina V-19, plazos oficiales de ITV (>3.500 kg: anual hasta 10 años, semestral desde 10), resultados ITV y seguro FIVA.",
            sections = listOf(
                AudioSection(
                    title = "1. Documentación obligatoria a bordo del camión",
                    spokenText = "En el Tema 15 revisamos los papeles que siempre deben acompañar al conductor y al vehículo. Como conductor debes llevar tu permiso de conducir en vigor, ya sea físico o en la aplicación oficial miDGT, junto al certificado CAP y la tarjeta del tacógrafo si procede. Del vehículo son obligatorios el permiso de circulación que identifica al titular y características básicas, y la tarjeta de inspección técnica ITV acompañada del último informe de inspección vigente. Si además llevas un remolque o semirremolque, ese remolque tiene su propio permiso de circulación si supera los setecientos cincuenta kilos de MMA y su propia tarjeta ITV siempre."
                ),
                AudioSection(
                    title = "2. Distintivo V-19 y periodicidad de la ITV pesada",
                    spokenText = "Una vez superada la ITV favorablemente, debes pegar el distintivo V-19 en el ángulo superior derecho del parabrisas por su cara interior para que sea visible desde el exterior. ¿Cada cuánto tiempo pasan la ITV los camiones cuya MMA supera los tres mil quinientos kilogramos? Atención, porque no tienen años de carencia como los turismos: desde el primer año hasta los DIEZ años de antigüedad desde su primera matriculación, la ITV es ANUAL, es decir, cada año. Y una vez cumplidos los DIEZ años de antigüedad, pasa a ser SEMESTRAL, es decir, cada seis meses para siempre."
                ),
                AudioSection(
                    title = "3. Resultados de ITV: Favorable, Desfavorable y Negativa",
                    spokenText = "Cuando llevas el camión a la estación de ITV hay tres posibles veredictos. Favorable, con o sin defectos leves que debes subsanar sin volver a pasar inspección. Desfavorable, por defectos graves: el vehículo queda inhabilitado para circular por la vía pública excepto para trasladarse al taller y regresar a la estación de ITV a pasar una nueva inspección en un plazo máximo de DOS meses. Y Negativa, por defectos muy graves que suponen peligro inmediato: el camión NO puede circular por sus propios medios ni siquiera hacia el taller; el traslado debe realizarse obligatoriamente en grúa o sobre otro vehículo."
                ),
                AudioSection(
                    title = "4. Seguro obligatorio SOA y consulta telemática FIVA",
                    spokenText = "Todo vehículo a motor estacionado o circulando en España necesita el Seguro Obligatorio de Responsabilidad Civil, aunque no es necesario llevar el recibo en papel en la guantera si la vigencia consta en el Fichero Informativo de Vehículos Asegurados, el FIVA, que los agentes comprueban telemáticamente. Eso sí: circular sin seguro vigente conlleva multa muy elevada e inmovilización o depósito inmediato del camión. Recuerda también comunicar a Tráfico cualquier cambio de domicilio en quince días o transferencia."
                ),
                AudioSection(
                    title = "5. Regla numérica ITV para el examen",
                    spokenText = "Para no confundir los plazos de ITV del camión >3.500 kg con los del furgón ligero, memoriza esto: hasta 10 años, cada 1 año; desde los 10 años, cada 6 meses. Desfavorable va al taller en máx. 2 meses; Negativa va siempre en grúa. Y la pegatina V-19 arriba a la derecha."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Tabla ITV >3.500 kg",
                    title = "1 a 10 años = Anual · >=10 años = Semestral",
                    trick = "Un camión pesado pasa ITV cada 12 meses hasta cumplir los 10 años; a partir del 10º año pasa cada 6 meses.",
                    example = "Camión de 11 años: le toca ITV cada 6 meses."
                ),
                MemorizationTechnique(
                    label = "Veredictos ITV",
                    title = "Desfavorable -> Taller (2 meses) | Negativa -> Grúa",
                    trick = "D de Desfavorable = Dos meses y al taller por tu pie. N de Negativa = No se mueve, grúa obligatoria.",
                    example = "Con ITV desfavorable está prohibido trabajar haciendo portes; solo taller y vuelta a ITV."
                ),
                MemorizationTechnique(
                    label = "V-19 y FIVA",
                    title = "Pegatina arriba derecha · Seguro en FIVA",
                    trick = "V-19 en ángulo superior derecho interior. No multan por olvidar el recibo en papel si el FIVA confirma seguro activo.",
                    example = "Lleva siempre Tarjeta ITV + Permiso Circulación + Permiso Conducir."
                )
            )
        )
    )
}
