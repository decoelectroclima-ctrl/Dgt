package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.theme.DgtAsphalt
import com.example.ui.theme.DgtGreenZone
import com.example.ui.theme.DgtLaneWhite
import com.example.ui.theme.DgtSignBlue
import com.example.ui.theme.DgtSignOrange
import com.example.ui.theme.DgtSignRed
import com.example.ui.theme.DgtSignYellow
import com.example.ui.theme.DgtTruckSteel

@Composable
fun LessonDiagramPart1(lessonId: Int, modifier: Modifier = Modifier) {
    when (lessonId) {
        1 -> DiagramPermisoC(modifier)
        2 -> DiagramCamionVsFurgon(modifier)
        3 -> DiagramMasasYEjes(modifier)
        4 -> DiagramDimensiones(modifier)
        5 -> DiagramAlumbradoGalibo(modifier)
        6 -> DiagramEspejosProtecciones(modifier)
        7 -> DiagramCargaV20(modifier)
        8 -> DiagramCarrilesAutopista(modifier)
        9 -> DiagramVelocidades(modifier)
        10 -> DiagramDistanciasTunel(modifier)
        11 -> DiagramAdelantamientoGiro(modifier)
    }
}

@Composable
private fun DiagramPermisoC(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawBlueprintBackdrop()
            val w = size.width
            val h = size.height

            // Camión rígido detallado a la derecha y ficha C a la izquierda
            drawDetailedRigidTruckRight(
                leftX = w * 0.34f,
                rightX = w * 0.86f,
                topY = h * 0.18f,
                groundY = h * 0.82f,
                axleCount = 2,
                highlightDriveAxle = true
            )
            // Remolque ligero <= 750 kg enganchado atrás
            drawRoundRect(
                color = TruckShadowBody,
                topLeft = Offset(w * 0.08f, h * 0.40f),
                size = Size(w * 0.19f, h * 0.30f),
                cornerRadius = CornerRadius(6f, 6f)
            )
            drawLine(
                color = BlueprintCyan,
                start = Offset(w * 0.27f, h * 0.66f),
                end = Offset(w * 0.35f, h * 0.66f),
                strokeWidth = 4f
            )
            drawTruckWheel(Offset(w * 0.175f, h * 0.74f), radius = h * 0.08f)

            drawCanvasTag(
                textMeasurer,
                "Remolque ≤ 750 kg",
                Offset(w * 0.05f, h * 0.12f),
                borderColor = DgtGreenZone
            )
            drawCanvasTag(
                textMeasurer,
                "C1: 3,5t – 7,5t",
                Offset(w * 0.36f, h * 0.06f),
                borderColor = BlueprintAmber
            )
            drawCanvasTag(
                textMeasurer,
                "C: > 3.500 kg · 9 plazas",
                Offset(w * 0.56f, h * 0.06f),
                borderColor = BlueprintCyan
            )
        }
        DiagramLegendFlow(
            listOf(
                "21 años (18 con CAP 280h)" to DgtSignBlue,
                "Vigencia: 5a (<65) / 3a (≥65)" to DgtSignOrange,
                "C+E para remolque > 750 kg" to DgtGreenZone
            )
        )
    }
}

