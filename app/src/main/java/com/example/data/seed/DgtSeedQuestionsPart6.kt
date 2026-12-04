package com.example.data.seed

import com.example.data.model.QuestionEntity

object DgtSeedQuestionsPart6 {

    fun questions(): List<QuestionEntity> = listOf(
        // LECCIÓN 12 NUEVAS (7) -> total 10
        QuestionEntity(
            id = "q_n_12_1",
            lessonId = 12,
            statement = "Ante un puente estrecho con la señal R-5 (círculo rojo con flecha negra ascendente y flecha roja descendente hacia nuestro sentido), ¿qué significa?",
            optionA = "Que usted tiene prioridad de paso en el estrechamiento.",
            optionB = "Que tiene prioridad el sentido contrario: está prohibido entrar si ello obliga a detenerse a los vehículos que vienen de frente.",
            optionC = "Que la vía es de sentido único.",
            correctOption = 1,
            explanation = "En la señal R-5 la flecha roja apunta hacia nuestro sentido, prohibiéndonos entrar en el estrechamiento si podemos obligar a los vehículos que circulan en sentido contrario a detenerse.",
            isTrickQuestion = true,
            trickWarning = "¡Regla visual infalible! En R-5 (círculo rojo) y R-6 (cuadrado azul), la flecha ROJA pierde la prioridad."
        ),
        QuestionEntity(
            id = "q_n_12_2",
            lessonId = 12,
            statement = "En un estrechamiento sin señalizar en terreno llano coinciden un camión de 18 toneladas y un autobús de pasajeros. ¿Quién tiene prioridad?",
            optionA = "El camión por transportar mercancías.",
            optionB = "El autobús, ya que en el orden reglamentario los autobuses tienen preferencia sobre camiones y furgones.",
            optionC = "El primero que haga ráfagas de luz.",
            correctOption = 1,
            explanation = "En el orden oficial de estrechamientos sin señal en llano, los vehículos destinados al transporte colectivo de viajeros (autobuses) preceden a los camiones, tractocamiones y furgones.",
            isTrickQuestion = true,
            trickWarning = "¡Orden oficial! Autobuses pasan ANTES que camiones en llano sin señal."
        ),
        QuestionEntity(
            id = "q_n_12_3",
            lessonId = 12,
            statement = "En un tramo estrecho en llano sin señalizar coinciden un camión de 14 t y un vehículo especial que excede las masas o dimensiones establecidas. ¿Quién pasa primero?",
            optionA = "El vehículo especial que excede masas/dimensiones (ocupa el 1º lugar en el orden de preferencia).",
            optionB = "El camión de 14 toneladas.",
            optionC = "Ninguno, deben esperar a la Guardia Civil.",
            correctOption = 0,
            explanation = "El primer puesto absoluto en estrechamientos en llano sin señalizar corresponde a los vehículos especiales y transportes especiales que excedan masas o dimensiones máximas.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_12_4",
            lessonId = 12,
            statement = "Si dos camiones de la misma categoría coinciden en un paso estrecho en llano sin señalizar y no pueden cruzarse, ¿quién tiene preferencia de paso?",
            optionA = "El que tenga que dar marcha atrás una mayor distancia.",
            optionB = "El que haya entrado con las luces largas.",
            optionC = "Siempre el que circula hacia el norte.",
            correctOption = 0,
            explanation = "Cuando dos vehículos que coinciden en un estrechamiento en llano pertenecen al mismo tipo, pasa primero el que tuviera que recorrer mayor distancia marcha atrás (y si fuera igual, el de mayor anchura, longitud o MMA).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_12_5",
            lessonId = 12,
            statement = "Dos camiones iguales coinciden en un paso estrecho llano y ambos tendrían que retroceder exactamente 30 metros. Uno mide 11 m de largo y el otro 8 m (misma anchura). ¿Quién tiene preferencia?",
            optionA = "El camión de 11 metros de longitud.",
            optionB = "El camión de 8 metros por ser más maniobrable.",
            optionC = "El que circule más rápido.",
            correctOption = 0,
            explanation = "A igualdad de categoría y de distancia marcha atrás, tiene preferencia el de mayor anchura, y a igual anchura, el de mayor longitud o mayor MMA.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_12_6",
            lessonId = 12,
            statement = "A partir de qué porcentaje de inclinación se considera reglamentariamente un tramo como de 'gran pendiente' a efectos de prioridad en estrechamientos?",
            optionA = "A partir del 5% de inclinación.",
            optionB = "A partir del 7% de inclinación (incluido).",
            optionC = "Únicamente a partir del 12%.",
            correctOption = 1,
            explanation = "El Reglamento General de Circulación define como tramos de gran pendiente aquellos que tienen una inclinación mínima del 7%.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_12_7",
            lessonId = 12,
            statement = "¿Qué indica la señal cuadrada azul R-6 con una flecha blanca grande ascendente y una flecha roja pequeña en sentido contrario?",
            optionA = "Prioridad en nuestro sentido de la marcha respecto al sentido contrario en un estrechamiento.",
            optionB = "Obligación de ceder el paso al sentido contrario.",
            optionC = "Calzada de sentido único sin tráfico de frente.",
            correctOption = 0,
            explanation = "La señal R-6 indica que usted tiene prioridad de paso en el paso estrecho frente a los vehículos que vengan en sentido contrario (aunque si ya hubiera entrado uno de frente, no debe forzar el cruce).",
            isTrickQuestion = false
        ),

        // LECCIÓN 13 NUEVA (1) -> total 10
        QuestionEntity(
            id = "q_n_13_1",
            lessonId = 13,
            statement = "¿Qué vehículos tienen prohibido el paso ante la señal circular de prohibición R-108 (camión con caja de color naranja o llamas encima)?",
            optionA = "Los vehículos que transportan mercancías peligrosas que deban llevar los paneles naranjas ADR.",
            optionB = "Todos los camiones frigoríficos de alimentos.",
            optionC = "Únicamente los autobuses escolares.",
            correctOption = 0,
            explanation = "La señal R-108 prohíbe la entrada a vehículos que transporten mercancías peligrosas señalizadas reglamentariamente (R-109 prohíbe explosivos/inflamables y R-110 contaminantes del agua).",
            isTrickQuestion = false
        ),

        // LECCIÓN 14 NUEVAS (4) -> total 10
        QuestionEntity(
            id = "q_n_14_1",
            lessonId = 14,
            statement = "¿Cuándo se considera que un camión estacionado constituye un riesgo o grave obstáculo a la circulación por estrechamiento?",
            optionA = "Cuando la distancia entre el camión y el borde opuesto de la calzada o una marca longitudinal continua sea inferior a 3 metros (sin permitir el paso seguro).",
            optionB = "Solo si la calle mide menos de 2 metros.",
            optionC = "Únicamente si está estacionado en doble fila durante más de 1 hora.",
            correctOption = 0,
            explanation = "Queda prohibido parar o estacionar cuando el espacio libre que quede entre el vehículo y el borde opuesto o marca continua sea inferior a 3 metros, o cuando impida el giro de otros vehículos.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_14_2",
            lessonId = 14,
            statement = "Durante la descarga de palés en una calle comercial, ¿está permitido depositar temporalmente los palés sobre la acera junto al camión?",
            optionA = "No, está prohibido depositar la mercancía en la calzada, arcén o zonas peatonales durante la carga y descarga.",
            optionB = "Sí, siempre que no pasen más de 30 minutos.",
            optionC = "Sí, si se deja un paso de 50 cm para peatones.",
            correctOption = 0,
            explanation = "El Reglamento prohíbe depositar la mercancía en la calzada, arcén o aceras; debe trasladarse directamente desde el camión hasta el local o almacén.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_14_3",
            lessonId = 14,
            statement = "Además de aplicar el freno de estacionamiento y colocar calzos en pendiente sensible, ¿qué velocidad de la caja de cambios debe dejar engranada al estacionar un camión en una cuesta arriba (ascendente)?",
            optionA = "La primera velocidad.",
            optionB = "La marcha atrás.",
            optionC = "Siempre punto muerto.",
            correctOption = 0,
            explanation = "En pendiente ascendente se deja puesta la 1ª velocidad (en vehículos manuales); en pendiente descendente se engrana la marcha atrás (o posición P en automáticos).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_14_4",
            lessonId = 14,
            statement = "¿Está permitido utilizar piedras grandes encontradas en el arcén como calzos al estacionar un camión en pendiente?",
            optionA = "No, está prohibido sustituir los calzos reglamentarios por piedras u otros elementos improvisados que puedan quedar luego en la calzada.",
            optionB = "Sí, si el camión no supera las 12 toneladas.",
            optionC = "Sí, siempre que luego se aparten al arcén.",
            correctOption = 0,
            explanation = "Está prohibido usar piedras u objetos improvisados como calzos; un camión > 3.500 kg debe utilizar calzos reglamentarios adecuados y retirarlos al reanudar la marcha.",
            isTrickQuestion = false
        ),

        // LECCIÓN 15 NUEVAS (4) -> total 10
        QuestionEntity(
            id = "q_n_15_1",
            lessonId = 15,
            statement = "Tras pasar la ITV, su camión obtiene un resultado 'NEGATIVO' por fallo grave en los frenos neumáticos. ¿Cómo puede llevar el camión al taller?",
            optionA = "Únicamente mediante medios ajenos al propio vehículo (grúa o plataforma), pues queda prohibido circular por sus propios medios.",
            optionB = "Conduciendo despacio a menos de 40 km/h directamente al taller.",
            optionC = "Circulando de noche con las luces de emergencia.",
            correctOption = 0,
            explanation = "A diferencia de la ITV Desfavorable (que permite ir al taller por sus medios), una ITV Negativa detecta defectos muy graves que obligan a trasladar el camión exclusivamente en grúa.",
            isTrickQuestion = true,
            trickWarning = "¡Diferencia vital! ITV Desfavorable = al taller rodando; ITV Negativa = prohibido rodar, solo en grúa."
        ),
        QuestionEntity(
            id = "q_n_15_2",
            lessonId = 15,
            statement = "Si instala una plataforma elevadora trasera o un gancho de remolque homologado (reforma de importancia) en un camión ya matriculado, ¿qué trámite es obligatorio?",
            optionA = "Someter el camión a una inspección técnica (ITV) extraordinaria para legalizar y anotar la reforma en la tarjeta ITV antes de circular.",
            optionB = "Esperar simplemente hasta la siguiente ITV periódica anual.",
            optionC = "Ninguno si la pieza tiene marcado CE.",
            correctOption = 0,
            explanation = "Toda reforma de importancia en un vehículo debe legalizarse presentando el vehículo en una estación ITV en el plazo reglamentario (15 días) para anotarla en la tarjeta técnica.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_15_3",
            lessonId = 15,
            statement = "¿Qué datos principales contiene el Permiso de Circulación de un camión?",
            optionA = "Matrícula, fecha de primera matriculación, titular, servicio al que se destina y datos básicos de identificación del vehículo.",
            optionB = "Únicamente las dimensiones exactas de los neumáticos homologados.",
            optionC = "El saldo de puntos del conductor habitual.",
            correctOption = 0,
            explanation = "El permiso de circulación acredita la matriculación y titularidad del vehículo; las características técnicas y reformas constan en la Tarjeta ITV.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_15_4",
            lessonId = 15,
            statement = "¿Qué plazo máximo tiene un particular o empresa que vende su camión para notificar la transmisión en la Jefatura de Tráfico (DGT)?",
            optionA = "10 días desde la fecha de venta (y el comprador 30 días para solicitar el nuevo permiso de circulación a su nombre).",
            optionB = "6 meses.",
            optionC = "Únicamente cuando caduque la ITV.",
            correctOption = 0,
            explanation = "El vendedor debe comunicar la venta en 10 días (para quedar exento de responsabilidad de multas/impuestos posteriores) y el adquirente solicitar el cambio de titularidad en 30 días.",
            isTrickQuestion = false
        ),

        // LECCIÓN 16 NUEVAS (4) -> total 10
        QuestionEntity(
            id = "q_n_16_1",
            lessonId = 16,
            statement = "¿En cuál de los siguientes casos está EXENTO el conductor de un camión > 3.500 kg de poseer la tarjeta CAP?",
            optionA = "Cuando transporta enseres personales de su propia mudanza en uso estrictamente privado no comercial (o vehículos de emergencias/pruebas técnicas sin carga comercial).",
            optionB = "Cuando realiza transporte público de mercancías únicamente dentro de su provincia.",
            optionC = "Cuando el camión tiene menos de 7.500 kg de MMA en reparto comercial.",
            correctOption = 0,
            explanation = "El CAP es obligatorio tanto en C1 como en C para transporte profesional/comercial (incluso dentro de la propia ciudad). Solo están exentos los usos privados no comerciales, emergencias, fuerzas armadas y pruebas técnicas.",
            isTrickQuestion = true,
            trickWarning = "¡No hay exención por ámbito provincial ni por ser camión de 7.500 kg! Si es transporte comercial, exige CAP."
        ),
        QuestionEntity(
            id = "q_n_16_2",
            lessonId = 16,
            statement = "En un panel naranja ADR de un camión cisterna aparece el código superior 'X33'. ¿Qué indica la letra 'X' delante de las cifras?",
            optionA = "Que está terminantemente prohibido echar agua sobre la materia en caso de incendio o fuga, pues reacciona peligrosamente.",
            optionB = "Que la mercancía está exenta de normas de velocidad.",
            optionC = "Que puede circular por túneles sin restricción.",
            correctOption = 0,
            explanation = "En el código de peligro ADR, la letra 'X' precediendo al número indica reacción peligrosa con el agua (prohibido utilizar agua como agente extintor). Dos cifras iguales indican peligro intensificado.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_16_3",
            lessonId = 16,
            statement = "¿Qué identifica el convenio o certificación 'ATP' visible mediante placas en las cajas de determinados camiones?",
            optionA = "Vehículos acondicionados destinados al transporte internacional de mercancías perecederas (alimentos a temperatura controlada).",
            optionB = "Camiones de transporte de ganado vivo exclusivamente.",
            optionC = "Vehículos dotados de tacógrafo inteligente de 2ª generación.",
            correctOption = 0,
            explanation = "El acuerdo ATP regula los vehículos isotermos, refrigerantes, frigoríficos y caloríficos para el transporte de mercancías perecederas (como IN, IR, FRC).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_16_4",
            lessonId = 16,
            statement = "¿Qué documento acredita las condiciones de contratación y el origen/destino/peso de la mercancía transportada en un servicio público por carretera?",
            optionA = "La carta de porte (o documento de control administrativo equivalente).",
            optionB = "La tarjeta ITV exclusivamente.",
            optionC = "El recibo del impuesto de circulación municipal.",
            correctOption = 0,
            explanation = "La carta de porte / documento de control refleja cargador, transportista, destinatario, naturaleza y peso de la mercancía, siendo exigible en inspecciones de transporte.",
            isTrickQuestion = false
        ),

        // LECCIÓN 17 NUEVAS (3) -> total 10
        QuestionEntity(
            id = "q_n_17_1",
            lessonId = 17,
            statement = "En un tacógrafo digital con dos ranuras, cuando conducen dos conductores en equipo, ¿en qué ranura debe insertar su tarjeta el conductor que va al volante en ese momento?",
            optionA = "Siempre en la ranura 1 (conductor), y el compañero que va de acompañante en la ranura 2.",
            optionB = "Indistintamente en cualquiera de las dos ranuras.",
            optionC = "El conductor al volante siempre en la ranura 2.",
            correctOption = 0,
            explanation = "La ranura 1 registra la conducción del titular que está al volante; cuando intercambian el puesto en ruta, deben intercambiar las tarjetas entre las ranuras 1 y 2.",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_17_2",
            lessonId = 17,
            statement = "¿Qué son las cuatro tarjetas oficiales que existen para el sistema de tacógrafo digital?",
            optionA = "Tarjeta de conductor (blanca), tarjeta de empresa (amarilla), tarjeta de centro de ensayo/taller (roja) y tarjeta de control/autoridad (azul).",
            optionB = "Solo existen tarjetas de conductor y de taller.",
            optionC = "Tarjeta de propietario, de carga, de ITV y de peaje.",
            correctOption = 0,
            explanation = "Existen 4 tipos de tarjetas inteligentes: Conductor (uso personal), Empresa (bloqueo y descarga de datos), Centro de ensayo (calibrado) y Control (agentes e inspectores).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_17_3",
            lessonId = 17,
            statement = "Al insertar la tarjeta en el tacógrafo al comienzo de la jornada laboral, ¿qué operación debe realizar el conductor?",
            optionA = "Efectuar las entradas manuales del periodo transcurrido desde la última extracción (descanso/otros trabajos) e introducir el país donde comienza el servicio.",
            optionB = "No hacer nada hasta llevar 4 horas conduciendo.",
            optionC = "Borrar los datos del mes anterior.",
            correctOption = 0,
            explanation = "Para que no queden lagunas en el registro, al introducir la tarjeta deben confirmarse manualmente las actividades realizadas mientras estuvo fuera (descanso, otros trabajos, disponibilidad) y el país de inicio/fin.",
            isTrickQuestion = false
        ),

        // LECCIÓN 19 NUEVAS (3) -> total 10
        QuestionEntity(
            id = "q_n_19_1",
            lessonId = 19,
            statement = "En una prueba de alcoholemia en sangre, ¿cuál es el límite máximo legal permitido para el conductor de un camión > 3.500 kg (mayor de 18 años)?",
            optionA = "0,30 gramos por litro de sangre.",
            optionB = "0,50 gramos por litro de sangre.",
            optionC = "0,15 gramos por litro de sangre.",
            correctOption = 0,
            explanation = "La tasa máxima para transporte de mercancías > 3.500 kg es de 0,15 mg/l en AIRE espirado o su equivalente de 0,30 g/l en SANGRE.",
            isTrickQuestion = true,
            trickWarning = "¡Ojo con las unidades! 0,15 es en mg/l (aire); 0,30 es en g/l (sangre)."
        ),
        QuestionEntity(
            id = "q_n_19_2",
            lessonId = 19,
            statement = "¿Qué sanción administrativa conlleva dar positivo por presencia de drogas en el organismo mientras se conduce un camión?",
            optionA = "Infracción muy grave con multa de 1.000 euros y pérdida de 6 puntos del permiso (tolerancia cero).",
            optionB = "Solo una multa leve si el conductor no muestra síntomas.",
            optionC = "Pérdida de 2 puntos únicamente.",
            correctOption = 0,
            explanation = "La mera presencia de drogas tóxicas, estupefacientes o sustancias psicotrópicas en el organismo (salvo prescripción médica sin alteración de facultades) es infracción muy grave con 1.000 € y 6 puntos (y delito penal si afecta la conducción).",
            isTrickQuestion = false
        ),
        QuestionEntity(
            id = "q_n_19_3",
            lessonId = 19,
            statement = "¿Qué factores alargan notablemente el 'tiempo de reacción' de un conductor profesional?",
            optionA = "La fatiga, el sueño, el alcohol, ciertos medicamentos, el estrés y el uso del teléfono móvil o navegador en marcha.",
            optionB = "Circular por una carretera seca de día en buen estado.",
            optionC = "Llevar la suspensión neumática activada.",
            correctOption = 0,
            explanation = "En condiciones normales el tiempo de reacción ronda 0,75-1 segundo, pero la fatiga, alcohol, medicamentos sedantes o distracciones pueden duplicarlo o triplicarlo.",
            isTrickQuestion = false
        ),

        // LECCIÓN 22 NUEVA (1) -> total 10
        QuestionEntity(
            id = "q_n_22_1",
            lessonId = 22,
            statement = "Si un camión queda inmovilizado por avería en la calzada o arcén, ¿dónde debe colocarse el dispositivo luminoso de preseñalización V-16?",
            optionA = "En la parte más alta posible del vehículo inmovilizado (como el techo de la cabina) garantizando su máxima visibilidad, sin necesidad de caminar por la calzada.",
            optionB = "En el suelo a 150 metros detrás del camión.",
            optionC = "Dentro de la guantera para evitar que se moje.",
            correctOption = 0,
            explanation = "La baliza luminosa V-16 conectada sustituye a los triángulos reduciendo el riesgo de atropello al evitar caminar por la calzada: se coloca en el punto más alto posible de la cabina/vehículo para visibilidad a 360 grados.",
            isTrickQuestion = false
        )
    )
}
