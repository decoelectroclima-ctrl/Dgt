package com.example.data.seed

import com.example.data.model.FlashcardEntity
import com.example.data.model.LessonEntity

object DgtSeedLessonsAndCards {

    fun lessons(): List<LessonEntity> = listOf(
        LessonEntity(
            id = 1,
            number = 1,
            title = "El Permiso C, C1 y Requisitos",
            subtitle = "Edades, remolques hasta 750 kg, renovaciones y saldo de puntos",
            estimatedMinutes = 6,
            iconKey = "badge",
            summaryPoints = listOf(
                "El permiso C autoriza camiones > 3.500 kg de MMA, hasta 8 pasajeros + conductor (9 plazas totales), y un remolque ligero (MMA <= 750 kg).",
                "Edad mínima general: 21 años (o 18 años si se posee el CAP de cualificación inicial ordinaria de 280 horas; el CAP acelerado de 140 h no rebaja a 18 años).",
                "Requisito previo: ser titular del permiso B en vigor (sin exigir antigüedad mínima ni pasar antes por el permiso C1).",
                "Vigencia del permiso C: cada 5 años hasta cumplir los 65 años, y cada 3 años a partir de los 65 años.",
                "Permiso C1: camiones de MMA > 3.500 kg y <= 7.500 kg (edad 18 años). Obtener el C concede automáticamente el C1, pero el saldo de puntos sigue siendo único por conductor."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 2,
            number = 2,
            title = "Definiciones y Tipos de Vehículos",
            subtitle = "Camión vs. furgón, tara, MOM, MMA, MMTA y conjuntos",
            estimatedMinutes = 6,
            iconKey = "truck",
            summaryPoints = listOf(
                "Camión: automóvil de 4+ ruedas para mercancías cuya cabina NO está integrada en el resto de la carrocería (máx. 9 plazas incluido conductor). Furgón: cabina integrada.",
                "Tara: masa del vehículo en vacío sin combustible ni conductor. Masa en Orden de Marcha (MOM): incluye conductor (75 kg) y depósitos llenos al menos al 90%.",
                "MMTA: masa máxima técnica fijada por el fabricante. MMA: límite máximo legal para circular (nunca superior a la MMTA). Masa en Carga: peso efectivo real en circulación.",
                "Carga útil máxima = MMA - Tara (según documentación). Tractocamión: automóvil diseñado principalmente para arrastrar un semirremolque.",
                "Vehículo articulado (tráiler): tractocamión + semirremolque. Tren de carretera: automóvil (camión rígido) + remolque."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 3,
            number = 3,
            title = "Masas Máximas y Carga por Eje",
            subtitle = "MMA 2, 3 y 4 ejes, eje motor y tándem triaxial",
            estimatedMinutes = 6,
            iconKey = "scale",
            summaryPoints = listOf(
                "MMA camión rígido de 2 ejes: 18 toneladas. La masa en carga nunca debe superar la MMA sin autorización especial.",
                "MMA camión rígido de 3 ejes: 25 toneladas (26 toneladas si el eje motor lleva neumáticos dobles y suspensión neumática o equivalente).",
                "MMA camión rígido de 4 ejes (con dos ejes direccionales): 31 toneladas (32 toneladas con neumáticos dobles y suspensión neumática en eje motor).",
                "Eje simple motor máximo: 12 toneladas (actualizado Orden PJC/780/2025; antes 11,5 t). Eje simple no motor máximo: 10 toneladas.",
                "Conjuntos articulados y trenes de carretera (>= 5 ejes): MMA elevada hasta 44 toneladas (y hasta 46 t en transporte intermodal; eje tándem triaxial: 21 t si < 1,30 m y 24 t entre 1,30 m y < 1,40 m)."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 4,
            number = 4,
            title = "Dimensiones y Transportes Especiales",
            subtitle = "Longitudes, anchuras (2,55 / 2,60 m), alturas y señal V-2",
            estimatedMinutes = 6,
            iconKey = "dimensions",
            summaryPoints = listOf(
                "Longitud máxima camión rígido: 12,00 m. Vehículo articulado (tráiler): 16,50 m. Tren de carretera: 18,75 m (portavehículos cargados hasta 20,55 m; megacamiones euromodulares hasta 32 m y 72 t).",
                "Anchura máxima general: 2,55 m. Vehículos acondicionados (isotermos, refrigerantes o frigoríficos con pared >= 45 mm): 2,60 m.",
                "Altura máxima general incluida la carga: 4,00 m. Excepciones hasta 4,50 m (Orden PJC/780/2025): portavehículos, grúas de auxilio, contenedores cerrados intermodales, animales vivos, paja/forrajes y suministros industriales < 50 km.",
                "Vehículo acondicionado no hace referencia al aire acondicionado de cabina, sino a cajas a temperatura dirigida con paredes >= 45 mm.",
                "Transportes especiales con carga indivisible que exceda masas/dimensiones: requieren Autorización Complementaria de Circulación y señal luminosa V-2."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 5,
            number = 5,
            title = "Alumbrado, Gálibo y Señales Luminosas",
            subtitle = "Luces de gálibo (> 2,10 m), laterales (> 6 m), V-6 (> 12 m) y V-2",
            estimatedMinutes = 6,
            iconKey = "light",
            summaryPoints = listOf(
                "Luces de gálibo obligatorias si anchura > 2,10 m (opcionales entre 1,80 y 2,10 m): dos blancas delante y dos rojas detrás en extremos superiores.",
                "Luces de posición y catadióptricos laterales no triangulares ámbar (amarillo auto): obligatorios cuando la longitud supera los 6 metros.",
                "Señal V-6 (Vehículo Largo, placas amarillas con borde rojo): obligatoria en la parte trasera si la longitud supera los 12 metros.",
                "Luz de cruce obligatoria también de día en túneles, carriles reversibles o condiciones de visibilidad reducida; antiniebla trasera obligatoria solo con niebla/lluvia/nevada muy intensa.",
                "Carga sobresaliente de noche: luz blanca en el extremo delantero (si sobresale delante) y luz roja trasera + panel V-20 (si sobresale detrás)."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 6,
            number = 6,
            title = "Espejos, Protecciones y Limitador",
            subtitle = "Clases II/IV/V/VI, barras antiempotramiento y limitador 90 km/h",
            estimatedMinutes = 6,
            iconKey = "mirror",
            summaryPoints = listOf(
                "Retrovisores obligatorios en camiones modernos: principales exteriores (clase II), gran angular (clase IV), proximidad lateral derecha/bordillo (clase V) y frontal (clase VI).",
                "Protecciones laterales antiempotramiento: obligatorias en camiones > 3.500 kg para impedir que ciclistas, motoristas o peatones queden atrapados entre ejes.",
                "Dispositivo de protección trasera antiempotramiento: evita que un vehículo que alcance por detrás quede encajado bajo el chasis.",
                "Limitador de velocidad obligatorio en camiones > 3.500 kg calibrado a un máximo de 90 km/h (manipularlo supone multa grave y pérdida de 6 puntos).",
                "Sistemas antiproyección (faldones/guardabarros) para reducir agua pulverizada y avisador acústico/cámara en maniobras de marcha atrás."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 7,
            number = 7,
            title = "La Carga, Estiba y Paneles V-20",
            subtitle = "Cargas indivisibles (2 m / 3 m / 1/3), lateral y señales",
            estimatedMinutes = 7,
            iconKey = "inventory",
            summaryPoints = listOf(
                "Las cargas divisibles (cajas, palés, sacos) NUNCA pueden sobresalir de la proyección en planta del camión. Solo pueden sobresalir cargas INDIVISIBLES.",
                "En vehículos de mercancías > 5 m de largo: carga indivisible hasta 2 m por delante y 3 m por detrás. Si el vehículo mide <= 5 m: máximo 1/3 de su longitud por delante y detrás.",
                "Lateralmente (en vehículos < 2,55 m de ancho): hasta 0,40 m por cada lado sin superar 2,55 m de anchura total.",
                "Panel V-20 obligatorio en el extremo posterior de la carga sobresaliente (2 paneles formando V invertida si ocupa todo el ancho). Nunca existe V-20 delantero ni trapo rojo.",
                "La carga no puede ocultar luces, matrícula ni reflectantes; los áridos o materiales que produzcan polvo deben cubrirse totalmente con lona."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 8,
            number = 8,
            title = "Uso de Carriles, Arcén y Vías Públicas",
            subtitle = "Prohibición 3º carril, VAO, vías urbanas y arcén por avería",
            estimatedMinutes = 6,
            iconKey = "lane",
            summaryPoints = listOf(
                "En calzadas con 3+ carriles por sentido fuera de poblado: camiones > 3.500 kg y conjuntos > 7 m circularán por el derecho y podrán usar el inmediato (2º), pero PROHIBIDO pasar al 3º carril.",
                "En vías urbanas con al menos 2 carriles delimitados por sentido, el camión puede usar el carril que mejor convenga a su destino.",
                "Carriles VAO: prohibido circular con camiones > 3.500 kg con independencia del número de ocupantes. En autopistas con nieve (RD 518/2026): prohibido adelantar y carriles izquierdos libres para quitanieves.",
                "Arcén: prohibido circular por él salvo que por avería o emergencia se circule a velocidad anormalmente reducida perturbando el tráfico, abandonando la vía en la primera salida.",
                "Corredor de emergencia obligatorio en retenciones en autopistas y autovías (RD 518/2026): abrir pasillo central (2 carriles) o entre el carril izquierdo y los demás (3+ carriles). Prohibido dar marcha atrás."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 9,
            number = 9,
            title = "Límites de Velocidad Específicos",
            subtitle = "Autopista (90/60), convencional (80), ciudad y peligrosas",
            estimatedMinutes = 6,
            iconKey = "speed",
            summaryPoints = listOf(
                "Autopistas y autovías fuera de poblado: 90 km/h máximo (60 km/h mínimo). Si el camión arrastra cualquier remolque (incluso <= 750 kg), baja a 80 km/h.",
                "Carreteras convencionales: 80 km/h máximo en TODAS, con independencia de la anchura del arcén o de la existencia de separación física.",
                "Autopistas y autovías dentro de poblado: 80 km/h genérico (salvo señal específica). Travesías: 50 km/h.",
                "Vías urbanas: 50 km/h (2+ carriles por sentido), 30 km/h (1 carril por sentido), 20 km/h (plataforma única).",
                "Mercancías peligrosas (ADR): reducen 10 km/h los límites genéricos fuera de poblado (80 autopista / 70 convencional) y máximo 40 km/h en poblado."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 10,
            number = 10,
            title = "Distancias de Seguridad y Túneles",
            subtitle = "Regla de los 50 metros, excepciones y 150 m / 6 s en túnel",
            estimatedMinutes = 6,
            iconKey = "distance",
            summaryPoints = listOf(
                "Vehículos MMA > 3.500 kg o longitud > 10 m deben guardar mínimo 50 metros respecto al vehículo delantero cuando no pretendan adelantar.",
                "4 excepciones a los 50 m: en poblado, en vías con 2+ carriles por sentido, donde esté prohibido adelantar y en circulación saturada.",
                "Dentro de túneles y pasos inferiores (> 3.500 kg): mínimo 150 metros o un intervalo de al menos 6 segundos (cuando no pretenda adelantar).",
                "Al duplicar la velocidad, la distancia de frenado aumenta aproximadamente 4 veces (cuadrado de la velocidad); con lluvia/niebla debe adecuarse la velocidad.",
                "En avería dentro de un túnel: luces de posición y emergencia, apartar a la derecha, no dar marcha atrás y usar teléfono SOS / refugio."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 11,
            number = 11,
            title = "Maniobras: Adelantamientos y Giros",
            subtitle = "Límites al adelantar, ciclistas 1,5 m, voladizo y marcha atrás",
            estimatedMinutes = 6,
            iconKey = "overtake",
            summaryPoints = listOf(
                "Ningún camión puede rebasar la velocidad máxima genérica de la vía para adelantar.",
                "Un camión lento con cola detrás debe ceñirse al borde derecho e incluso apartarse/detenerse si es seguro para facilitar el adelantamiento.",
                "Ciclistas y vehículos inmovilizados (RD 518/2026): dejar al menos 1,50 m laterales (cambio de carril si hay 2+ carriles) Y circular al menos 20 km/h por debajo del límite genérico de la vía al adelantar ciclistas o rebasar vehículos inmovilizados/auxilio.",
                "En giros cerrados en ciudad, abrir ligeramente la trayectoria para evitar que el eje trasero suba a la acera y controlar el barrido del voladizo trasero.",
                "Prohibido adelantar sin visibilidad (cambios de rasante, curvas, pasos a nivel, túneles de 1 carril). En marcha atrás sin visibilidad directa, recurrir a un observador."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 12,
            number = 12,
            title = "Pasos Estrechos y Prioridad de Paso",
            subtitle = "Orden en llano, gran pendiente >= 7% y señales R-5 / R-6",
            estimatedMinutes = 6,
            iconKey = "priority",
            summaryPoints = listOf(
                "Señales de prioridad en estrechamientos: R-5 (flecha roja hacia nosotros: prohibido entrar si obligas a parar al otro) y R-6 (tienes prioridad).",
                "Orden en llano sin señal: 1º Especiales > 2º Conjuntos > 3º Tracción animal > 4º Turismos+remolque ligero/Autocaravanas > 5º Autobuses > 6º Camiones > 7º Turismos.",
                "Empate de categoría en llano: pasa primero quien tenga que recorrer mayor distancia marcha atrás; si es igual, el de mayor anchura, longitud o MMA.",
                "Tramos de gran pendiente (>= 7% de inclinación) sin señalizar: tiene prioridad el vehículo que SUBE, salvo que llegue antes a un apartadero.",
                "P-16a (cifra descendente izquierda-derecha) advierte de fuerte pendiente descendente; P-16b advierte de fuerte subida."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 13,
            number = 13,
            title = "Señales Específicas para Camiones",
            subtitle = "R-106, R-107 vs. R-201, R-202..R-205, S-860 y R-407",
            estimatedMinutes = 7,
            iconKey = "sign",
            summaryPoints = listOf(
                "R-106 (silueta de camión sin cifra): prohíbe el acceso a TODOS los vehículos de mercancías de cualquier masa (incluidos furgones <= 3.500 kg).",
                "R-107 (camión con cifra en toneladas): prohíbe si la MMA en ficha técnica supera la cifra (da igual si va vacío).",
                "R-201 (cifra sola en círculo rojo): prohíbe si la MASA EN CARGA (peso real en báscula) supera la cifra indicada.",
                "R-202 (masa por eje), R-203 (longitud), R-204 (anchura) y R-205 (altura): todas incluyen la carga en su medición real.",
                "R-108 prohíbe mercancías peligrosas; panel S-860 bajo señal aplica restricción solo a mercancías; señal circular azul con camión obliga a usar esa calzada."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 14,
            number = 14,
            title = "Parada, Estacionamiento y Carga",
            subtitle = "Ruedas en pendiente, calzos, carga en calzada y obstáculo",
            estimatedMinutes = 6,
            iconKey = "parking",
            summaryPoints = listOf(
                "Al estacionar un camión > 3.500 kg en pendiente sensible: freno de estacionamiento, marcha engranada (1ª subida / marcha atrás bajada) y calzos homologados.",
                "Orientación de ruedas con bordillo: en bajada hacia el bordillo; en subida hacia el centro de la calzada.",
                "Carga y descarga en vía pública: siempre por el lado más próximo al borde de la calzada y sin depositar mercancía en calzada ni acera.",
                "Se considera estacionamiento que obstaculiza gravemente si deja < 3 metros de paso libre, impide el giro a otros vehículos o tapa señales.",
                "Prohibido parar o estacionar en túneles, pasos inferiores, curvas o cambios de rasante sin visibilidad y pasos para peatones."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 15,
            number = 15,
            title = "Documentación del Vehículo e ITV",
            subtitle = "Permiso circulación, V-19, ITV anual/semestral y FIVA",
            estimatedMinutes = 6,
            iconKey = "document",
            summaryPoints = listOf(
                "Documentos obligatorios a bordo: permiso de conducir, permiso de circulación, tarjeta ITV con último informe vigente y distintivo V-19.",
                "Pegatina V-19 de la ITV: debe colocarse en el ángulo superior derecho del parabrisas por su cara interior.",
                "Periodicidad ITV (> 3.500 kg MMA): ANUAL desde el primer año hasta los 10 años; SEMESTRAL (cada 6 meses) a partir de los 10 años.",
                "ITV Desfavorable (defecto grave): solo al taller y vuelta en 2 meses máx. ITV Negativa (muy grave): traslado obligatorio en grúa.",
                "Seguro obligatorio: si consta activo en el FIVA no sancionan por no llevar el recibo en papel, pero circular sin seguro supone multa e inmovilización."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 16,
            number = 16,
            title = "Transporte de Mercancías, CAP y ADR",
            subtitle = "CAP 280h / 140h / 35h, autorización MDP, ADR y ATP",
            estimatedMinutes = 7,
            iconKey = "cargo_doc",
            summaryPoints = listOf(
                "CAP obligatorio para transporte profesional en vehículos C1/C: cualificación inicial ordinaria (280 h -> C desde 18 años) o acelerada (140 h -> C desde 21 años).",
                "Renovación del CAP: cada 5 años mediante curso de formación continua de 35 horas sin examen. Conducir sin CAP vigente es infracción grave.",
                "Exenciones del CAP: transporte privado sin fin comercial, fuerzas armadas/emergencias, pruebas técnicas o formación.",
                "Panel naranja ADR: el número superior indica el código de peligro ('X' prohíbe usar agua) y el inferior el número ONU de la mercancía peligrosa.",
                "ATP regula el transporte de mercancías perecederas a temperatura dirigida; las autorizaciones MDP (público) y MPC (privado) habilitan la actividad."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 17,
            number = 17,
            title = "El Tacógrafo Digital y Tarjetas",
            subtitle = "56 días a bordo, descargas 28/90d, pictogramas y pérdida",
            estimatedMinutes = 7,
            iconKey = "tachograph",
            summaryPoints = listOf(
                "Obligatorio con carácter general en transporte de mercancías > 3.500 kg (y desde el 1 de julio de 2026 también tacógrafo inteligente G2V2 en vehículos de 2,5 a 3,5 t en transporte internacional o cabotaje).",
                "Registros exigibles a bordo en carretera: día en curso y los 56 días anteriores (Paquete de Movilidad europeo). Tarjeta personal válida 5 años.",
                "Descarga obligatoria de datos: tarjeta del conductor al menos cada 28 días; memoria del tacógrafo del vehículo al menos cada 90 días.",
                "Pictogramas: volante (conducción), martillos cruzados (otros trabajos: carga/descarga), cuadrado partido (disponibilidad) y cama (pausa/descanso).",
                "Pérdida o avería de tarjeta: pedir sustitución en máx. 7 días naturales y conducir máx. 15 días imprimiendo tickets firmados al inicio y final. Manipularlo resta 6 puntos."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 18,
            number = 18,
            title = "Tiempos de Conducción y Descanso",
            subtitle = "Reglamento CE 561/2006: 4h30, 15+30, 9h/56h/90h y 45h",
            estimatedMinutes = 8,
            iconKey = "schedule",
            summaryPoints = listOf(
                "Conducción ininterrumpida máxima: 4 h 30 min -> pausa de 45 min (o fraccionada en 15 min primero + 30 min después en orden estricto).",
                "Conducción diaria máxima: 9 h (ampliable a 10 h máx. 2 veces/semana). Semanal (lunes 00:00 a domingo 24:00): 56 h. Bisemanal: 90 h.",
                "Descanso diario normal: 11 h consecutivas (o 3 h + 9 h). Reducido: mín. 9 h, máximo 3 veces entre descansos semanales (en ciclo de 24 h; 30 h en equipo).",
                "Descanso semanal normal: 45 h (PROHIBIDO tomarlo en la cabina del camión). Reducido: mín. 24 h, compensando antes del fin de la 3ª semana siguiente.",
                "Excepción Art. 12: hasta +1 h (o +2 h tras pausa de 30 min) para alcanzar domicilio/centro para descanso semanal, anotando el motivo al llegar."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 19,
            number = 19,
            title = "Factor Humano: Alcohol, Fatiga y Viento",
            subtitle = "Tasa 0,15 mg/l, microsueños, ángulos muertos y efecto vela",
            estimatedMinutes = 6,
            iconKey = "alcohol",
            summaryPoints = listOf(
                "Tasa máxima de alcohol para conductores de camiones > 3.500 kg: 0,15 mg/l en aire espirado (0,30 g/l en sangre), sin importar la antigüedad (0,0 en menores de 18 años).",
                "Drogas de abuso: tolerancia cero (presencia en organismo = sanción muy grave y 6 puntos).",
                "A 90 km/h un camión recorre 25 metros por segundo; la fatiga y distracciones causan microsueños y multiplican el tiempo de reacción.",
                "Ángulo muerto derecho en ciudad y glorietas: riesgo extremo de atropello a ciclistas y motoristas al girar a la derecha.",
                "Viento lateral racheado: peligroso efecto vela en camiones furgón/caja cerrada, especialmente circulando vacíos."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 20,
            number = 20,
            title = "Frenos Neumáticos y Ralentizadores",
            subtitle = "Calderines, secador, válvula 4 vías, fading y retarder",
            estimatedMinutes = 7,
            iconKey = "brakes",
            summaryPoints = listOf(
                "El aire del compresor pasa por el secador de aire (evita humedad y hielo), se almacena en calderines (purgar si no hay secador) y pasa por la válvula de 4 vías.",
                "Si cae la presión del circuito, los muelles acumuladores del freno de emergencia/estacionamiento se expanden y bloquean automáticamente las ruedas.",
                "Efecto fading: pérdida de frenada por sobrecalentamiento al abusar del pedal en bajadas largas. Prevenir con marchas cortas, freno motor y retarder/intarder.",
                "El retarder no detiene el camión hasta 0 km/h; el freno motor exige NO pisar el embrague ni poner punto muerto.",
                "EBS acorta respuesta y reparte fuerza según carga; ABS evita el bloqueo para conservar dirección. Ante testigo de baja presión, detenerse de inmediato."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 21,
            number = 21,
            title = "Motor, AdBlue, Suspensión y Ruedas",
            subtitle = "SCR/AdBlue, dibujo 1,6 mm, gemelas, reventón y cadenas",
            estimatedMinutes = 7,
            iconKey = "build",
            summaryPoints = listOf(
                "AdBlue (urea en catalizador SCR): depósito independiente de tapón azul para reducir NOx; si se agota, limita la potencia e impide volver a arrancar.",
                "Suspensión neumática: mantiene altura constante independientemente de la carga y facilita la carga en muelles.",
                "Neumáticos: profundidad mínima legal 1,6 mm; presión medida siempre en frío; lectura '11 R 22.5' (ancho, radial, llanta).",
                "Ruedas gemelas bajas de presión rozan sus flancos generando riesgo de reventón e incendio; el sobreinflado desgasta el centro y reduce agarre.",
                "Reventón delantero: sujetar firme el volante, NO frenar bruscamente y decelerar con el motor. Cadenas de nieve en el eje motriz; reesculturado solo en 'REGROOVABLE'."
            ).joinToString("\n")
        ),
        LessonEntity(
            id = 22,
            number = 22,
            title = "Conducción Eficiente y Emergencias",
            subtitle = "Zona verde, inercia, extintor, chaleco, V-16 y PAS",
            estimatedMinutes = 6,
            iconKey = "shield",
            summaryPoints = listOf(
                "Conducción eficiente: mantener revoluciones en la zona verde, anticipar frenadas y rodar con marcha engranada sin acelerar (consumo cero, mejor que punto muerto).",
                "Cinturón de seguridad (RD 518/2026): obligatorio SIEMPRE, eliminada la exención para repartidores de mercancías en operaciones de carga/descarga urbana.",
                "Extintor homologado obligatorio en camiones > 3.500 kg: disparar en zigzag a la base de las llamas; en incendio de motor, entreabrir el capó con el extintor listo.",
                "Avería en carretera: luces de emergencia, ponerse el chaleco reflectante ANTES de bajar de la cabina y colocar baliza V-16 conectada DGT 3.0 en el techo (obligatoria desde 01/01/2026, sustituye a los triángulos).",
                "Protocolo PAS en accidente: Proteger, Avisar (112) y Socorrer sin mover heridos ni retirar cascos salvo peligro vital inminente."
            ).joinToString("\n")
        )
    )

    fun flashcards(): List<FlashcardEntity> =
        DgtSeedFlashcardsPart1.flashcards() + DgtSeedFlashcardsPart2.flashcards()
}