@Composable
private fun DiagramCamionVsFurgon(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawBlueprintBackdrop()
            val w = size.width
            val h = size.height

            // IZQUIERDA: CAMIÓN (cabina separada de caja)
            drawDetailedRigidTruckRight(
                leftX = w * 0.05f,
                rightX = w * 0.46f,
                topY = h * 0.24f,
                groundY = h * 0.84f,
                axleCount = 2
            )
            // Flecha destacando la separación cabina-caja
            drawLine(
                color = BlueprintAmber,
                start = Offset(w * 0.34f, h * 0.15f),
                end = Offset(w * 0.34f, h * 0.36f),
                strokeWidth = 3f,
                cap = StrokeCap.Round
            )
            drawCanvasTag(textMeasurer, "CAMIÓN (separada)", Offset(w * 0.06f, h * 0.06f), borderColor = BlueprintCyan)

            // Línea divisoria vertical
            drawLine(
                color = BlueprintGridLine,
                start = Offset(w * 0.50f, h * 0.10f),
                end = Offset(w * 0.50f, h * 0.90f),
                strokeWidth = 2f
            )

            // DERECHA: FURGÓN (carrocería única integrada)
            val fLeft = w * 0.54f
            val fRight = w * 0.94f
            val fTop = h * 0.26f
            val fGround = h * 0.84f
            val wheelR = (fGround - fTop) * 0.155f
            val wheelY = fGround - wheelR
            val bodyBottom = wheelY - wheelR * 0.18f

            val vanPath = Path().apply {
                moveTo(fLeft, bodyBottom)
                lineTo(fLeft, fTop)
                lineTo(fLeft + (fRight - fLeft) * 0.72f, fTop)
                lineTo(fRight - (fRight - fLeft) * 0.08f, fTop + (bodyBottom - fTop) * 0.38f)
                lineTo(fRight, fTop + (bodyBottom - fTop) * 0.55f)
                lineTo(fRight, bodyBottom)
                close()
            }
            drawPath(vanPath, color = DgtSignOrange)
            drawPath(vanPath, color = Color.White.copy(alpha = 0.4f), style = Stroke(2f))
            // Parabrisas continuo
            val vanGlass = Path().apply {
                moveTo(fLeft + (fRight - fLeft) * 0.68f, fTop + (bodyBottom - fTop) * 0.08f)
                lineTo(fRight - (fRight - fLeft) * 0.11f, fTop + (bodyBottom - fTop) * 0.38f)
                lineTo(fLeft + (fRight - fLeft) * 0.60f, fTop + (bodyBottom - fTop) * 0.38f)
                close()
            }
            drawPath(vanGlass, color = TruckGlass)
            drawTruckWheel(Offset(fLeft + (fRight - fLeft) * 0.22f, wheelY), wheelR)
            drawTruckWheel(Offset(fRight - (fRight - fLeft) * 0.18f, wheelY), wheelR)
            drawCanvasTag(textMeasurer, "FURGÓN (integrada)", Offset(w * 0.56f, h * 0.06f), borderColor = DgtSignOrange)
        }
        DiagramLegendFlow(
            listOf(
                "Camión: cabina independiente" to DgtSignBlue,
                "Furgón: cabina en la carrocería" to DgtSignOrange,
                "Tractocamión: arrastra semirremolque" to DgtTruckSteel
            )
        )
    }
}

@Composable
private fun DiagramMasasYEjes(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawBlueprintBackdrop()
            val w = size.width
            val h = size.height

            drawDetailedRigidTruckRight(
                leftX = w * 0.10f,
                rightX = w * 0.90f,
                topY = h * 0.22f,
                groundY = h * 0.78f,
                axleCount = 3,
                highlightDriveAxle = true
            )

            // Flechas de carga por eje
            drawCanvasTag(
                textMeasurer,
                "Eje libre: 10 t",
                Offset(w * 0.70f, h * 0.06f),
                borderColor = BlueprintCyan
            )
            drawCanvasTag(
                textMeasurer,
                "Eje motor (2026): 12 t",
                Offset(w * 0.28f, h * 0.06f),
                borderColor = DgtSignOrange
            )
            drawDimensionArrow(
                textMeasurer,
                Offset(w * 0.19f, h * 0.89f),
                Offset(w * 0.44f, h * 0.89f),
                "Tándem 18-19 t",
                BlueprintAmber
            )
        }
        DiagramLegendFlow(
            listOf(
                "2 ejes: 18 t" to DgtTruckSteel,
                "3 ejes: 25/26 t" to DgtSignBlue,
                "4 ejes: 31/32 t" to DgtAsphalt,
                "Artic. 5+ ejes: 44 t" to DgtSignOrange
            )
        )
    }
}

@Composable
private fun DiagramDimensiones(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawBlueprintBackdrop()
            val w = size.width
            val h = size.height

            drawDetailedRigidTruckRight(
                leftX = w * 0.16f,
                rightX = w * 0.88f,
                topY = h * 0.20f,
                groundY = h * 0.76f,
                axleCount = 2
            )

            // Cota vertical: Altura 4,00 m
            drawDimensionArrow(
                textMeasurer,
                Offset(w * 0.09f, h * 0.20f),
                Offset(w * 0.09f, h * 0.76f),
                "4,00 m",
                DgtSignOrange
            )
            // Cota horizontal: Longitud 12,00 m
            drawDimensionArrow(
                textMeasurer,
                Offset(w * 0.16f, h * 0.88f),
                Offset(w * 0.88f, h * 0.88f),
                "Longitud máx. rígido: 12,00 m",
                BlueprintCyan
            )
            drawCanvasTag(
                textMeasurer,
                "Ancho: 2,55 m (2,60 m frío)",
                Offset(w * 0.46f, h * 0.05f),
                borderColor = BlueprintAmber
            )
        }
        DiagramLegendFlow(
            listOf(
                "Articulado: 16,50 m" to DgtSignBlue,
                "Tren carretera: 18,75 m" to DgtTruckSteel,
                "4,50 m: portavehíc./paja/contened." to DgtSignOrange
            )
        )
    }
}

