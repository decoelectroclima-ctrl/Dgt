package com.example.data.seed

object DgtAudioGuidesPart3 {

    fun guides(): List<LessonAudioGuide> = listOf(
        // LECCIÓN 16
        LessonAudioGuide(
            lessonId = 16,
            estimatedAudioMinutes = 6,
            overview = "Explicación de transporte profesional: CAP inicial (280/140 h) y continuo (35 h cada 5 años), exenciones, autorizaciones MDP/MPC, ADR (panel naranja) y ATP.",
            sections = listOf(
                AudioSection(
                    title = "1. El CAP: cualificación inicial y formación continua",
                    spokenText = "Entramos en el Tema 16, normativa de transporte profesional. El Certificado de Aptitud Profesional, o CAP, es obligatorio para cualquier conductor que realice transporte público o privado de mercancías por carretera en vehículos que requieran los permisos C1, C, C1+E o C+E, salvo exenciones muy concretas. Existen dos vías de obtención inicial con examen oficial: la cualificación inicial ordinaria de doscientas ochenta horas, que permite conducir el permiso C desde los dieciocho años; y la cualificación inicial acelerada de ciento cuarenta horas, que solo permite usar el C a partir de los veintiún años y el C1 desde los dieciocho. Una vez obtenido el CAP, deberás renovarlo cada CINCO años realizando un curso de formación continua de treinta y cinco horas, que NO tiene examen final."
                ),
                AudioSection(
                    title = "2. Exenciones del CAP que suelen ser trampa",
                    spokenText = "No necesitas CAP en casos muy tasados por la ley: vehículos cuya velocidad máxima autorizada no supere cuarenta y cinco kilómetros por hora; vehículos de las Fuerzas Armadas, Protección Civil, bomberos o fuerzas de orden público; vehículos en pruebas técnicas en carretera; vehículos utilizados en situaciones de emergencia o salvamento; y transporte privado particular de bienes propios SIN carácter comercial ni retribución profesional, o cuando la conducción no sea la actividad principal del trabajador y transporte material o equipos propios para el ejercicio de su oficio."
                ),
                AudioSection(
                    title = "3. Autorizaciones MDP / MPC y carta de porte",
                    spokenText = "Todo transporte de mercancías en vehículos pesados necesita autorización administrativa salvo exenciones de masa mínima. Si realizas transporte por cuenta ajena cobrando portes a clientes, es transporte público y necesitas tarjeta MDP, Mercancías Discrecional Público. Si transportas exclusivamente mercancía propia de tu empresa como complemento de su actividad principal, necesitas autorización MPC, Mercancías Privado Complementario. Además, en el transporte público de carga por carretera se documenta la operación mediante carta de porte o documento de control administrativo a bordo."
                ),
                AudioSection(
                    title = "4. Mercancías peligrosas (ADR) y perecederas (ATP)",
                    spokenText = "Cuando se transportan mercancías peligrosas bajo el acuerdo ADR, el camión lleva paneles rectangulares naranjas retrorreflectantes. Si el panel lleva números: el número SUPERIOR indica el código de peligro —por ejemplo el treinta y tres es líquido muy inflamable, y si va precedido de la letra X significa que reacciona peligrosamente con el AGUA y está prohibido apagarlo con agua—; y el número INFERIOR de cuatro dígitos es el número ONU que identifica exactamente la materia transportada. Por su parte, el acuerdo ATP regula el transporte internacional de mercancías perecederas a temperatura controlada en vehículos isotermos, refrigerantes o frigoríficos."
                ),
                AudioSection(
                    title = "5. Claves rápidas del Tema 16",
                    spokenText = "Memoriza estos cuatro pares: CAP inicial 280 o 140 horas con examen; CAP continuo 35 horas cada 5 años SIN examen. MDP es Público; MPC es Privado Complementario. En el panel naranja ADR, arriba el Peligro con X de prohibida el agua, abajo el número ONU del producto. Y ATP es para alimentos perecederos."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Cifras CAP",
                    title = "280 / 140 (con examen) -> 35 h cada 5 años (sin examen)",
                    trick = "Cualificación inicial: 280 h (C a los 18) o 140 h (C a los 21) con test de 100 preguntas. Continua: 35 h cada 5 años solo asistencia.",
                    example = "Conducir profesionalmente sin tarjeta CAP en vigor es infracción grave de transporte."
                ),
                MemorizationTechnique(
                    label = "Panel naranja ADR",
                    title = "Arriba = Peligro (X = NO agua) | Abajo = Producto ONU",
                    trick = "El peligro siempre está arriba (P de Peligro / Primer renglón); el código ONU de 4 cifras va abajo.",
                    example = "Panel X33 / 1203: muy inflamable, PROHIBIDO usar agua, materia 1203 (gasolina)."
                ),
                MemorizationTechnique(
                    label = "Siglas clave",
                    title = "MDP = Público · MPC = Privado · ADR = Peligrosas · ATP = Perecederas",
                    trick = "La última letra manda: P de Público (MDP) vs C de Complementario privado (MPC). A-T-P recuerda 'Alimentos a Temperatura Precisa'.",
                    example = "Un repartidor de muebles propios de su tienda usa MPC; una agencia de paquetería usa MDP."
                )
            )
        ),

        // LECCIÓN 17
        LessonAudioGuide(
            lessonId = 17,
            estimatedAudioMinutes = 7,
            overview = "Guía exhaustiva del tacógrafo digital: obligatoriedad, tarjeta de conductor (5 años), regla de 56 días a bordo, descargas 28/90 días, pictogramas y averías.",
            sections = listOf(
                AudioSection(
                    title = "1. Obligatoriedad del tacógrafo, 2,5–3,5 t (2026) y tarjeta",
                    spokenText = "El Tema 17 sobre el tacógrafo digital cae sin falta en casi todos los exámenes del Permiso C. El tacógrafo es obligatorio como regla general en vehículos dedicados al transporte de mercancías por carretera cuya MMA, incluido remolque o semirremolque, supere las tres coma cinco toneladas. Además, ¡novedad desde el uno de julio de dos mil veintiséis! El Paquete de Movilidad europeo exige también tacógrafo inteligente de segunda generación versión dos en furgonetas y comerciales ligeros de entre dos coma cinco y tres coma cinco toneladas cuando realicen transporte internacional o cabotaje. La tarjeta de conductor es de color blanco, estrictamente personal e intransferible, válida por CINCO años."
                ),
                AudioSection(
                    title = "2. La regla actualizada de los 56 días y descargas 28 / 90",
                    spokenText = "Atención máxima a la normativa vigente del Paquete de Movilidad europeo sobre qué debes presentar a un agente en carretera: el conductor debe llevar a bordo y poder presentar los registros del DÍA EN CURSO y de los CINCUENTA Y SEIS DÍAS ANTERIORES, es decir, cincuenta y seis días atrás además de hoy —antiguamente eran veintiocho, así que ten muchísimo cuidado de marcar cincuenta y seis días a bordo—. Ahora bien, ¿cada cuánto tiempo debe descargar la empresa o el autónomo los datos al ordenador? La descarga obligatoria de la tarjeta del conductor se sigue haciendo como máximo cada VEINTIOCHO días, mientras que la descarga de la memoria interna del tacógrafo del vehículo se realiza como máximo cada NOVENTA días."
                ),
                AudioSection(
                    title = "3. Los 4 pictogramas de actividad del tacógrafo",
                    spokenText = "Debes reconocer al instante los cuatro símbolos oficiales del selector de actividad. Primero, el VOLANTE: tiempo de conducción, que se selecciona automáticamente al ponerse en marcha el camión. Segundo, los MARTILLOS CRUZADOS: otros trabajos, como cargar o descargar mercancía, limpiar o revisar el camión; ¡trampa típica! Si estás descargando palés con la transpaleta, debes poner martillos, nunca cama de descanso. Tercero, el CUADRADO PARTIDO POR UNA DIAGONAL: tiempo de disponibilidad, por ejemplo esperar a que carguen el camión sabiendo de antemano cuánto tardarán, o viajar de segundo conductor en el asiento del acompañante mientras conduce tu compañero. Cuarto, la CAMA: pausas y descansos, momento en que dispones libremente de tu tiempo."
                ),
                AudioSection(
                    title = "4. Pérdida, robo o avería de la tarjeta y manipulación",
                    spokenText = "Qué pasa si pierdes, te roban o se estropea la tarjeta de conductor? Puedes seguir conduciendo SIN tarjeta durante un periodo máximo de QUINCE días naturales —o más si es imprescindible para devolver el vehículo a su base— siempre que puedas justificar la imposibilidad de presentarla y que imprimas un ticket diario al INICIO y otro al FINAL de la jornada anotando tu nombre, número de permiso o tarjeta y tu firma. Además, debes solicitar el duplicado de la tarjeta ante el organismo competente en un plazo máximo de SIETE días naturales. Y si se avería el aparato del tacógrafo, debe repararse en taller autorizado en el plazo máximo de una semana, registrando las actividades a mano en el reverso del papel de impresión. Recuerda que manipular o alterar el tacógrafo resta seis puntos del carnet."
                ),
                AudioSection(
                    title = "5. Síntesis numérica del Tema 17",
                    spokenText = "Repite estas cinco cifras del tacógrafo: cinco años de validez de tarjeta; cincuenta y seis días exigibles en carretera; veintiocho días para descargar la tarjeta; noventa días para descargar el camión; y siete días para pedir tarjeta nueva pudiendo circular máximo quince días imprimiendo inicio y fin firmados."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Regla 56 - 28 - 90",
                    title = "En carretera: 56 días | Descarga tarjeta: 28 d | Vehículo: 90 d",
                    trick = "Distingue control en carretera (hoy + 56 días anteriores) de obligación de descarga en oficina (tarjeta cada 28 días, memoria del tacógrafo cada 90 días).",
                    example = "Un guardia civil te pide registros en ruta: revisará hasta 56 días previos."
                ),
                MemorizationTechnique(
                    label = "4 Pictogramas",
                    title = "Volante (Conducir) · Martillos (Cargar) · Cuadrado (Esperar/Copiloto) · Cama (Libre)",
                    trick = "Si trabajas fuera del volante (carga/descarga/papeleo) -> Martillos. Si vas de copiloto en conducción en equipo -> Cuadrado partido (disponibilidad).",
                    example = "Nunca pongas la Cama mientras ayudas a descargar la carga."
                ),
                MemorizationTechnique(
                    label = "Pérdida/Avería",
                    title = "Pedir en 7 días · Circular máx. 15 días con 2 tickets firmados",
                    trick = "7 días naturales para solicitar sustitución; máximo 15 días naturales conduciendo sin ella imprimiendo ticket al inicio y al final.",
                    example = "Sin tarjeta debes anotar nombre, DNI/permiso y firmar cada ticket impreso."
                )
            )
        ),

        // LECCIÓN 18
        LessonAudioGuide(
            lessonId = 18,
            estimatedAudioMinutes = 8,
            overview = "Clase magistral sobre el Reglamento CE 561/2006: conducción 4h30, pausas 15+30, límites 9h/10h/56h/90h, descansos diarios (11h/9h) y semanales (45h/24h).",
            sections = listOf(
                AudioSection(
                    title = "1. Conducción ininterrumpida y la pausa fraccionada 15 + 30",
                    spokenText = "El Tema 18 es el corazón del Permiso C: los tiempos de conducción y descanso del Reglamento europeo quinientos sesenta y uno barra dos mil seis. Empezamos por la conducción ininterrumpida: después de conducir un máximo de CUATRO HORAS Y MEDIA, debes hacer obligatoriamente una pausa ininterrumpida de al menos CUARENTA Y CINCO minutos, salvo que inicies un periodo de descanso. Esa pausa de cuarenta y cinco minutos puede fraccionarse en dos bloques, pero ATENCIÓN AL ORDEN ESTRICTO porque es la trampa número uno del examen: primero una pausa de al menos QUINCE minutos y después otra pausa de al menos TREINTA minutos, intercaladas dentro de las cuatro horas y media. ¡Cuidado! Si paras primero treinta minutos y después quince minutos, NO es válido; el segundo bloque siempre debe ser de al menos treinta minutos."
                ),
                AudioSection(
                    title = "2. Conducción diaria, semanal y bisemanal",
                    spokenText = "Pasamos a los topes acumulados de conducción. El tiempo máximo de conducción DIARIA es de NUEVE horas. No obstante, puede ampliarse hasta un máximo de DIEZ horas como máximo DOS veces durante una misma semana. La semana a efectos de tacógrafo va fija desde las cero horas del LUNES hasta las veinticuatro horas del DOMINGO. En esa semana fija, la conducción semanal máxima es de CINCUENTA Y SEIS horas. Y en dos semanas consecutivas cualesquiera, el tiempo máximo de conducción bisemanal es de NOVENTA horas. Por ejemplo, si esta semana conduces cincuenta y seis horas, la semana siguiente como máximo podrás conducir treinta y cuatro horas para no pasar de noventa entre ambas."
                ),
                AudioSection(
                    title = "3. Descanso diario: normal (11 h o 3+9) y reducido (9 h)",
                    spokenText = "Veamos el descanso diario dentro de cada periodo de veinticuatro horas desde el final del descanso anterior. El descanso diario NORMAL es de al menos ONCE horas consecutivas. También puede tomarse un descanso diario normal fraccionado en dos periodos: el primero de al menos TRES horas ininterrumpidas y el segundo de al menos NUEVE horas ininterrumpidas, lo que suma doce horas. Por su parte, el descanso diario REDUCIDO es de al menos NUEVE horas pero inferior a once horas, y solo puedes hacer un máximo de TRES descansos diarios reducidos entre dos periodos de descanso semanal, sin tener que recuperar esas horas perdidas. En conducción en equipo de dos conductores, el ciclo de referencia se amplía de veinticuatro a TREINTA horas para hacer un descanso de al menos nueve horas."
                ),
                AudioSection(
                    title = "4. Descanso semanal (45 h / 24 h), prohibición en cabina y Art. 12",
                    spokenText = "A más tardar tras seis periodos consecutivos de veinticuatro horas desde el descanso semanal anterior, debes iniciar un descanso semanal. El descanso semanal NORMAL es de al menos CUARENTA Y CINCO horas consecutivas, y está TERMINANTEMENTE PROHIBIDO tomarlo en la cabina del camión: el empresario debe costear un alojamiento adecuado con cama y sanitarios. El descanso semanal REDUCIDO es de al menos VEINTICUATRO horas, pero en este caso SÍ debes compensar las horas que faltan hasta las cuarenta y cinco tomándolas en bloque junto a otro descanso de al menos nueve horas antes de que finalice la TERCERA semana siguiente. En dos semanas consecutivas debes hacer al menos dos descansos normales de cuarenta y cinco, o uno normal de cuarenta y cinco y uno reducido de al menos veinticuatro. Finalmente, el artículo doce permite excepcionalmente superar el límite de conducción diario o semanal en una hora —o en dos horas tras hacer una pausa de treinta minutos— únicamente para regresar al domicilio o centro de trabajo a tomar el descanso semanal, anotando el motivo manualmente en un ticket al llegar."
                ),
                AudioSection(
                    title = "5. Tabla mental ultrarrápida CE 561/2006",
                    spokenText = "Repite toda la secuencia sin respirar: cuatro horas y media con pausa de cuarenta y cinco o quince más treinta en ese orden; nueve horas al día o diez dos veces; cincuenta y seis a la semana y noventa en dos; once horas de descanso diario o tres más nueve, y reducido de nueve hasta tres veces; y cuarenta y cinco semanales fuera de cabina o veinticuatro compensando antes del fin de la tercera semana."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Orden estricto",
                    title = "15 primero + 30 después (NUNCA 30 + 15)",
                    trick = "Si fraccionas la pausa de 45 min en las 4h30 de conducción, el primer tramo >=15 min y el segundo >=30 min siempre.",
                    example = "Conduces 2h, paras 30 min, conduces 2h30 y paras 15 min -> INFRACCIÓN porque el último tramo fue <30 min."
                ),
                MemorizationTechnique(
                    label = "Cadena de horas",
                    title = "4,5 -> 9 (10x2) -> 56 -> 90",
                    trick = "Tope seguido: 4h30 | Día: 9h (10h máx 2 días/semana) | Semana: 56h | Bisemanal: 90h (90 = 56 + 34).",
                    example = "Si esta semana haces 50h, la próxima solo puedes conducir 40h (50+40=90)."
                ),
                MemorizationTechnique(
                    label = "Descansos",
                    title = "Diario: 11 (o 3+9) / 9 (x3) | Semanal: 45 (fuera cabina) / 24 (compensa 3ª sem)",
                    trick = "Diario reducido de 9h máx 3 veces entre semanales y no se compensa. Semanal normal 45h prohibido dormir en cabina; reducido >=24h se compensa antes del fin de la 3ª semana siguiente.",
                    example = "3 + 9 = 12h es válido como descanso diario normal fraccionado (el de 9h debe ir el segundo)."
                )
            )
        ),

        // LECCIÓN 19
        LessonAudioGuide(
            lessonId = 19,
            estimatedAudioMinutes = 5,
            overview = "Repaso de factor humano para conductores profesionales: tasa 0,15 mg/l, drogas, fatiga/microsueños, ángulos muertos con ciclistas y viento lateral.",
            sections = listOf(
                AudioSection(
                    title = "1. Tasa de alcohol 0,15 mg/l y tolerancia cero a drogas",
                    spokenText = "En el Tema 19 analizamos el factor humano aplicado al conductor profesional. Todo conductor de vehículos destinados al transporte de mercancías cuya MMA supere los tres mil quinientos kilogramos tiene una tasa máxima permitida de alcohol muy inferior a la de un turismo normal: CERO COMA QUINCE miligramos por litro en aire espirado, o cero coma treinta gramos por litro en sangre, independientemente de cuántos años de antigüedad tenga su carnet. Además, para conductores menores de dieciocho años rige la tasa cero coma cero. En cuanto a las drogas de abuso, existe tolerancia cero absoluta: conducir con presencia de drogas en el organismo supone infracción muy grave, retirada de seis puntos y posible delito."
                ),
                AudioSection(
                    title = "2. Fatiga, somnolencia, microsueños y distancia por segundo",
                    spokenText = "Pasar muchas horas en carretera recta o conducir de madrugada dispara el riesgo de fatiga y somnolencia. Con cansancio aparecen los peligrosísimos microsueños: breves instantes de uno a cuatro segundos en los que el conductor se queda dormido con los ojos abiertos sin percibir la vía. Piensa que a noventa kilómetros por hora un camión recorre VEINTICINCO metros en un solo segundo; en un microsueño de tres segundos avanzas setenta y cinco metros completamente ciego. Para evitarlo, respeta tus pausas cada cuatro horas y media o antes, ventila la cabina, hidrátate bien y evita comidas copiosas."
                ),
                AudioSection(
                    title = "3. Ángulos muertos y giros a la derecha en ciudad",
                    spokenText = "Uno de los mayores riesgos en entorno urbano y glorietas es el ángulo muerto situado en el flanco derecho y delante del morro del camión. Al girar a la derecha en una intersección urbana, un ciclista, un patinete o un peatón puede quedar oculto junto a la puerta del copiloto si no miras con atención el espejo de proximidad clase cinco y el gran angular clase cuatro. Por ello debes anticipar el intermitente, abrirte con precaución vigilando ambos lados y ceder siempre el paso a ciclistas y peatones que crucen la vía a la que giras."
                ),
                AudioSection(
                    title = "4. Viento lateral, efecto vela y adelantamiento a camiones",
                    spokenText = "Los camiones de caja cerrada o lona alta presentan una enorme superficie lateral expuesta al viento, lo que provoca el llamado efecto vela. Paradójicamente, el riesgo de vuelco o desplazamiento lateral por ráfagas de viento fuerte es MAYOR cuando el camión circula VACÍO que cuando va cargado, porque con menos peso los neumáticos ejercen menos adherencia contra el asfalto. Sujeta con firmeza el volante, modera la velocidad y extrema la precaución al salir de túneles o adelantar a otros vehículos grandes donde cesa bruscamente el efecto pantalla."
                ),
                AudioSection(
                    title = "5. Claves rápidas del Tema 19",
                    spokenText = "Graba tres datos fijos: alcohol profesional siempre cero quince en aire y cero treinta en sangre; a noventa por hora avanzas veinticinco metros cada segundo; y el viento lateral golpea más fuerte cuando vas vacío y al salir de zonas resguardadas."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Alcohol profesional",
                    title = ">3.500 kg = 0,15 mg/l aire (0,30 g/l sangre) SIEMPRE",
                    trick = "No importa que lleves 20 años de carnet: conduciendo un camión C tu límite nunca es 0,25, siempre es 0,15 mg/l.",
                    example = "Drogas con presencia en organismo: -6 puntos automáticamente."
                ),
                MemorizationTechnique(
                    label = "Velocidad por segundo",
                    title = "90 km/h = 25 m/s (divide km/h entre 3,6)",
                    trick = "A 90 km/h recorres 25 metros por segundo. Con fatiga el tiempo de reacción sube de 0,75 s a más de 1,5 s.",
                    example = "Un microsueño de 3 segundos a 90 km/h son 75 metros sin control."
                ),
                MemorizationTechnique(
                    label = "Viento lateral",
                    title = "Camión VACÍO = Mayor riesgo de efecto vela",
                    trick = "Cuanto menos lastre lleva una caja cerrada alta, más fácil la desplaza o vuelca una ráfaga lateral.",
                    example = "Cuidado al salir de túneles, viaductos o al terminar de adelantar a otro tráiler."
                )
            )
        ),

        // LECCIÓN 20
        LessonAudioGuide(
            lessonId = 20,
            estimatedAudioMinutes = 6,
            overview = "Explicación completa del sistema de frenado neumático en camiones: compresor, secador, calderines, válvula 4 vías, muelles acumuladores, fading, freno motor y retarder.",
            sections = listOf(
                AudioSection(
                    title = "1. Cómo funciona el circuito de frenos neumáticos",
                    spokenText = "El Tema 20 explica la mecánica de frenado de los camiones pesados, que usan aire comprimido en lugar de líquido hidráulico como los turismos. Todo empieza en el compresor accionado por el motor, que aspira aire atmosférico y lo comprime. Ese aire caliente y húmedo pasa por el secador de aire —que elimina la humedad mediante un cartucho desecante para evitar que el agua oxide válvulas o se congele en invierno bloqueando el circuito—. Después, el aire seco y limpio se almacena a alta presión en unos depósitos llamados calderines. Si un camión antiguo carece de secador automático, el conductor debe purgar periódicamente la válvula inferior de los calderines para vaciar el agua condensada."
                ),
                AudioSection(
                    title = "2. Válvula de 4 vías y muelles acumuladores de seguridad",
                    spokenText = "Desde el secador, el aire pasa por la válvula de protección de cuatro vías, cuya misión vital es dividir la instalación en circuitos independientes: servicio delantero, servicio trasero, freno de estacionamiento/emergencia y circuitos auxiliares o remolque. Si se rompe una manguera en un circuito, la válvula de cuatro vías cierra ese ramal para que no se pierda la presión en los demás. Y así funcionan los cilindros de freno de muelles acumuladores: en reposo o cuando cae peligrosamente la presión de aire, unos muelles gigantes se expanden y bloquean mecánicamente las ruedas; el aire a presión sirve precisamente para vencer esos muelles y soltar el freno de mano. Por eso, si se enciende el testigo rojo de baja presión de aire, debes detener el camión inmediatamente en lugar seguro antes de que quede inmovilizado en medio de la calzada."
                ),
                AudioSection(
                    title = "3. El temido efecto fading en bajadas prolongadas",
                    spokenText = "En puertos de montaña largos cuesta abajo aparece el mayor enemigo del camionero: el efecto fading. Si abusas continuamente del pedal de freno de servicio, los tambores, discos y zapatas se calientan a temperaturas extremas, perdiendo bruscamente su capacidad de fricción hasta dejarte prácticamente sin frenos. Para prevenir el fading debes engranar una marcha corta antes de iniciar la bajada, manteniendo el motor reteniendo, y utilizar los sistemas de frenado auxiliar o ralentizadores."
                ),
                AudioSection(
                    title = "4. Freno motor, retarder / intarder, ABS y EBS",
                    spokenText = "Distingue bien los ralentizadores auxiliares. El freno motor retiene el giro cerrando una mariposa en el escape y cortando la inyección; es fundamental saber que para que actúe el freno motor NO debes pisar el embrague ni poner punto muerto, porque el motor debe seguir conectado a las ruedas. El ralentizador hidráulico o eléctrico, llamado retarder o intarder, va acoplado a la caja de cambios o transmisión y frena suavemente sin desgastar pastillas, aunque recuerda una trampa típica: el retarder pierde eficacia a muy baja velocidad y NO sirve para detener completamente el camión hasta cero kilómetros por hora. Por último, el ABS evita el bloqueo de ruedas para mantener la dirección, y el EBS añade gestión electrónica que acorta el tiempo de reacción del aire y reparte la frenada según la carga de cada eje."
                ),
                AudioSection(
                    title = "5. Claves rápidas del Tema 20",
                    spokenText = "Recuerda la ruta del aire: compresor, secador o purga de calderines, válvula de cuatro vías y cámaras de freno con muelles acumuladores que frenan si falta aire. En bajadas, marcha corta más freno motor o retarder, nunca punto muerto ni abuso del pedal."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Ruta del aire",
                    title = "Compresor -> Secador -> Válvula 4 vías -> Calderines",
                    trick = "El secador quita agua/hielo (si no hay secador, purgar calderines). La válvula de 4 vías protege circuitos independientes ante fugas.",
                    example = "Testigo de baja presión neumática -> Detenerse INMEDIATAMENTE antes de que bloqueen los muelles."
                ),
                MemorizationTechnique(
                    label = "Efecto Fading",
                    title = "Sobrecalentamiento = Pérdida de frenada en bajadas",
                    trick = "Se evita con marchas cortas + freno motor + retarder antes de bajar, aplicando pedal solo con pulsaciones cortas si hace falta.",
                    example = "Pisar punto muerto en bajada anula el freno motor y dispara el riesgo de fading."
                ),
                MemorizationTechnique(
                    label = "Ralentizadores",
                    title = "Freno motor (sin embrague) · Retarder (NO para a 0 km/h)",
                    trick = "El retarder/intarder reduce velocidad sin gastar frenos, pero para inmovilizar a 0 km/h necesitas el freno de servicio.",
                    example = "EBS = Frenado electrónico más rápido y repartido según carga; ABS = Evita bloqueo para poder girar."
                )
            )
        ),

        // LECCIÓN 21
        LessonAudioGuide(
            lessonId = 21,
            estimatedAudioMinutes = 6,
            overview = "Mecánica práctica del camión: sistema SCR/AdBlue, suspensión neumática, neumáticos (1,6 mm, lectura 11 R 22.5, gemelas, reesculturado), reventón y cadenas.",
            sections = listOf(
                AudioSection(
                    title = "1. Catalizador SCR, AdBlue y suspensión neumática",
                    spokenText = "En el Tema 21 vemos el motor moderno y las ruedas del camión. Los camiones diésel actuales reducen los óxidos de nitrógeno contaminantes mediante un catalizador SCR que inyecta un aditivo llamado AdBlue, una disolución de urea al treinta y dos coma cinco por ciento en agua desmineralizada. El AdBlue se echa en un depósito independiente con tapón de color AZUL, y NUNCA debe mezclarse dentro del depósito de gasoil. Si el depósito de AdBlue se queda vacío, el sistema electrónico reduce drásticamente la potencia del motor e impedirá volver a arrancar el camión una vez parado el motor. Por otro lado, muchos camiones montan suspensión neumática por fuelles de aire, que mantiene constante la altura del chasis lleve mucha o poca carga y permite nivelar la caja con los muelles de carga."
                ),
                AudioSection(
                    title = "2. Neumáticos: 1,6 mm, presión en frío y nomenclatura",
                    spokenText = "Los neumáticos soportan toneladas sobre una pequeña huella. La profundidad mínima legal del dibujo en la banda de rodadura de un camión es de UNO COMA SEIS milímetros —igual que en turismos, aunque se recomienda cambiarlos antes si llevan carga pesada o llueve—. La presión de inflado debe comprobarse siempre EN FRÍO, antes de rodar, y nunca debe desinflarse un neumático caliente después de viajar porque al enfriarse quedaría por debajo de la presión correcta. En los flancos verás inscripciones como once R veintidós coma cinco: el primer número es el ancho nominal en pulgadas o milímetros, la letra R indica estructura radial y el último número indica el diámetro interior de la llanta en pulgadas. Los neumáticos marcados con la palabra inglesa REGROOVABLE permiten profundizar sus surcos en taller especializado, pero jamás deben reesculturarse si no llevan esa inscripción."
                ),
                AudioSection(
                    title = "3. Desgastes anómalos, ruedas gemelas y riesgo de incendio",
                    spokenText = "Aprende a diagnosticar la presión mirando el desgaste: un neumático con presión excesiva se desgasta más por el CENTRO de la banda y reduce la superficie de agarre; un neumático con poca presión se desgasta por los BORDES laterales, se calienta muchísimo y aumenta el consumo. Y atención a las ruedas GEMELAS traseras: si una rueda gemela pierde presión, se deforma abombándose por el flanco hasta tocar y rozar continuamente con su compañera, generando una fricción tan intensa que provoca reventón o incluso incendio del neumático. Además, revisa que no haya piedras atrapadas entre las dos ruedas gemelas porque pueden salir proyectadas como proyectiles."
                ),
                AudioSection(
                    title = "4. Actuación ante un reventón y uso de cadenas de nieve",
                    spokenText = "Si sufres un reventón en una rueda delantera en marcha, el camión tenderá a desviarse bruscamente hacia el lado de la rueda reventada. Debes sujetar el volante con ambas manos con mucha firmeza para mantener la trayectoria recta, NO pisar el freno bruscamente, levantar el pie del acelerador y dejar que el camión pierda velocidad suavemente reteniendo con marchas y freno motor hasta detenerte en un lugar seguro. Por último, en calzadas nevadas donde sean obligatorias las cadenas, en un camión rígido se montan SIEMPRE en las ruedas del EJE MOTRIZ."
                ),
                AudioSection(
                    title = "5. Claves rápidas del Tema 21",
                    spokenText = "Fija cinco conceptos: AdBlue de tapón azul en depósito aparte para SCR; dibujo mínimo uno coma seis milímetros y presión siempre en frío; ruedas gemelas bajas rozan flancos con peligro de incendio; reventón igual a volante firme y cero frenazos bruscos; y cadenas de nieve en el eje motriz."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "AdBlue / SCR",
                    title = "Tapón AZUL · Depósito aparte · Sin AdBlue NO arranca",
                    trick = "AdBlue (urea) reduce NOx en catalizador SCR. Nunca al gasoil. Si se agota limita potencia e impide rearranque.",
                    example = "La suspensión neumática nivela altura constante aunque varíe la carga."
                ),
                MemorizationTechnique(
                    label = "Regla neumáticos",
                    title = "1,6 mm mínimo · Presión en FRÍO · Centro=Mucho / Bordes=Poco",
                    trick = "Sobreinflado gasta el centro; subinflado gasta bordes. En gemelas bajas, los flancos rozan -> riesgo de reventón e incendio.",
                    example = "Solo se reescultura si pone 'REGROOVABLE' en el flanco."
                ),
                MemorizationTechnique(
                    label = "Emergencia rueda",
                    title = "Reventón: Volante firme + NO frenazo | Cadenas: Eje MOTRIZ",
                    trick = "Si revienta una delantera, no claves el freno o perderás el control. Las cadenas siempre van al eje que tracciona.",
                    example = "En un camión rígido de propulsión trasera, las cadenas se ponen en el eje trasero motriz."
                )
            )
        ),

        // LECCIÓN 22
        LessonAudioGuide(
            lessonId = 22,
            estimatedAudioMinutes = 6,
            overview = "Clase final sobre conducción eficiente (zona verde, retención en marcha), inspección diaria, uso de extintor, señal V-16 conectada y protocolo PAS.",
            sections = listOf(
                AudioSection(
                    title = "1. Conducción eficiente en camiones: zona verde e inercia",
                    spokenText = "Llegamos al Tema 22, el cierre perfecto para aprobar con nota y gastar menos combustible cada día. En el cuentarrevoluciones de todo camión viene marcada una franja o ZONA VERDE que indica el régimen óptimo de par motor y menor consumo específico. La regla de oro de la conducción eficiente es cambiar de marcha a bajas revoluciones manteniendo siempre la aguja dentro de esa zona verde, saltar marchas cuando el camión vaya ligero o llano, y aprovechar al máximo la enorme inercia del camión anticipando semáforos, glorietas y pendientes. Y atento a una pregunta trampa clásica: cuando te acerques a un semáforo o bajes una pendiente suave, levanta el pie del acelerador manteniendo una MARCHA ENGRANADA en lugar de poner punto muerto. Con marcha metida y sin pisar el acelerador el consumo es literalmente CERO litros por corte de inyección y conservas la retención del motor; en punto muerto, el motor sigue gastando gasoil al ralentí y pierdes seguridad."
                ),
                AudioSection(
                    title = "2. Inspección perimetral diaria antes de iniciar la ruta",
                    spokenText = "Antes de subir a la cabina cada mañana, realiza una inspección rápida alrededor del camión: comprueba visualmente la presión de las ruedas y que no haya piedras entre gemelas, verifica que luces, intermitentes, reflectantes y matrícula estén limpios y operativos, asegúrate de que la lona, cartolas, puertas traseras y calzos estén bien cerrados y sujetos, confirma ausencia de fugas bajo el motor o ejes y vigila que no haya peatones u obstáculos en los ángulos muertos cercanos al camión."
                ),
                AudioSection(
                    title = "3. Extintor obligatorio e incendios en el camión",
                    spokenText = "Todos los camiones de más de tres mil quinientos kilos deben llevar al menos un extintor homologado en perfecto estado de revisión y accesible rápidamente. Ante un conato de incendio en ruedas o carga, apunta con el extintor en movimientos en ZIGZAG a la BASE de las llamas, colocándote siempre de espaldas al viento para no inhalar humo ni recibir fuego. Si el incendio se produce bajo la cabina o capó del motor, NO lo abras de golpe porque la entrada brusca de oxígeno avivaría la combustión: entreábrelo apenas lo justo con el extintor preparado y dispara hacia la base del foco."
                ),
                AudioSection(
                    title = "4. Avería 2026: baliza V-16 conectada y cinturón en reparto (RD 518/2026)",
                    spokenText = "Si el camión queda inmovilizado por avería o emergencia en calzada o arcén: enciende inmediatamente las luces de emergencia y posición si es de noche; ponte el CHALECO reflectante homologado ANTES de bajar de la cabina; y coloca la baliza luminosa V-16 conectada a la plataforma DGT tres punto cero en el punto más alto posible del camión —es obligatoria desde el uno de enero de dos mil veintiséis, sustituyendo definitivamente a los antiguos triángulos—. Además, recuerda otra reforma clave del Real Decreto quinientos dieciocho barra dos mil veintiséis: queda suprimida la antigua exención de cinturón de seguridad para repartidores de mercancías en operaciones de carga y descarga urbana, por lo que es obligatorio llevarlo abrochado siempre. Finalmente, ante cualquier accidente aplica el protocolo PAS: Proteger, Avisar al ciento doce y Socorrer sin mover heridos ni retirar el casco a motoristas salvo peligro vital inminente."
                ),
                AudioSection(
                    title = "5. Despedida y trucos finales del Tema 22",
                    spokenText = "Resume esta lección final en tres imágenes: conduce en la zona verde aprovechando inercia con marcha metida para consumo cero; lleva siempre el cinturón incluso en reparto urbano, chaleco antes de bajar y baliza V-16 conectada en el techo; y en accidente, P-A-S en ese orden exacto sin mover heridos ni quitar cascos. Ya tienes los veintidós temas actualizados a diciembre de dos mil veintiséis para ir directo a por el APTO."
                )
            ),
            techniques = listOf(
                MemorizationTechnique(
                    label = "Consumo cero",
                    title = "Marcha engranada sin acelerar = 0,0 L/100 (NO punto muerto)",
                    trick = "En zona verde + anticipación: soltar acelerador con marcha metida corta la inyección totalmente; punto muerto gasta ralentí y es inseguro.",
                    example = "Cambiar pronto y saltar marchas (ej. 2ª -> 4ª -> 6ª) si el terreno es favorable."
                ),
                MemorizationTechnique(
                    label = "Fuego y avería",
                    title = "Extintor a la BASE en zigzag · Chaleco ANTES de bajar + V-16 techo",
                    trick = "En fuego de motor no abras de golpe el capó (entra oxígeno). Al bajar en carretera, chaleco puesto desde el asiento.",
                    example = "Si llevas mercancías peligrosas ADR, avisa inmediatamente del código del panel naranja al 112."
                ),
                MemorizationTechnique(
                    label = "Siglas PAS",
                    title = "Proteger -> Avisar (112) -> Socorrer (NO mover / NO quitar casco)",
                    trick = "Orden inalterable P-A-S. Protege la escena, llama al 112 con ubicación precisa y acompaña al herido sin mover su columna.",
                    example = "Solo se mueve a un herido si el vehículo arde o hay peligro vital inminente."
                )
            )
        )
    )
}
