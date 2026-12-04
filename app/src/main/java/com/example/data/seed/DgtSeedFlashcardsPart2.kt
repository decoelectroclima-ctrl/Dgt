package com.example.data.seed

import com.example.data.model.FlashcardEntity

object DgtSeedFlashcardsPart2 {

    fun flashcards(): List<FlashcardEntity> = listOf(
        // Lección 12: Pasos Estrechos y Prioridad de Paso
        FlashcardEntity(
            id = "fc_12_1",
            lessonId = 12,
            title = "Prioridad en Estrechamientos (Llano)",
            frontQuestion = "En un tramo estrecho sin señalizar en llano entre un camión y un turismo con remolque ligero, ¿quién pasa primero?",
            backAnswer = "El turismo con remolque ligero (los conjuntos de vehículos tienen preferencia sobre los camiones rígidos).",
            mnemonicTip = "Orden en llano: Especiales > Conjuntos > Tracción animal > Turismo+remolque ligero/Autocaravana > Autobuses > Camiones > Turismos.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_12_2",
            lessonId = 12,
            title = "Prioridad en Gran Pendiente (>= 7%)",
            frontQuestion = "En un paso estrecho sin señalizar con pendiente >= 7%, si coinciden un camión que sube y un turismo que baja, ¿quién pasa primero?",
            backAnswer = "El vehículo que sube (el camión), salvo que pudiera llegar antes a un apartadero establecido al efecto.",
            mnemonicTip = "Gran pendiente (>= 7%): sube manda (salvo apartadero más cercano).",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_12_3",
            lessonId = 12,
            title = "Señales R-5, R-6 y P-16a/P-16b",
            frontQuestion = "¿Qué diferencia la señal R-5 de la R-6, y la P-16a de la P-16b?",
            backAnswer = "R-5 (flecha roja hacia nosotros): prioridad en sentido contrario (prohibido entrar si obligas a detenerse al otro). R-6 (flecha blanca grande): tienes prioridad. P-16a desciende de izq. a der. (bajada); P-16b asciende (subida).",
            mnemonicTip = "En R-5/R-6: la flecha ROJA pierde la prioridad.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_12_4",
            lessonId = 12,
            title = "Empate de Categoría en Estrechamiento",
            frontQuestion = "Si dos camiones iguales coinciden en un paso estrecho en llano sin señalizar, ¿quién tiene preferencia?",
            backAnswer = "El que tenga que dar marcha atrás una mayor distancia; si la distancia es igual, el de mayor anchura, longitud o MMA.",
            mnemonicTip = "Igual tipo -> pasa quien tendría que recorrer más marcha atrás -> mayor ancho/largo/MMA.",
            isTrapFocus = false
        ),

        // Lección 13: Señales Específicas para Camiones
        FlashcardEntity(
            id = "fc_13_1",
            lessonId = 13,
            title = "Señal R-106 vs. R-107",
            frontQuestion = "¿Qué diferencia hay entre la señal R-106 y la R-107?",
            backAnswer = "R-106 (camión sin cifra) prohíbe el paso a TODOS los vehículos de mercancías de cualquier MMA. R-107 (camión con cifra) prohíbe solo si la MMA del vehículo supera la indicada.",
            mnemonicTip = "Sin cifra = ninguno pasa (R-106). Con cifra = solo si MMA > cifra (R-107).",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_13_2",
            lessonId = 13,
            title = "Señal R-201 vs. R-107 (Trampa Clásica)",
            frontQuestion = "¿Qué diferencia crítica existe entre R-201 (cifra en círculo rojo) y R-107 (camión con cifra)?",
            backAnswer = "R-201 prohíbe el paso a cualquier vehículo cuya MASA EN CARGA (peso real en ese momento) supere la indicada. R-107 se fija en la MMA de la ficha técnica.",
            mnemonicTip = "R-201 = peso REAL en báscula (en carga). R-107 = MMA en ficha técnica.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_13_3",
            lessonId = 13,
            title = "Señales R-202, R-203, R-204 y R-205",
            frontQuestion = "¿Qué limitan R-202 a R-205 y si incluyen la carga transportada?",
            backAnswer = "R-202 masa por eje, R-203 longitud, R-204 anchura y R-205 altura. TODAS miden la dimensión o masa real incluida la carga.",
            mnemonicTip = "R-202..R-205: siempre incluyen la carga.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_13_4",
            lessonId = 13,
            title = "Panel S-860, R-108 y Señal Azul R-407",
            frontQuestion = "¿Qué indica un panel complementario de camión bajo R-301, y una señal circular azul con camión?",
            backAnswer = "El panel S-860 aplica la restricción (ej. velocidad máxima) solo a vehículos de mercancías. La señal circular azul obliga a los camiones a usar esa calzada. R-108 prohíbe mercancías peligrosas.",
            mnemonicTip = "Círculo rojo = prohibición | Círculo azul = obligación.",
            isTrapFocus = false
        ),

        // Lección 14: Parada, Estacionamiento y Carga/Descarga
        FlashcardEntity(
            id = "fc_14_1",
            lessonId = 14,
            title = "Ruedas en Pendiente al Estacionar",
            frontQuestion = "¿Hacia dónde deben orientarse las ruedas directrices al estacionar un camión en subida o bajada con bordillo?",
            backAnswer = "En bajada: hacia el bordillo. En subida: hacia el centro de la calzada. Además dejar 1ª (subida) o marcha atrás (bajada), freno de estacionamiento y calzos.",
            mnemonicTip = "Bajada -> bordillo. Subida -> centro calzada.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_14_2",
            lessonId = 14,
            title = "Uso Obligatorio de Calzos",
            frontQuestion = "¿Cuándo es obligatorio colocar calzos en un camión (> 3.500 kg)?",
            backAnswer = "Al estacionar en una pendiente sensible (no basta usar piedras ni objetos improvisados, deben ser calzos homologados adecuados al vehículo).",
            mnemonicTip = "Prohibido usar piedras como calzo: siempre calzos adecuados.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_14_3",
            lessonId = 14,
            title = "Operaciones de Carga y Descarga",
            frontQuestion = "¿Cómo debe hacerse la carga y descarga en la vía pública?",
            backAnswer = "Por el lado del vehículo más próximo al borde de la calzada, con los medios suficientes para hacerlo con rapidez y sin depositar la mercancía en la calzada o acera.",
            mnemonicTip = "Siempre por el lado del bordillo y sin dejar palés/cajas en la acera.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_14_4",
            lessonId = 14,
            title = "Parada que Obstaculiza Gravemente",
            frontQuestion = "¿Cuándo se considera que un camión estacionado constituye un obstáculo grave?",
            backAnswer = "Cuando deja una distancia inferior a 3 metros entre el vehículo y el borde opuesto o marca longitudinal continua, o cuando impide el giro a otros vehículos o tapa señales.",
            mnemonicTip = "Paso libre mínimo al parar/estacionar: 3 metros.",
            isTrapFocus = true
        ),

        // Lección 15: Documentación del Vehículo e ITV
        FlashcardEntity(
            id = "fc_15_1",
            lessonId = 15,
            title = "Frecuencia de la ITV (> 3.500 kg)",
            frontQuestion = "¿Con qué periodicidad pasa la ITV un camión de MMA superior a 3.500 kg?",
            backAnswer = "Anual (cada año) desde su primera matriculación hasta los 10 años de antigüedad. A partir de los 10 años: Semestral (cada 6 meses).",
            mnemonicTip = "Camión pesado = desde el año 1 es ANUAL, y tras 10 años SEMESTRAL.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_15_2",
            lessonId = 15,
            title = "ITV Desfavorable vs. Negativa",
            frontQuestion = "¿Qué diferencia hay entre una ITV Desfavorable y una ITV Negativa?",
            backAnswer = "Desfavorable (defecto grave): solo puede circular para ir al taller y volver a ITV en 2 meses máx. Negativa (defecto muy grave): prohibido circular, debe trasladarse en grúa.",
            mnemonicTip = "Desfavorable = rueda hasta el taller | Negativa = solo en grúa.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_15_3",
            lessonId = 15,
            title = "Colocación de la Pegatina V-19 (ITV)",
            frontQuestion = "¿Dónde se pega el distintivo V-19 de la ITV en el camión?",
            backAnswer = "En el ángulo superior derecho del parabrisas por su cara interior, de forma visible desde el exterior.",
            mnemonicTip = "Arriba a la derecha por dentro (igual que en los turismos).",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_15_4",
            lessonId = 15,
            title = "Documentación Obligatoria y Seguro",
            frontQuestion = "¿Qué documentos deben llevarse en cabina y qué pasa con el recibo del seguro?",
            backAnswer = "Permiso de conducir, permiso de circulación, tarjeta ITV con informe vigente y tarjeta de transporte/CAP si aplica. El seguro es obligatorio, aunque no multan por no llevar el recibo en papel si consta en el FIVA.",
            mnemonicTip = "Sin seguro hay inmovilización y multa; si está en el FIVA no hace falta recibo en papel.",
            isTrapFocus = false
        ),

        // Lección 16: Transporte de Mercancías, CAP y ADR
        FlashcardEntity(
            id = "fc_16_1",
            lessonId = 16,
            title = "CAP Ordinario vs. CAP Acelerado",
            frontQuestion = "¿Qué diferencia la cualificación inicial ordinaria del CAP de la acelerada?",
            backAnswer = "CAP ordinario: 280 horas (permite sacar el permiso C a los 18 años). CAP acelerado: 140 horas (exige 21 años para el permiso C).",
            mnemonicTip = "280 h -> permiso C a los 18 años | 140 h -> permiso C a los 21 años.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_16_2",
            lessonId = 16,
            title = "Renovación y Exenciones del CAP",
            frontQuestion = "¿Cómo se renueva la tarjeta CAP y en qué casos no es obligatorio?",
            backAnswer = "Cada 5 años mediante curso de 35 horas de formación continua (sin examen). No se exige en uso privado no comercial, fuerzas armadas/emergencias o pruebas técnicas sin carga comercial.",
            mnemonicTip = "CAP: 5 años y 35 horas de curso SIN examen.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_16_3",
            lessonId = 16,
            title = "Paneles Naranjas ADR",
            frontQuestion = "¿Qué indican los dos números del panel naranja en un camión de mercancías peligrosas?",
            backAnswer = "El número superior indica el código de peligro (y si se duplica es peligro muy intenso, 'X' prohíbe agua); el número inferior indica el número ONU de la materia transportada.",
            mnemonicTip = "Arriba = Peligro | Abajo = Producto (ONU).",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_16_4",
            lessonId = 16,
            title = "Autorizaciones de Transporte y ATP",
            frontQuestion = "¿Qué identifican las siglas MDP/MDPE y ATP en el transporte por carretera?",
            backAnswer = "MDP (Mercancías Discrecional Público) / MPC (Privado Complementario) son las autorizaciones de transporte; ATP regula los vehículos para mercancías perecederas a temperatura controlada.",
            mnemonicTip = "ADR = Peligrosas | ATP = Perecederas (alimentos/frío).",
            isTrapFocus = false
        ),

        // Lección 17: El Tacógrafo Digital y Tarjetas
        FlashcardEntity(
            id = "fc_17_1",
            lessonId = 17,
            title = "Registros a bordo del tacógrafo",
            frontQuestion = "¿Cuántos días de registros de tacógrafo debe llevar el conductor a bordo ante un control?",
            backAnswer = "El día en curso y los 56 días anteriores (ampliado desde 28 días por el Paquete de Movilidad europeo).",
            mnemonicTip = "Actualizado DGT/UE: día en curso + 56 días anteriores.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_17_2",
            lessonId = 17,
            title = "Descarga de Datos y Validez Tarjeta",
            frontQuestion = "¿Cuál es la validez de la tarjeta de conductor y cada cuánto se descargan tarjeta y tacógrafo?",
            backAnswer = "Validez de la tarjeta: 5 años (personal e intransferible). Descarga de tarjeta: al menos cada 28 días. Descarga de memoria del vehículo: al menos cada 90 días.",
            mnemonicTip = "Tarjeta 28 días | Vehículo 90 días | Validez 5 años.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_17_3",
            lessonId = 17,
            title = "Símbolos de Actividad del Tacógrafo",
            frontQuestion = "¿Qué significa cada símbolo del selector del tacógrafo (en especial los martillos cruzados)?",
            backAnswer = "Volante = conducción; Martillos cruzados = otros trabajos (carga/descarga, limpieza, mecánica); Cuadrado partido = disponibilidad; Cama = pausa o descanso.",
            mnemonicTip = "¡Cuidado! Cargar/descargar es 'Otros trabajos' (martillos), nunca descanso.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_17_4",
            lessonId = 17,
            title = "Pérdida o Avería de Tarjeta",
            frontQuestion = "¿Qué debe hacer el conductor si pierde o se avería su tarjeta del tacógrafo digital?",
            backAnswer = "Solicitar reposición en máximo 7 días naturales y puede conducir máximo 15 días naturales imprimiendo tickets diarios al inicio y final de jornada con su nombre, DNI y firma.",
            mnemonicTip = "7 días para pedirla | 15 días máx. con tickets firmados.",
            isTrapFocus = true
        ),

        // Lección 18: Tiempos de Conducción, Pausas y Descansos
        FlashcardEntity(
            id = "fc_18_1",
            lessonId = 18,
            title = "Conducción Ininterrumpida y Pausa",
            frontQuestion = "¿Cuánto tiempo máximo se puede conducir sin pausa y cómo se fracciona la pausa de 45 minutos?",
            backAnswer = "Máximo 4 horas y 30 minutos seguidas. Pausa de 45 min seguidos, o fraccionada primero mínimo 15 minutos y después mínimo 30 minutos (en ese orden estricto).",
            mnemonicTip = "Orden sagrado: 15 + 30 min. ¡NUNCA 30 + 15!",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_18_2",
            lessonId = 18,
            title = "Conducción Diaria, Semanal y Bisemanal",
            frontQuestion = "¿Cuáles son los topes de conducción diaria, semanal y en dos semanas consecutivas?",
            backAnswer = "Diaria: 9 h (ampliable a 10 h máx. 2 veces/semana). Semanal (lunes 00:00 a domingo 24:00): 56 h. Bisemanal: 90 h.",
            mnemonicTip = "9h (x2 -> 10h) | Semana 56h | Bisemana 90h.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_18_3",
            lessonId = 18,
            title = "Descanso Diario Normal y Reducido",
            frontQuestion = "¿Cuánto dura el descanso diario normal (o fraccionado) y cuántas veces puede reducirse?",
            backAnswer = "Normal: 11 h seguidas (o fraccionado en 3 h + 9 h = 12 h). Reducido: mínimo 9 h, máximo 3 veces entre dos descansos semanales.",
            mnemonicTip = "Normal 11h (o 3+9) | Reducido 9h (máx. 3 veces).",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_18_4",
            lessonId = 18,
            title = "Descanso Semanal y Prohibición en Cabina",
            frontQuestion = "¿Cuánto dura el descanso semanal normal y reducido, y dónde está prohibido hacer el normal?",
            backAnswer = "Normal: 45 h (PROHIBIDO hacerlo en la cabina del camión). Reducido: mínimo 24 h (compensando el déficit en bloque antes del fin de la 3ª semana siguiente).",
            mnemonicTip = "45h normal en alojamiento adecuado (no cabina) | 24h reducido -> compensar antes de 3ª semana.",
            isTrapFocus = true
        ),

        // Lección 19: Factor Humano: Alcohol, Fatiga y Visibilidad
        FlashcardEntity(
            id = "fc_19_1",
            lessonId = 19,
            title = "Alcoholemia en Camiones (> 3.500 kg)",
            frontQuestion = "¿Cuál es la tasa máxima de alcohol permitida al conducir un camión > 3.500 kg?",
            backAnswer = "0,15 mg/l en aire espirado (0,30 g/l en sangre) en todos los casos, sin importar los años de carnet (0,0 mg/l si es menor de 18 años).",
            mnemonicTip = "Camión > 3.500 kg = siempre 0,15 mg/l aire (0,30 g/l sangre).",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_19_2",
            lessonId = 19,
            title = "Fatiga y Metros por Segundo",
            frontQuestion = "¿Cuántos metros recorre un camión en 1 segundo a 90 km/h y cómo afecta la fatiga?",
            backAnswer = "A 90 km/h recorre 25 metros cada segundo (90 / 3,6). La fatiga aumenta el tiempo de reacción y provoca microsueños de varios segundos a ciegas.",
            mnemonicTip = "90 km/h = 25 m/s | 3 segundos de distracción = 75 metros a ciegas.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_19_3",
            lessonId = 19,
            title = "Ángulos Muertos y Ciclistas",
            frontQuestion = "¿Dónde se sitúa el ángulo muerto más peligroso de un camión en ciudad y glorietas?",
            backAnswer = "En el lateral derecho de la cabina y caja (especialmente al girar a la derecha), y justo por debajo del parabrisas delantero.",
            mnemonicTip = "Antes de girar a derecha, mira siempre el espejo de proximidad (Clase V) y gran angular (Clase IV).",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_19_4",
            lessonId = 19,
            title = "Viento Lateral y Efecto Vela",
            frontQuestion = "¿Cuándo resulta más peligroso el viento lateral racheado en un camión furgón?",
            backAnswer = "Cuando circula vacío (menor peso adherido al suelo) por su gran superficie lateral que actúa como una vela, exigiendo reducir velocidad y sujetar firme el volante.",
            mnemonicTip = "Furgón vacío + viento lateral = máximo peligro al salir de túneles o adelantar.",
            isTrapFocus = false
        ),

        // Lección 20: Frenos Neumáticos, Fading y Ralentizadores
        FlashcardEntity(
            id = "fc_20_1",
            lessonId = 20,
            title = "Efecto Fading y Ralentizadores",
            frontQuestion = "¿Qué es el efecto fading y cómo se evita al bajar un puerto?",
            backAnswer = "Es la pérdida de eficacia por sobrecalentamiento de los frenos de servicio. Se evita con marchas cortas, freno motor y ralentizadores (retarder/intarder).",
            mnemonicTip = "Bajada larga = marcha corta + freno motor/retarder, sin abusar del pedal.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_20_2",
            lessonId = 20,
            title = "Calderines, Secador y Válvula 4 Vías",
            frontQuestion = "¿Qué función cumplen los calderines, el secador de aire y la válvula de cuatro vías?",
            backAnswer = "Calderines almacenan aire comprimido (purgar agua si no hay secador); secador elimina humedad/hielo; válvula de 4 vías aísla un circuito con fuga para mantener presión en los demás.",
            mnemonicTip = "Secador = sin hielo | Válvula 4 vías = protege el resto de circuitos.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_20_3",
            lessonId = 20,
            title = "Freno de Muelle sin Presión de Aire",
            frontQuestion = "¿Qué ocurre en un circuito neumático si se pierde toda la presión de aire?",
            backAnswer = "Los muelles acumuladores del freno de estacionamiento/emergencia se liberan y bloquean automáticamente las ruedas.",
            mnemonicTip = "En camión el aire DESBLOQUEA los muelles: sin aire, el camión frena solo.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_20_4",
            lessonId = 20,
            title = "Uso del Freno Motor, ABS y EBS",
            frontQuestion = "¿Qué error anula la eficacia del freno motor y qué aporta el EBS?",
            backAnswer = "Pisar el embrague o poner punto muerto desconecta el freno motor. El EBS transmite la orden de frenado electrónicamente de forma instantánea y regula por carga de eje; el ABS evita bloqueos.",
            mnemonicTip = "Con freno motor activo: ¡nunca pises el embrague!",
            isTrapFocus = true
        ),

        // Lección 21: Motor, AdBlue, Suspensión y Neumáticos
        FlashcardEntity(
            id = "fc_21_1",
            lessonId = 21,
            title = "AdBlue (Sistema SCR)",
            frontQuestion = "¿Dónde se echa el AdBlue y qué ocurre si se agota el depósito?",
            backAnswer = "Se echa en su propio depósito separado (tapón azul, NUNCA en el gasóleo) para reducir NOx en el catalizador SCR. Si se vacía, limita la potencia e impide volver a arrancar.",
            mnemonicTip = "AdBlue = depósito azul separado; si llega a 0, el camión no vuelve a arrancar.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_21_2",
            lessonId = 21,
            title = "Profundidad y Presión de Neumáticos",
            frontQuestion = "¿Cuál es la profundidad mínima legal del dibujo y cuándo se mide la presión?",
            backAnswer = "Mínimo legal 1,6 mm en ranuras principales. La presión se mide siempre EN FRÍO. En ruedas gemelas, baja presión provoca roce entre flancos e incendio.",
            mnemonicTip = "1,6 mm mínimo legal | Presión en frío | Ojo al roce en gemelas.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_21_3",
            lessonId = 21,
            title = "Reventón de Neumático Delantero",
            frontQuestion = "¿Cómo debe actuar el conductor si revienta un neumático delantero en marcha?",
            backAnswer = "Sujetar el volante con firmeza para mantener la trayectoria, NO frenar bruscamente, levantar el pie del acelerador y decelerar suavemente con el motor.",
            mnemonicTip = "¡NUNCA pises el freno de golpe ante un reventón delantero!",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_21_4",
            lessonId = 21,
            title = "Lectura del Flanco y Cadenas de Nieve",
            frontQuestion = "¿Qué indica '11 R 22.5' y dónde se montan las cadenas para nieve en un camión?",
            backAnswer = "11 pulgadas de ancho, construcción Radial (R) y llanta de 22,5 pulgadas. Las cadenas (o neumáticos de invierno) deben montarse en las ruedas del eje motriz.",
            mnemonicTip = "Cadenas siempre en el eje MOTRIZ.",
            isTrapFocus = false
        ),

        // Lección 22: Conducción Eficiente y Emergencias (PAS / V-16)
        FlashcardEntity(
            id = "fc_22_1",
            lessonId = 22,
            title = "Zona Verde y Corte de Inyección",
            frontQuestion = "¿Cómo se logra el menor consumo en un camión moderno?",
            backAnswer = "Manteniendo el motor en la zona verde del cuentarrevoluciones y dejando rodar por inercia con una marcha engranada sin acelerar (consumo cero, mejor que punto muerto).",
            mnemonicTip = "Marcha metida sin acelerar = 0 consumo | Punto muerto = sí gasta ralentí.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_22_2",
            lessonId = 22,
            title = "Extintor Obligatorio e Incendio en Motor",
            frontQuestion = "¿Es obligatorio el extintor en camiones > 3.500 kg y cómo se apaga un incendio?",
            backAnswer = "Sí, siempre obligatorio. Dirigir el chorro a la base de las llamas en zigzag a favor del viento; en incendio de motor, preparar el extintor antes y entreabrir el capó solo una rendija.",
            mnemonicTip = "Capó abierto de golpe = llamarada. Entreabrir rendija con extintor listo.",
            isTrapFocus = false
        ),
        FlashcardEntity(
            id = "fc_22_3",
            lessonId = 22,
            title = "Chaleco, Baliza V-16 y Cinturón Reparto (2026)",
            frontQuestion = "¿Cómo señalizar una avería en carretera desde 2026 y qué cambia para el cinturón de repartidores (RD 518/2026)?",
            backAnswer = "Luces de emergencia, chaleco reflectante ANTES de bajar y baliza V-16 conectada en lo más alto del camión (obligatoria desde 01/01/2026, sustituye triángulos). Además, RD 518/2026 obliga a llevar cinturón en todo reparto urbano.",
            mnemonicTip = "2026: V-16 conectada obligatoria (adiós triángulos) + cinturón SIEMPRE incluso cargando/descargando.",
            isTrapFocus = true
        ),
        FlashcardEntity(
            id = "fc_22_4",
            lessonId = 22,
            title = "Protocolo PAS en Accidente",
            frontQuestion = "¿Cuál es el orden correcto de actuación en un accidente (PAS)?",
            backAnswer = "1. Proteger la zona; 2. Avisar al 112; 3. Socorrer a los heridos sin moverlos ni quitar el casco a motoristas (salvo peligro inminente de incendio o asfixia).",
            mnemonicTip = "P-A-S: Proteger -> Avisar -> Socorrer.",
            isTrapFocus = false
        )
    )
}