@Composable
private fun DiagramAlumbradoGalibo(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawHighwayBackdrop(isNight = true)
            val w = size.width
            val h = size.height

            drawDetailedRigidTruckRight(
                leftX = w * 0.12f,
                rightX = w * 0.86f,
                topY = h * 0.22f,
                groundY = h * 0.82f,
                boxColor = Color(0xFF334155),
                cabColor = Color(0xFF1E3A8A),
                axleCount = 2,
                showGaliboLights = true
            )

            // Haz de luz de cruce delantero
            val beam = Path().apply {
                moveTo(w * 0.86f, h * 0.62f)
                lineTo(w * 0.99f, h * 0.50f)
                lineTo(w * 0.99f, h * 0.84f)
                close()
            }
            drawPath(beam, color = DgtSignYellow.copy(alpha = 0.28f))

            // Placa V-6 trasera (>12 m)
            drawRect(DgtSignYellow, Offset(w * 0.12f, h * 0.53f), Size(w * 0.045f, h * 0.09f))
            drawRect(DgtSignRed, Offset(w * 0.12f, h * 0.53f), Size(w * 0.045f, h * 0.09f), style = Stroke(3f))

            drawCanvasTag(textMeasurer, "Gálibo blanco (>2,10m)", Offset(w * 0.56f, h * 0.06f), borderColor = DgtLaneWhite)
            drawCanvasTag(textMeasurer, "Gálibo rojo", Offset(w * 0.04f, h * 0.06f), borderColor = DgtSignRed)
            drawCanvasTag(textMeasurer, "Lateral ámbar (>6m)", Offset(w * 0.26f, h * 0.72f), borderColor = DgtSignYellow)
        }
        DiagramLegendFlow(
            listOf(
                "Gálibo >2,10 m (1,80-2,10 opc.)" to DgtTruckSteel,
                "Laterales >6 m" to DgtSignOrange,
                "V-6 >12 m" to DgtSignRed
            )
        )
    }
}

@Composable
private fun DiagramEspejosProtecciones(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawBlueprintBackdrop()
            val w = size.width
            val h = size.height

            drawDetailedRigidTruckRight(
                leftX = w * 0.14f,
                rightX = w * 0.86f,
                topY = h * 0.22f,
                groundY = h * 0.80f,
                axleCount = 2,
                showMirror = true,
                showSideBars = true,
                showRearBar = true
            )

            // Conos de visión de espejos Clase V y VI
            val frontBlindCone = Path().apply {
                moveTo(w * 0.84f, h * 0.27f)
                lineTo(w * 0.96f, h * 0.78f)
                lineTo(w * 0.85f, h * 0.78f)
                close()
            }
            drawPath(frontBlindCone, color = BlueprintCyan.copy(alpha = 0.25f))

            drawCanvasTag(textMeasurer, "Espejos II·IV·V·VI", Offset(w * 0.63f, h * 0.06f), borderColor = BlueprintCyan)
            drawCanvasTag(textMeasurer, "Antiempotr. trasero", Offset(w * 0.03f, h * 0.36f), borderColor = DgtSignRed)
            drawCanvasTag(textMeasurer, "Barras laterales", Offset(w * 0.36f, h * 0.84f), borderColor = DgtSignYellow)
        }
        DiagramLegendFlow(
            listOf(
                "Limitador 90 km/h" to DgtSignRed,
                "Espejo frontal Clase VI" to DgtSignBlue,
                "Faldones antiproyección" to DgtTruckSteel
            )
        )
    }
}

