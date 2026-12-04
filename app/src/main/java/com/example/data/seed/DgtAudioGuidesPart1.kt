package com.example.data.seed

data class AudioSection(
    val title: String,
    val spokenText: String
)

data class MemorizationTechnique(
    val label: String,
    val title: String,
    val trick: String,
    val example: String
)

data class LessonAudioGuide(
    val lessonId: Int,
    val estimatedAudioMinutes: Int,
    val overview: String,
    val sections: List<AudioSection>,
    val techniques: List<MemorizationTechnique>
)

object DgtAudioGuidesPart1 {

    fun guides(): List<LessonAudioGuide> = listOf(
        // LECCIÓN 1
        LessonAudioGuide(
            lessonId = 1,
            estimatedAudioMinutes = 6,
            overview = "Clase magistral en audio sobre requisitos del permiso C y C1, edades, CAP de 280 horas, remolques ligeros y vigencias.",
            sections = listOf(
                AudioSection(
                    title = "1. Qué vehículos autoriza el permiso C",
                    spokenText = "Bienvenido al Tema 1 del Permiso C. Empecemos entendiendo exactamente qué te permite conducir este carnet para que no caigas en las confusiones habituales con el C1 ni con el C más E. El permiso de la clase C autoriza a conducir automóviles distintos de los que autoriza el permiso D1 o D, es decir, vehículos destinados principalmente al transporte de mercancías cuya Masa Máxima Autorizada supere los tres mil quinientos kilogramos, SIN límite máximo superior propio del permiso, respetando siempre los límites legales del vehículo y de la vía. En cuanto a personas, podrás llevar hasta ocho pasajeros además del conductor, lo que hace un total máximo de nueve plazas incluido el conductor. Y atención al remolque: el permiso C permite enganchar un remolque ligero, es decir, cuya MMA no exceda de setecientos cincuenta kilogramos. Si el remolque pasa de setecientos cincuenta kilos, ya necesitarás obligatoriamente el permiso C más E."
                ),
                AudioSection(
                    title = "2. Permiso C1 vs. Permiso C y requisito previo",
                    spokenText = "Muchos alumnos dudan entre el C1 y el C. El C1 autoriza camiones de más de tres mil quinientos kilos hasta un tope de siete mil quinientos kilogramos, con el mismo límite de nueve plazas y remolque de hasta setecientos cincuenta kilogramos. La norma DGT establece que para sacarte el permiso C NO hace falta tener antes el C1 ni tener antigüedad mínima con el permiso B. El único requisito previo de permiso es ser titular del permiso B en vigor. Además, cuando apruebas el permiso C, automáticamente se te concede también el permiso C1, pero cuidado con una pregunta trampa clásica: ¿te dan puntos extra por tener más permisos? Rotundamente no. El saldo de puntos es único por conductor, doce puntos por defecto si ya superaste la etapa novel, y no se suma nada por obtener el C."
                ),
                AudioSection(
                    title = "3. Edades mínimas y el secreto del CAP de 280 horas",
                    spokenText = "Hablemos de la edad mínima, porque aquí la DGT pregunta muchísimo. La edad mínima ordinaria para obtener el permiso C1 es de dieciocho años. Para obtener el permiso C, la regla general exige tener veintiún años cumplidos. Sin embargo, existe una excepción clave que debes dominar al dedillo: podrás obtener el permiso C con tan solo dieciocho años si eres titular del Certificado de Aptitud Profesional, el CAP, en su modalidad de cualificación inicial ORDINARIA, que dura doscientas ochenta horas. Mucho ojo con la trampa: si haces el CAP acelerado de ciento cuarenta horas, NO puedes obtener el permiso C a los dieciocho años; con el acelerado tendrás que esperar igualmente a los veintiún años para conducir camiones de la clase C."
                ),
                AudioSection(
                    title = "4. Plazos de renovación, tasas y periodo novel",
                    spokenText = "Vamos con las vigencias y renovaciones médicas. Al contrario que el permiso B que dura diez años, el permiso C es un permiso profesional del grupo dos y exige reconocimientos psicotécnicos más frecuentes. La vigencia del permiso C y del C1 es de cinco años mientras el titular no haya cumplido los sesenta y cinco años. A partir de los sesenta y cinco años cumplidos, la renovación pasa a ser cada tres años. Y otro detalle de examen: si ya tenías la placa L de conductor novel durante un año con tu permiso B, al sacar el C NO vuelves a llevar la L ni repites la tasa de alcohol de novel, aunque recuerda que como conductor profesional de más de tres mil quinientos kilos tu tasa de alcohol ya es para siempre de cero coma quince miligramos por litro en aire."
                ),
                AudioSection(
                    title = "5. Trampas frecuentes y repaso mnemotécnico",
                    spokenText = "Para fijar todo el Tema 1, repasa las tres reglas mentales clave. Primera regla: Cero límites arriba, nueve plazas totales y setecientos cincuenta kilos detrás. Segunda regla: Veintiuno en general, dieciocho solo con el CAP largo de doscientas ochenta horas. Tercera regla: Cinco años hasta los sesenta y cinco, y tres años a partir de los sesenta y cinco. Si ves en el test la palabra antigüedad mínima del permiso B o suma de puntos al sacar el C, descarta esa opción de inmediato porque ambas son falsas."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Regla numérica",
                    title = "Fórmula 21 / 18-280",
                    trick = "21 años es la edad general del C. Solo baja a 18 con el CAP Ordinario (280 h). El Acelerado (140 h) NO rebaja la edad a 18.",
                    example = "Si el test dice 'CAP acelerado con 18 años para permiso C' -> FALSO."
                ),
                MemorizationTechnique(
                    label = "Reloj de vigencia",
                    title = "Escalera 5 -> 3 (a los 65)",
                    trick = "Hasta los 65 años renuevas cada 5 años; cumplidos los 65 años renuevas cada 3 años (igual que el D).",
                    example = "Recuerda: '5 letras tiene CINCO, 3 tiene TRES cuando llegas a 65'."
                ),
                MemorizationTechnique(
                    label = "Trampa DGT",
                    title = "Puntos y Antigüedad del B",
                    trick = "Obtener el C concede el C1, pero NO suma puntos al carnet ni exige tener el B con 1 o 2 años de antigüedad.",
                    example = "Basta con tener el permiso B en vigor, aunque lo hayas aprobado ayer."
                )
            )
        ),

        // LECCIÓN 2
        LessonAudioGuide(
            lessonId = 2,
            estimatedAudioMinutes = 6,
            overview = "Explicación profunda sobre definiciones legales DGT: camión frente a furgón, tara vs. MOM, MMTA vs. MMA y conjuntos de vehículos.",
            sections = listOf(
                AudioSection(
                    title = "1. Diferencia exacta entre camión y furgón",
                    spokenText = "En el Tema 2 aprendemos el vocabulario técnico oficial del Reglamento General de Vehículos. La primera distinción que debes visualizar en tu cabeza es entre camión y furgón. Un camión es un automóvil con cuatro ruedas o más, concebido y construido para el transporte de mercancías, cuya cabina NO está integrada en el resto de la carrocería, y con un máximo de nueve plazas incluido el conductor. Por el contrario, un furgón o furgoneta también transporta mercancías con cuatro o más ruedas, pero su cabina SÍ está integrada en el resto de la carrocería. Esta diferencia estructural entre cabina separada y cabina integrada es pregunta fija en los exámenes."
                ),
                AudioSection(
                    title = "2. Tara frente a Masa en Orden de Marcha (MOM)",
                    spokenText = "Ahora compara dos masas en vacío que casi todo el mundo confunde: Tara y Masa en Orden de Marcha, abreviada como MOM. La Tara es el peso del vehículo tal como sale de fábrica, con su equipo fijo autorizado, pero SIN personal de servicio, SIN pasajeros, SIN carga, SIN combustible ni agua de repuesto, aunque sí con su dotación básica de aceite y líquidos propios de funcionamiento. En cambio, la Masa en Orden de Marcha o MOM parte del vehículo en vacío pero SÍ incluye al conductor, al que se le asigna un peso estándar de setenta y cinco kilogramos, y además incluye los depósitos de combustible llenos al menos al noventa por ciento de su capacidad. Por tanto, la MOM siempre pesa más que la Tara."
                ),
                AudioSection(
                    title = "3. MMTA, MMA y Masa en Carga real",
                    spokenText = "El segundo bloque de masas enfrenta a la MMTA, la MMA y la Masa en Carga. La MMTA es la Masa Máxima Técnicamente Admisible: la cifra máxima que soporta el chasis según las pruebas del fabricante. La MMA es la Masa Máxima Autorizada: el límite legal máximo con el que puede circular ese vehículo por vías públicas. Una regla de oro: la MMA nunca puede ser superior a la MMTA; puede ser igual o inferior, pero jamás mayor. Y finalmente, la Masa en Carga es el peso real y efectivo del camión en un momento concreto con su conductor, pasajeros, combustible y la carga que lleva encima, es decir, lo que marcaría una báscula si te paran en carretera. La carga útil máxima teórica se calcula restando la Tara a la MMA."
                ),
                AudioSection(
                    title = "4. Tractocamión, vehículo articulado y tren de carretera",
                    spokenText = "Por último, distingue los vehículos tractores y los conjuntos. Un tractocamión es un automóvil diseñado principalmente para arrastrar un semirremolque; lleva quinta rueda y no tiene caja de carga propia. Cuando acoplas un tractocamión y un semirremolque, el conjunto se llama vehículo articulado, conocido popularmente como tráiler. En cambio, cuando un automóvil que sí lleva carga o pasajeros, como un camión rígido, arrastra a un remolque completo con sus propios ejes delanteros y traseros, ese conjunto se llama tren de carretera. Recuerda también que el camión rígido se mide como un solo bloque de doce metros, mientras que el tráiler y el tren tienen longitudes mayores."
                ),
                AudioSection(
                    title = "5. Síntesis y claves de memoria",
                    spokenText = "Resume el Tema 2 con dos imágenes muy claras. Camión igual a cabina separada; furgón igual a cabina integrada. Para las masas: Tara es el camión completamente seco y vacío; MOM es el camión listo para marchar con chófer de setenta y cinco kilos y depósito al noventa por ciento; MMTA manda el fabricante, MMA manda la ley y Masa en Carga manda la báscula. Con estas cinco etiquetas jamás fallarás una pregunta de definiciones."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Imagen mental",
                    title = "Camión = Corte · Furgón = Fusión",
                    trick = "Camión lleva C de Corte (cabina separada de la caja). Furgón lleva F de Fusión (cabina integrada en la carrocería).",
                    example = "Si ves un camión de reparto con carrocería continua desde el parabrisas hasta atrás, legalmente es un furgón."
                ),
                MemorizationTechnique(
                    label = "Escalera de masas",
                    title = "Tara < MOM < Masa en Carga <= MMA <= MMTA",
                    trick = "Ordena las 5 masas de menor a mayor: Tara (vacío total) < MOM (+75 kg chófer + 90% gasoil) < Masa en Carga (báscula) <= MMA (ley) <= MMTA (fábrica).",
                    example = "La MMA puede bajar respecto a la MMTA al matricular, pero nunca superarla."
                ),
                MemorizationTechnique(
                    label = "Parejas de conjuntos",
                    title = "Tráiler vs. Tren de Carretera",
                    trick = "Tracto + Semi = Vehículo Articulado (Tráiler). Camión rígido + Remolque = Tren de Carretera.",
                    example = "Un semirremolque apoya parte de su peso sobre el tractocamión; el remolque se apoya sobre sus propios ejes."
                )
            )
        ),

        // LECCIÓN 3
        LessonAudioGuide(
            lessonId = 3,
            estimatedAudioMinutes = 6,
            overview = "Repaso completo de la tabla oficial de Masas Máximas Autorizadas para camiones rígidos de 2, 3 y 4 ejes y límites por eje.",
            sections = listOf(
                AudioSection(
                    title = "1. Masas máximas de camiones rígidos según ejes",
                    spokenText = "El Tema 3 es pura aritmética DGT que conviene dominar desde el primer día. Vamos a estudiar cuánto puede pesar como máximo un camión rígido según su número de ejes. Si el camión rígido tiene dos ejes, su Masa Máxima Autorizada genérica es de dieciocho toneladas. Si el camión rígido tiene tres ejes, su MMA general es de veinticinco toneladas; pero atención: sube a veintiséis toneladas si el eje motor está equipado con neumáticos dobles o gemelos y suspensión neumática o reconocida como equivalente, o bien si cada eje motor tiene una masa máxima que no excede de nueve coma cinco toneladas."
                ),
                AudioSection(
                    title = "2. Camiones rígidos de 4 ejes y regla del +1",
                    spokenText = "Pasamos al camión rígido de cuatro ejes. Para alcanzar el máximo legal se requiere que tenga dos ejes direccionales. Su MMA general es de treinta y una toneladas, y sube hasta treinta y dos toneladas cuando el eje motor monta neumáticos dobles y suspensión neumática o equivalente. Fíjate qué fácil es el patrón: dos ejes son dieciocho; tres ejes son veinticinco o veintiséis; cuatro ejes son treinta y uno o treinta y dos. Siempre sumas una tonelada extra si el eje motor combina ruedas gemelas y suspensión neumática."
                ),
                AudioSection(
                    title = "3. Carga máxima en ejes simples: 12 t motor y 10 t no motor",
                    spokenText = "Además de la masa total del camión, la carretera debe resistir la presión de cada eje por separado. Para un eje simple NO motor, es decir, un eje que solo rueda y no transmite tracción, la masa máxima autorizada se mantiene en diez toneladas. En cambio, ¡atención a la actualización legal de la Orden PJC setecientos ochenta barra dos mil veinticinco! Para el eje simple MOTOR, el que recibe la fuerza del motor en los vehículos de motor, el límite subió desde las antiguas once coma cinco toneladas hasta las DOCE toneladas exactas. Así que en el examen actual marca doce toneladas para eje simple motor y diez toneladas para eje libre. Y en conjuntos articulados y trenes de carretera de cinco o más ejes, la MMA máxima general subió igualmente a cuarenta y cuatro toneladas (cuarenta y seis en intermodal)."
                ),
                AudioSection(
                    title = "4. Ejes tándem y trídem: el salto de 1,30 metros",
                    spokenText = "Cuando dos o tres ejes van agrupados muy cerca entre sí forman un tándem o un trídem. En vehículos de motor, un eje tándem doble oscila entre once coma cinco y diecinueve toneladas según la distancia entre ejes. Y en el eje tándem triaxial o trídem de un vehículo de motor, la tabla clave depende de la separación entre ejes contiguos: si la distancia es inferior a uno coma treinta metros, el límite es veintiuna toneladas; si la distancia está entre uno coma treinta metros y menos de uno coma cuarenta metros, el límite sube a veinticuatro toneladas. Cuanto más separados están los ejes, mejor reparten el peso sobre el asfalto."
                ),
                AudioSection(
                    title = "5. Trucos de memorización de toneladas",
                    spokenText = "Repite en voz alta la secuencia de los camiones rígidos: dieciocho, veinticinco barra veintiséis, treinta y uno barra treinta y dos. Para ejes simples recuerda el cambio normativo vigente: el motor empuja más, así que alcanza DOCE toneladas frente a diez del eje sin motor, y los tráileres de cinco ejes alcanzan cuarenta y cuatro toneladas."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Secuencia clave",
                    title = "18 · 25/26 · 31/32 · Conjuntos 44 t",
                    trick = "Rígidos: 2 ejes = 18 t | 3 ejes = 25 t (26 t) | 4 ejes = 31 t (32 t). Conjuntos >= 5 ejes = 44 t (46 t intermodal).",
                    example = "Camión 3 ejes con suspensión de ballestas (no neumática) -> máximo 25 toneladas."
                ),
                MemorizationTechnique(
                    label = "Ejes simples 2026",
                    title = "Motor 12 t (antes 11,5 t) vs. Libre 10 t",
                    trick = "Con la Orden PJC/780/2025 el eje MOTOR pasó de 11,5 t a 12 toneladas redondas. El eje NO motor sigue en 10 toneladas.",
                    example = "Pregunta nueva de examen: eje simple motor máximo -> 12 toneladas."
                ),
                MemorizationTechnique(
                    label = "Trídem de motor",
                    title = "Regla del 1,30 m: 21 t -> 24 t",
                    trick = "Distancia < 1,30 m = 21 toneladas. Distancia de 1,30 m a < 1,40 m = 24 toneladas.",
                    example = "A mayor separación entre ejes (1,30 a 1,40 m), más peso soporta el firme (+3 toneladas)."
                )
            )
        ),

        // LECCIÓN 4
        LessonAudioGuide(
            lessonId = 4,
            estimatedAudioMinutes = 6,
            overview = "Guía hablada de dimensiones máximas (12 m, 16,50 m, 18,75 m, 2,55/2,60 m, 4,00 m), vehículos acondicionados y transportes especiales.",
            sections = listOf(
                AudioSection(
                    title = "1. Longitudes máximas oficiales",
                    spokenText = "En el Tema 4 dominaremos el metro y la cinta métrica del Permiso C. Empezamos por las longitudes máximas generales. Todo vehículo rígido a motor, incluido un camión rígido con su carrocería, mide como máximo doce coma cero cero metros de largo. Si pasamos a los conjuntos, un vehículo articulado o tráiler formado por tractocamión y semirremolque tiene una longitud máxima de dieciséis coma cincuenta metros. Y un tren de carretera, formado por camión rígido más remolque, llega a dieciocho coma setenta y cinco metros. Existe una excepción famosa para los trenes de carretera portavehículos cuando circulan cargados con otros vehículos: con los voladizos desplegados pueden alcanzar hasta veinte coma cincuenta y cinco metros."
                ),
                AudioSection(
                    title = "2. Anchuras máximas: 2,55 m y la trampa del vehículo acondicionado",
                    spokenText = "La anchura máxima general de cualquier camión o vehículo en España es de dos coma cincuenta y cinco metros. Ahora presta muchísima atención a la única excepción habitual de examen: dos coma sesenta metros. ¿Qué camiones pueden medir dos coma sesenta de ancho? Únicamente las superestructuras de vehículos acondicionados, como los isotermos, refrigerantes o frigoríficos cuyas paredes laterales tengan al menos cuarenta y cinco milímetros de espesor para aislar el frío. Y aquí viene la trampa favorita de la DGT: ponen en una opción que un camión con aire acondicionado en la cabina puede medir dos coma sesenta. Eso es totalmente falso; acondicionado en el reglamento significa caja térmica con pared gruesa, nunca climatizador del conductor."
                ),
                AudioSection(
                    title = "3. Altura máxima: 4,00 metros y excepciones ampliadas a 4,50 m",
                    spokenText = "Vamos con la altura máxima general, incluida siempre la carga y cualquier elemento sobre el techo: cuatro coma cero cero metros. Si un camión supera los cuatro metros no puede circular de forma ordinaria. Solo unos supuestos tasados permiten llegar hasta cuatro coma cincuenta metros de altura, ampliados por la Orden PJC setecientos ochenta barra dos mil veinticinco: portavehículos, grúas de auxilio en carretera, vehículos con contenedores cerrados homologados para transporte intermodal, y ahora también vehículos que transporten animales vivos, paja y forrajes, o suministros a industrias en recorridos predeterminados de menos de cincuenta kilómetros. Además, los conjuntos euromodulares o megacamiones pueden alcanzar hasta treinta y dos metros y setenta y dos toneladas."
                ),
                AudioSection(
                    title = "4. Transportes especiales con carga indivisible",
                    spokenText = "¿Qué ocurre cuando hay que trasladar una viga gigante, una pala eólica o una excavadora que por su naturaleza no se puede partir en trozos más pequeños? A eso se le llama carga indivisible. Cuando una carga indivisible obliga a superar las masas o dimensiones máximas legales, el vehículo necesita una Autorización Complementaria de Circulación expedida por el órgano competente de Tráfico. Además, estos transportes especiales deben llevar encendida la señal luminosa rotativa o destellante amarillo auto V-2, respetar horarios e itinerarios autorizados y, si superan ciertos umbrales, llevar vehículos piloto de acompañamiento."
                ),
                AudioSection(
                    title = "5. Claves rápidas para memorizar medidas",
                    spokenText = "Fija estas cuatro cifras con ritmo: doce, dieciséis cincuenta, dieciocho setenta y cinco en longitud. Dos cincuenta y cinco de ancho, subiendo a dos sesenta solo por paredes de cuarenta y cinco milímetros de frío. Y cuatro metros hacia el cielo, con cuatro cincuenta ampliado a portacoches, grúas, contenedores, animales vivos, paja y forrajes o suministro inferior a cincuenta kilómetros."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Trío de largos",
                    title = "12 · 16,50 · 18,75 (Euromodular 32 m / 72 t)",
                    trick = "Rígido = 12 m | Tráiler = 16,50 m | Tren = 18,75 m (portacoches 20,55 m | Euromodular hasta 32 m y 72 t).",
                    example = "Si el test pregunta por 'vehículo articulado', marca 16,50 m, nunca 18,75 m."
                ),
                MemorizationTechnique(
                    label = "Ancho térmico",
                    title = "2,55 m general -> 2,60 m si pared >= 45 mm",
                    trick = "2,60 m solo es para cajas acondicionadas térmicamente (isotermo/frigo con 45 mm de grosor), JAMÁS por tener aire acondicionado en cabina.",
                    example = "Camión basculante normal: 2,55 m. Frigorífico con pared de 45 mm: 2,60 m."
                ),
                MemorizationTechnique(
                    label = "Alto ampliado 2026",
                    title = "4,00 m general (4,50 m en 6 supuestos)",
                    trick = "4,50 m: portavehículos, grúas auxilio, contenedores intermodales, animales vivos, paja/forrajes y suministro industrial < 50 km.",
                    example = "Un camión lona normal con paquetería no puede pasar de 4,00 m."
                )
            )
        ),

        // LECCIÓN 5
        LessonAudioGuide(
            lessonId = 5,
            estimatedAudioMinutes = 6,
            overview = "Explicación detallada del alumbrado obligatorio en camiones: luces de gálibo (>2,10 m), laterales (>6 m), señal V-6 (>12 m), niebla y túneles.",
            sections = listOf(
                AudioSection(
                    title = "1. Luces de gálibo según anchura",
                    spokenText = "En el Tema 5 repasamos todas las luces y señales luminosas que delatan el tamaño de un camión por la noche. Empezamos por las luces de gálibo, colocadas lo más arriba y en los extremos laterales posibles para marcar la anchura real del vehículo. Son obligatorias en todo camión cuya anchura supere los dos coma diez metros. Si el camión mide entre uno coma ochenta y dos coma diez metros de ancho, son opcionales. Por debajo de uno coma ochenta metros están prohibidas. Su color es blanco hacia delante y rojo hacia atrás, dos arriba delante y dos arriba detrás."
                ),
                AudioSection(
                    title = "2. Posición y catadióptricos laterales según longitud",
                    spokenText = "Ahora medimos el largo del camión para las luces y reflectantes laterales. Cuando la longitud del vehículo supere los seis metros, es obligatorio equipar luces de posición laterales y catadióptricos laterales no triangulares de color amarillo auto, es decir, ámbar. Cuidado con un detalle clásico de catadióptricos: los catadióptricos triangulares traseros de color rojo están reservados exclusivamente para remolques y semirremolques; un camión rígido lleva catadióptricos traseros rojos NO triangulares."
                ),
                AudioSection(
                    title = "3. Señal V-6 de vehículo largo",
                    spokenText = "Si el camión o conjunto de vehículos supera los doce metros de longitud total, debe exhibir en su parte trasera la señal V-6 de Vehículo Largo. Tiene fondo amarillo reflectante con borde rojo fluorescente, pudiendo presentarse como una placa rectangular ancha o como dos placas verticales más estrechas a ambos lados cuando no cabe una sola. Sirve para avisar al conductor que te sigue de que adelantarte llevará más tiempo y distancia de lo normal."
                ),
                AudioSection(
                    title = "4. Alumbrado de cruce, antiniebla y carga de noche",
                    spokenText = "Repasemos el uso en ruta. El camión debe encender la luz de cruce o corto alcance entre el ocaso y la salida del sol, en túneles y pasos inferiores aunque estén bien iluminados, en carriles reversibles o habilitados en sentido contrario, y siempre que exista niebla, lluvia intensa, nevada o nubes de polvo o humo. La luz antiniebla delantera es opcional incluso si la lleva instalada, pero la luz antiniebla TRASERA es obligatoria encenderla únicamente cuando las condiciones sean especialmente desfavorables: niebla espesa, lluvia muy intensa, fuerte nevada o nubes densas de polvo o humo. Por último, si una carga indivisible sobresale de noche o con baja visibilidad: si sobresale por delante llevará una luz blanca y un reflectante blanco; si sobresale por detrás llevará una luz roja además del panel V-20."
                ),
                AudioSection(
                    title = "5. Regla escalonada para no olvidar ninguna medida",
                    spokenText = "Grábate tres umbrales de medida en orden ascendente: más de dos coma diez metros de ancho pide gálibo; más de seis metros de largo pide luces y reflectantes laterales ámbar; más de doce metros de largo pide placas V-6 detrás. Recuerda también que el rojo nunca va delante y el blanco nunca va detrás salvo marcha atrás o matrícula."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Escalera luminosa",
                    title = ">2,10 m Gálibo · >6 m Lateral · >12 m V-6",
                    trick = "Asocia 3 números de luces: 2,10 (ancho -> gálibo blanco/rojo), 6 (largo -> lateral ámbar), 12 (largo -> placa amarilla V-6).",
                    example = "Camión de 2,05 m de ancho: gálibo opcional. Camión de 2,55 m: gálibo obligatorio."
                ),
                MemorizationTechnique(
                    label = "Formas reflectantes",
                    title = "Triángulo = Remolque · Rectángulo/Círculo = Camión",
                    trick = "Los catadióptricos traseros TRIANGULARES rojos son SOLO para remolques y semirremolques. El camión rígido los lleva NO triangulares.",
                    example = "Si ves dos triángulos rojos detrás por la noche, sabes que llevas delante un conjunto con remolque/semi."
                ),
                MemorizationTechnique(
                    label = "Antiniebla trasera",
                    title = "Solo con fenómeno 'MUY' / 'ESPESA'",
                    trick = "Lluvia normal -> NO pongas antiniebla trasera (deslumbra). Lluvia MUY intensa o niebla ESPESA -> SÍ obligatoria.",
                    example = "Busca las palabras 'espesa' o 'muy intensa' en la respuesta correcta."
                )
            )
        ),

        // LECCIÓN 6
        LessonAudioGuide(
            lessonId = 6,
            estimatedAudioMinutes = 5,
            overview = "Explicación de los retrovisores obligatorios (clases II, IV, V, VI), barras antiempotramiento, faldones antiproyección y limitador a 90 km/h.",
            sections = listOf(
                AudioSection(
                    title = "1. Clases de retrovisores obligatorios en camiones",
                    spokenText = "En el Tema 6 vemos la piel y los ojos externos del camión. Debido a la altura de la cabina, los camiones modernos de más de tres mil quinientos kilos están equipados con cuatro tipos de espejos exteriores para reducir los ángulos muertos. Los espejos principales a ambos lados son de clase dos. Debajo o encima de ellos van los espejos gran angular de clase cuatro, indispensables para abrir el campo visual hacia los carriles laterales. En el lado derecho del acompañante, mirando hacia abajo hacia el bordillo y la rueda delantera derecha, va el espejo de proximidad de clase cinco, vital para detectar ciclistas o peatones junto a la puerta. Y encima del parabrisas, mirando al morro delantero del camión, va el espejo frontal de clase seis."
                ),
                AudioSection(
                    title = "2. Protecciones laterales y traseras antiempotramiento",
                    spokenText = "Los camiones pesados tienen mucha altura libre respecto al suelo, lo que supone un peligro mortal para usuarios vulnerables y turismos. Para evitarlo son obligatorias las protecciones laterales antiempotramiento entre los ejes delantero y trasero, esas barras horizontales en los flancos que impiden que un ciclista, un motorista o un peatón se cuele bajo las ruedas traseras. Igualmente es obligatorio el dispositivo de protección trasera antiempotramiento, la barra trasera baja situada tras el eje posterior, diseñada para que si un turismo choca por alcance detrás del camión no se meta por debajo del chasis sufriendo un golpe directo en el parabrisas."
                ),
                AudioSection(
                    title = "3. Sistemas antiproyección y avisador de marcha atrás",
                    spokenText = "Los faldones y guardabarros antiproyección rodean las ruedas del camión para frenar el chorro de agua pulverizada cuando llueve. Gracias a ellos se reduce la cortina de agua o espray que ciega a los vehículos que nos adelantan en autopista. Además, muchos camiones incorporan avisadores acústicos y cámaras de visión trasera para maniobras de marcha atrás, aunque recuerda que el pitido nunca te exime de asegurarte visualmente o pedir ayuda a un observador si no ves."
                ),
                AudioSection(
                    title = "4. El limitador de velocidad a 90 km/h",
                    spokenText = "Elemento estrella de examen: el limitador de velocidad. Todos los camiones de más de tres mil quinientos kilogramos matriculados desde las fechas reglamentarias están obligados a llevar instalado un limitador de velocidad calibrado de forma que su velocidad no pueda superar los noventa kilómetros por hora. Atento a la pregunta trampa: aunque circules en bajada muy pronunciada, el camión puede embalarse por gravedad si no usas marchas cortas y ralentizadores, porque el limitador solo corta la inyección de combustible a partir de noventa, no frena las ruedas. Y manipular, puentear o desconectar el limitador se castiga como infracción muy grave con seis puntos menos en el carnet."
                ),
                AudioSection(
                    title = "5. Resumen visual para no confundir equipamiento",
                    spokenText = "Memoriza las cuatro clases de espejos de atrás hacia delante: Dos principal, Cuatro gran angular, Cinco bordillo derecho y Seis frontal del morro. Y distingue el limitador de velocidad a noventa del tacógrafo: el limitador impide inyectar gasoil por encima de noventa; manipularlo cuesta seis puntos."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Espejos 2-4-5-6",
                    title = "Del lateral al morro: II, IV, V, VI",
                    trick = "Clase II = Principal | Clase IV = Gran Angular | Clase V = Bordillo derecho (lado copiloto) | Clase VI = Frontal sobre parabrisas.",
                    example = "El espejo V te salva de atropellar a un ciclista parado junto a la puerta derecha."
                ),
                MemorizationTechnique(
                    label = "Antiempotramiento",
                    title = "Lateral para 2 ruedas · Trasera para turismos",
                    trick = "Barras laterales evitan atrapar ciclistas/motoristas; barra trasera evita que un coche se cuele bajo la caja al chocar por detrás.",
                    example = "Un turismo alcanzando a un tráiler choca contra la barra trasera antiempotramiento."
                ),
                MemorizationTechnique(
                    label = "Limitador 90",
                    title = "Corta gasoil a 90, NO frena en bajada (-6 puntos)",
                    trick = "El limitador actúa sobre la alimentación a 90 km/h. Manipular limitador o tacógrafo = 6 puntos.",
                    example = "En pendiente descendente fuerte puedes superar 90 km/h por inercia si no retienes con freno motor/retarder."
                )
            )
        ),

        // LECCIÓN 7
        LessonAudioGuide(
            lessonId = 7,
            estimatedAudioMinutes = 7,
            overview = "Clase exhaustiva sobre estiba, cargas divisibles vs. indivisibles, cuánto puede sobresalir (2 m / 3 m / 1/3 / 0,40 m) y el panel V-20.",
            sections = listOf(
                AudioSection(
                    title = "1. Principio general de la estiba y cargas divisibles",
                    spokenText = "El Tema 7 es uno de los más preguntados de todo el carnet C. La regla número uno es clarísima: la carga debe ir bien sujeta, equilibrada y estibada para que no pueda desplazarse, caer, arrastrar ni comprometer la estabilidad del camión, ni ocultar las luces, las placas de matrícula ni los distintivos obligatorios. Además, las materias que produzcan polvo o puedan caer, como áridos, arena o escombros, deben cubrirse totalmente y de forma eficaz con una lona. Y atención a la regla de oro de los salientes: una carga DIVISIBLE, como cajas, ladrillos, sacos o palés, NUNCA puede sobresalir de la proyección en planta del camión. Solo pueden sobresalir cargas INDIVISIBLES, es decir, piezas únicas que no pueden desmontarse sin dañarlas o con coste desproporcionado."
                ),
                AudioSection(
                    title = "2. Cuánto puede sobresalir longitudinalmente (> 5 m vs <= 5 m)",
                    spokenText = "Vamos con las cifras exactas de cuánto puede sobresalir una carga indivisible en vehículos destinados exclusivamente al transporte de mercancías, es decir, camiones y furgones. Todo depende de si el vehículo mide más de cinco metros de largo o cinco metros o menos. Si el camión mide MÁS de cinco metros de longitud, la carga indivisible podrá sobresalir hasta DOS metros por la parte delantera y hasta TRES metros por la parte trasera. En cambio, si el vehículo mide cinco metros o menos de longitud, la carga indivisible no podrá sobresalir más de UN TERCIO de la longitud del vehículo por delante y otro UN TERCIO por detrás. Recuerda además que la longitud total del vehículo más la carga nunca puede superar los máximos legales sin autorización especial."
                ),
                AudioSection(
                    title = "3. Saliente lateral máximo: el tope de 0,40 m y 2,55 m",
                    spokenText = "¿Y por los lados? Si el camión es más estrecho de dos coma cincuenta y cinco metros, la carga indivisible puede sobresalir lateralmente hasta cero coma cuarenta metros por cada lado, es decir, cuarenta centímetros a izquierda o derecha, siempre que la anchura total resultante del vehículo más la carga NO supere en ningún caso los dos coma cincuenta y cinco metros. Si el camión ya mide dos coma cincuenta y cinco metros de ancho de caja, no puede sobresalir absolutamente nada por los laterales."
                ),
                AudioSection(
                    title = "4. El panel V-20 y la señalización diurna y nocturna",
                    spokenText = "Toda carga que sobresalga por la parte trasera de cualquier vehículo debe señalizarse SIEMPRE, tanto de día como de noche, con el panel V-20 cuadrado de rayas diagonales rojas y blancas. Si la carga sobresale longitudinalmente ocupando todo el ancho trasero del camión, es obligatorio colocar DOS paneles V-20 uno a cada extremo formando una V invertida, es decir, con las rayas bajando hacia el exterior. Y mucho cuidado con dos trampas: primera, NUNCA se coloca un panel V-20 en la parte delantera aunque la carga sobresalga por delante; segunda, está prohibido usar un trapo rojo en lugar del V-20. De noche o con visibilidad reducida se añade una luz roja en el extremo posterior de la carga y una luz blanca más un reflectante blanco si sobresale por delante."
                ),
                AudioSection(
                    title = "5. Cómo recordar todo el Tema 7 en segundos",
                    spokenText = "Repite este mantra: Divisible igual a cero saliente. Indivisible en camión grande de más de cinco metros: dos delante, tres detrás. En camión corto de hasta cinco metros: un tercio delante, un tercio detrás. Lateral: cero cuarenta sin pasar de dos cincuenta y cinco. Y panel V-20 siempre detrás, dos en V invertida si ocupa todo el ancho."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Tabla de salientes",
                    title = ">5 m -> 2 delante / 3 detrás | <=5 m -> 1/3",
                    trick = "Vehículo > 5 m de largo: 2 m delante, 3 m detrás. Vehículo <= 5 m: 1/3 delante, 1/3 detrás. Lateral: 0,40 m por lado (tope 2,55 m total).",
                    example = "Camión de 8 m con vigas indivisibles: máx 2 m delante y 3 m detrás (respetando 12 m total si no lleva permiso especial)."
                ),
                MemorizationTechnique(
                    label = "Filtro divisible",
                    title = "Si se puede dividir -> CERO saliente",
                    trick = "Palés, tablas cortas, tuberías sueltas o sacos que caben o se pueden repartir NUNCA pueden sobresalir, aunque sea 10 cm.",
                    example = "Si el enunciado dice 'viga de acero indivisible', sí aplica 2/3 m. Si dice 'cajas', 0 cm."
                ),
                MemorizationTechnique(
                    label = "Panel V-20",
                    title = "V-20 solo DETRÁS (2 en V invertida si ancho completo)",
                    trick = "Jamás pongas V-20 delante. De día: V-20 atrás. De noche: V-20 + luz roja atrás, y luz/reflectante blanco delante.",
                    example = "V invertida = las franjas forman una /\\ desde el centro hacia abajo y afuera."
                )
            )
        ),

        // LECCIÓN 8
        LessonAudioGuide(
            lessonId = 8,
            estimatedAudioMinutes = 5,
            overview = "Dominio de la circulación por carriles en calzadas de 3 carriles, vías urbanas, carriles VAO, reversibles y uso excepcional del arcén.",
            sections = listOf(
                AudioSection(
                    title = "1. La regla de los 3 carriles fuera de poblado",
                    spokenText = "En el Tema 8 estudiamos por qué carril puede circular un camión según la vía. Fuera de poblado, en calzadas con más de un carril por sentido, la norma general obliga a circular normalmente por el carril situado más a la derecha, pudiendo utilizar el resto cuando las circunstancias del tráfico o de la vía lo aconsejen. Pero atención a la restricción específica para camiones cuya MMA supere los tres mil quinientos kilogramos y conjuntos de más de siete metros de longitud cuando haya TRES o más carriles para el mismo sentido: pueden usar el carril derecho y, para adelantar o por circunstancias del tráfico, el carril inmediato a este, es decir, el segundo carril. Sin embargo, tienen terminantemente PROHIBIDO utilizar el tercer carril o siguientes hacia la izquierda."
                ),
                AudioSection(
                    title = "2. Vías urbanas y cambio a carril conveniente",
                    spokenText = "Qué pasa dentro de poblado? Cuando entras en una vía urbana que tiene al menos dos carriles reservados para el mismo sentido delimitados por marcas longitudinales, el camión puede utilizar el carril que mejor convenga a su destino, siempre que no sea un obstáculo para el resto de usuarios ni exista señal expresa que lo prohíba. Esta diferencia entre fuera de poblado, donde rige la derecha y la prohibición del tercer carril, y dentro de poblado, donde eliges el carril que mejor te convenga al girar, es clave en los tests."
                ),
                AudioSection(
                    title = "3. Carriles VAO, reversibles y sentido contrario",
                    spokenText = "Vamos con los carriles especiales. En los carriles VAO, destinados a vehículos con alta ocupación, tienen PROHIBIDO circular los camiones cuya MMA supere los tres mil quinientos kilogramos, con total independencia de cuántas personas viajen en la cabina. Incluso si van tres personas en el camión, un camión pesado no puede entrar en un carril VAO. En cuanto a los carriles habilitados en sentido contrario al habitual por razones de fluidez, también quedan prohibidos para los camiones de más de tres mil quinientos kilos salvo indicación expresa contraria, al quedar reservados normalmente a turismos sin remolque y motocicletas."
                ),
                AudioSection(
                    title = "4. Arcén, nieve y corredor de emergencia obligatorio (RD 518/2026)",
                    spokenText = "Un camión de más de tres mil quinientos kilogramos no debe circular nunca por el arcén en condiciones normales, salvo por avería o emergencia a velocidad anormalmente reducida perturbando gravemente el tráfico, saliendo en la primera salida. Y atención a las dos grandes reformas del Real Decreto quinientos dieciocho barra dos mil veintiséis en vigor desde octubre de dos mil veintiséis: primero, en retenciones en autopistas y autovías es OBLIGATORIO abrir el corredor de emergencia —si hay dos carriles, apartándose a izquierda y derecha; si hay tres o más, los del carril izquierdo a la izquierda y todos los demás a la derecha—. Segundo, cuando haya nieve en autopistas o autovías queda prohibido adelantar y hay que circular por la derecha dejando libres los carriles izquierdos para quitanieves y emergencias."
                ),
                AudioSection(
                    title = "5. Claves rápidas de carril, nieve y emergencia",
                    spokenText = "Resume el Tema 8 así: en autopista de tres carriles, el camión solo baila entre el primero y el segundo; el tercero es territorio prohibido. VAO prohibido siempre. En retenciones abre corredor de emergencia. Y con nieve en autopista, todos a la derecha y prohibido adelantar."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Regla del 3º carril",
                    title = "Camión >3.500 kg: Solo Carril 1 y Carril 2",
                    trick = "En autovía/autopista de 3 o más carriles por sentido: derecho (1º) + inmediato (2º). El 3º y siguientes están PROHIBIDOS.",
                    example = "Dos camiones adelantándose en el 1º y 2º carril: un tercero NO puede abrirse al 3º carril."
                ),
                MemorizationTechnique(
                    label = "RD 518/2026",
                    title = "Corredor de emergencia y nieve en autopistas",
                    trick = "Retención: abre pasillo entre el carril izquierdo y el resto. Nieve en autopista/autovía: prohibido adelantar y carril izquierdo libre para quitanieves.",
                    example = "En 3 carriles atascados: carril izquierdo a la izquierda, carriles 2º y 1º hacia la derecha."
                ),
                MemorizationTechnique(
                    label = "Trampa VAO y Arcén",
                    title = "VAO prohibido >3.500 kg · Arcén solo avería grave",
                    trick = "VAO prohibido aunque vayan 3 personas. Al arcén solo si vas anormalmente lento por avería perturbando gravemente, hasta la 1ª salida.",
                    example = "En autopista también está prohibido siempre dar marcha atrás o cambiar de sentido."
                )
            )
        )
    )
}