@Composable
private fun DiagramCargaV20(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Canvas(
                modifier = Modifier
                    .weight(1.5f)
                    .fillMaxSize()
            ) {
                drawBlueprintBackdrop()
                val w = size.width
                val h = size.height

                drawDetailedRigidTruckRight(
                    leftX = w * 0.24f,
                    rightX = w * 0.78f,
                    topY = h * 0.28f,
                    groundY = h * 0.82f,
                    axleCount = 2
                )
                // Carga indivisible larga sobre la caja (sobresale por delante y por detrás)
                drawRoundRect(
                    color = DgtSignOrange,
                    topLeft = Offset(w * 0.07f, h * 0.22f),
                    size = Size(w * 0.86f, h * 0.075f),
                    cornerRadius = CornerRadius(4f, 4f)
                )
                // Luz blanca delantera y roja trasera
                drawCircle(DgtLaneWhite, radius = 5.5f, center = Offset(w * 0.93f, h * 0.257f))
                drawCircle(DgtSignRed, radius = 5.5f, center = Offset(w * 0.07f, h * 0.257f))

                drawDimensionArrow(textMeasurer, Offset(w * 0.07f, h * 0.12f), Offset(w * 0.24f, h * 0.12f), "3 m", DgtSignRed)
                drawDimensionArrow(textMeasurer, Offset(w * 0.78f, h * 0.12f), Offset(w * 0.93f, h * 0.12f), "2 m", BlueprintCyan)
            }

            // Señal V-20 oficial en tarjeta lateral
            Column(
                modifier = Modifier.weight(0.55f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(2.5.dp, Color.Black, RoundedCornerShape(8.dp))
                ) {
                    drawRect(DgtLaneWhite)
                    for (i in -2..4) {
                        val x = i * size.width * 0.34f
                        drawLine(
                            color = DgtSignRed,
                            start = Offset(x, size.height),
                            end = Offset(x + size.width, 0f),
                            strokeWidth = size.width * 0.17f
                        )
                    }
                }
                Text("Panel V-20", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
            }
        }
        DiagramLegendFlow(
            listOf(
                "Vehículo >5 m: 2 m del. / 3 m det." to DgtSignBlue,
                "Divisible: 0 m sobresaliente" to DgtAsphalt,
                "Ancho >2,55 m: prohibido" to DgtSignRed
            )
        )
    }
}

@Composable
private fun DiagramCarrilesAutopista(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawHighwayBackdrop()
            val w = size.width
            val h = size.height

            val l1 = h * 0.29f
            val l2 = h * 0.58f
            drawDashedLaneLine(l1)
            drawDashedLaneLine(l2)

            // 3er carril (arriba): PROHIBIDO camiones > 3.500 kg
            drawCircle(DgtSignRed, radius = h * 0.11f, center = Offset(w * 0.52f, h * 0.145f))
            drawCircle(DgtLaneWhite, radius = h * 0.068f, center = Offset(w * 0.52f, h * 0.145f))
            drawLine(DgtSignRed, Offset(w * 0.48f, h * 0.10f), Offset(w * 0.56f, h * 0.19f), strokeWidth = 4f)
            drawCanvasTag(textMeasurer, "3º carril: PROHIBIDO >3,5t", Offset(w * 0.04f, h * 0.05f), borderColor = DgtSignRed)

            // 2o carril: permitido solo para adelantar
            drawRoundRect(DgtSignOrange, Offset(w * 0.44f, h * 0.35f), Size(w * 0.20f, h * 0.16f), CornerRadius(7f, 7f))
            drawRoundRect(TruckGlass, Offset(w * 0.60f, h * 0.37f), Size(w * 0.03f, h * 0.12f), CornerRadius(2f, 2f))
            drawCanvasTag(textMeasurer, "2º: Adelantar", Offset(w * 0.04f, h * 0.36f), borderColor = DgtSignOrange)

            // 1er carril derecho: circulación normal
            drawRoundRect(DgtGreenZone, Offset(w * 0.20f, h * 0.64f), Size(w * 0.22f, h * 0.16f), CornerRadius(7f, 7f))
            drawRoundRect(TruckGlass, Offset(w * 0.38f, h * 0.66f), Size(w * 0.03f, h * 0.12f), CornerRadius(2f, 2f))
            drawCanvasTag(textMeasurer, "1º Derecho: Normal", Offset(w * 0.56f, h * 0.66f), borderColor = DgtGreenZone)
        }
        DiagramLegendFlow(
            listOf(
                "Solo 2 carriles derechos" to DgtGreenZone,
                "Arcén ≥1,5m si emergencia" to DgtSignOrange,
                "Prohibido en 3º carril" to DgtSignRed
            )
        )
    }
}

@Composable
private fun DiagramVelocidades(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = BlueprintBgTop,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpeedDiscSign("90", "Autopista/\nAutovía")
                SpeedDiscSign("80", "Carretera\nConvencional")
                SpeedDiscSign("50", "Travesía /\nUrbana 2c")
                SpeedDiscSign("30", "Urbana\n1 carril")
            }
        }
        DiagramLegendFlow(
            listOf(
                "Mín. Autopista: 60 km/h" to DgtSignBlue,
                "Con remolque: 80 km/h" to DgtSignOrange,
                "Merc. Peligrosas: -10 km/h" to DgtSignRed
            )
        )
    }
}

@Composable
private fun SpeedDiscSign(speed: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Box(
            modifier = Modifier
                .size(58.dp)
                .clip(CircleShape)
                .background(DgtLaneWhite)
                .border(6.dp, DgtSignRed, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = speed,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = Color.Black
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun DiagramDistanciasTunel(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawHighwayBackdrop(isNight = true)
            val w = size.width
            val h = size.height

            // Boca del túnel a la derecha
            drawArc(
                color = DgtSignOrange,
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(w * 0.56f, h * 0.12f),
                size = Size(w * 0.42f, h * 1.15f),
                style = Stroke(width = 8f)
            )
            // Camión trasero y delantero
            drawDetailedRigidTruckRight(
                leftX = w * 0.05f,
                rightX = w * 0.34f,
                topY = h * 0.40f,
                groundY = h * 0.85f,
                axleCount = 2,
                showMirror = false
            )
            drawDetailedRigidTruckRight(
                leftX = w * 0.64f,
                rightX = w * 0.91f,
                topY = h * 0.40f,
                groundY = h * 0.85f,
                cabColor = DgtSignOrange,
                axleCount = 2,
                showMirror = false
            )
            drawDimensionArrow(
                textMeasurer,
                Offset(w * 0.35f, h * 0.56f),
                Offset(w * 0.63f, h * 0.56f),
                "50 m vía / 150 m o 6 s túnel",
                BlueprintAmber
            )
        }
        DiagramLegendFlow(
            listOf(
                "Carretera sin adelantar: 50 m" to DgtSignBlue,
                "Túnel (>3.500 kg): 150 m o 6 s" to DgtSignOrange,
                "Luz cruce obligatoria" to DgtGreenZone
            )
        )
    }
}

@Composable
private fun DiagramAdelantamientoGiro(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            drawHighwayBackdrop()
            val w = size.width
            val h = size.height

            drawDashedLaneLine(h * 0.48f, 0f, w * 0.62f)
            // Ciclista en el arcén inferior
            drawCircle(DgtSignYellow, radius = 9f, center = Offset(w * 0.28f, h * 0.74f))
            drawCircle(Color.Black, radius = 4f, center = Offset(w * 0.28f, h * 0.74f))
            // Camión visto desde arriba invadiendo carril izquierdo
            drawRoundRect(DgtSignBlue, Offset(w * 0.16f, h * 0.14f), Size(w * 0.28f, h * 0.22f), CornerRadius(8f, 8f))
            drawDimensionArrow(
                textMeasurer,
                Offset(w * 0.28f, h * 0.38f),
                Offset(w * 0.28f, h * 0.66f),
                "≥ 1,50 m",
                DgtGreenZone
            )
            drawCanvasTag(textMeasurer, "RD 518/2026: -20 km/h", Offset(w * 0.04f, h * 0.04f), borderColor = BlueprintAmber)

            // Derecha: esquema de giro y barrido del voladizo
            drawLine(BlueprintGridLine, Offset(w * 0.63f, 0f), Offset(w * 0.63f, h), strokeWidth = 2f)
            drawRoundRect(DgtTruckSteel, Offset(w * 0.69f, h * 0.34f), Size(w * 0.20f, h * 0.32f), CornerRadius(6f, 6f))
            drawArc(
                color = DgtSignOrange,
                startAngle = 210f,
                sweepAngle = 120f,
                useCenter = false,
                topLeft = Offset(w * 0.66f, h * 0.16f),
                size = Size(w * 0.28f, h * 0.62f),
                style = Stroke(width = 5f, cap = StrokeCap.Round)
            )
            drawCanvasTag(textMeasurer, "Barrido voladizo", Offset(w * 0.66f, h * 0.04f), borderColor = DgtSignOrange)
        }
        DiagramLegendFlow(
            listOf(
                "Ciclistas/inmov.: ≥1,50 m y -20 km/h" to DgtGreenZone,
                "Giro: eje recorta / voladizo barre" to DgtSignOrange
            )
        )
    }
}
