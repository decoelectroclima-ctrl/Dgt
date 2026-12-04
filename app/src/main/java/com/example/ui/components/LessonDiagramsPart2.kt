package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import com.example.ui.theme.DgtAsphalt
import com.example.ui.theme.DgtAsphaltLight
import com.example.ui.theme.DgtGreenZone
import com.example.ui.theme.DgtLaneWhite
import com.example.ui.theme.DgtSignBlue
import com.example.ui.theme.DgtSignOrange
import com.example.ui.theme.DgtSignRed
import com.example.ui.theme.DgtSignYellow
import com.example.ui.theme.DgtTruckSteel

@Composable
fun LessonDiagramPart2(lessonId: Int, modifier: Modifier = Modifier) {
    when (lessonId) {
        12 -> DiagramPasosEstrechos(modifier)
        13 -> DiagramSenalesCamion(modifier)
        14 -> DiagramEstacionamientoPendiente(modifier)
        15 -> DiagramDocumentacionItv(modifier)
        16 -> DiagramCapAdr(modifier)
        17 -> DiagramTacografo(modifier)
        18 -> DiagramTiemposConduccion(modifier)
        19 -> DiagramAlcoholAnguloMuerto(modifier)
        20 -> DiagramFrenosNeumaticos(modifier)
        21 -> DiagramMotorNeumaticos(modifier)
        22 -> DiagramEficienteEmergencias(modifier)
    }
}

@Composable
private fun DiagramPasosEstrechos(modifier: Modifier = Modifier) {
    val textMeasurer = rememberTextMeasurer()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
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
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // R-5
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Canvas(
                        modifier = Modifier
                            .size(62.dp)
                            .clip(CircleShape)
                            .background(DgtLaneWhite)
                            .border(5.dp, DgtSignRed, CircleShape)
                    ) {
                        drawLine(DgtAsphalt, Offset(size.width * 0.65f, size.height * 0.72f), Offset(size.width * 0.65f, size.height * 0.28f), strokeWidth = 6f, cap = StrokeCap.Round)
                        drawLine(DgtSignRed, Offset(size.width * 0.35f, size.height * 0.28f), Offset(size.width * 0.35f, size.height * 0.72f), strokeWidth = 6f, cap = StrokeCap.Round)
                    }
                    Text("R-5 (Ceder)", style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
                // R-6
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Canvas(
                        modifier = Modifier
                            .size(62.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(DgtSignBlue)
                    ) {
                        drawLine(DgtLaneWhite, Offset(size.width * 0.65f, size.height * 0.74f), Offset(size.width * 0.65f, size.height * 0.26f), strokeWidth = 7f, cap = StrokeCap.Round)
                        drawLine(DgtSignRed, Offset(size.width * 0.35f, size.height * 0.28f), Offset(size.width * 0.35f, size.height * 0.72f), strokeWidth = 5.5f, cap = StrokeCap.Round)
                    }
                    Text("R-6 (Prioridad)", style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
                // Señal triangular pendiente 7%
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Canvas(modifier = Modifier.size(64.dp)) {
                        drawTriangularSign(
                            center = Offset(size.width / 2f, size.height * 0.56f),
                            radius = size.minDimension * 0.46f,
                            textMeasurer = textMeasurer,
                            symbolText = "7%"
                        )
                    }
                    Text("Sube manda (≥7%)", style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
            }
        }
        DiagramLegendFlow(
            listOf(
                "Llano: Autobús > Camión" to DgtTruckSteel,
                "Conjuntos > Rígidos" to DgtSignBlue,
                "Mismo tipo: marcha atrás" to DgtSignOrange
            )
        )
    }
}

@Composable
private fun DiagramSenalesCamion(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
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
                    .padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ProhibitionSignBadge("R-106", "Todo camión", isMma = false)
                ProhibitionSignBadge("5,5 t", "R-107 (MMA)", isMma = true)
                ProhibitionSignBadge("10 t", "R-201 (Real)", isMma = false)
                ProhibitionSignBadge("3,8 m", "R-205 (Alto)", isMma = false)
            }
        }
        DiagramLegendFlow(
            listOf(
                "R-107 = MMA en ficha técnica" to DgtSignRed,
                "R-201 = Peso real en báscula" to DgtSignOrange,
                "R-205 = Altura máxima" to DgtSignBlue
            )
        )
    }
}

@Composable
private fun ProhibitionSignBadge(centerText: String, caption: String, isMma: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(DgtLaneWhite)
                .border(5.5.dp, DgtSignRed, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = centerText,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = if (isMma) DgtSignBlue else Color.Black
            )
        }
        Text(caption, style = MaterialTheme.typography.labelSmall, color = Color.White)
    }
}

@Composable
private fun DiagramEstacionamientoPendiente(modifier: Modifier = Modifier) {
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

            // Pendiente bajada izquierda
            drawLine(DgtAsphaltLight, Offset(w * 0.04f, h * 0.30f), Offset(w * 0.46f, h * 0.78f), strokeWidth = 10f, cap = StrokeCap.Round)
            rotate(degrees = 24f, pivot = Offset(w * 0.24f, h * 0.46f)) {
                drawDetailedRigidTruckRight(
                    leftX = w * 0.10f,
                    rightX = w * 0.40f,
                    topY = h * 0.25f,
                    groundY = h * 0.56f,
                    axleCount = 2,
                    showMirror = false
                )
            }
            // Calzo delante de la rueda en bajada
            drawRect(DgtSignYellow, Offset(w * 0.35f, h * 0.58f), Size(14f, 12f))
            drawCanvasTag(textMeasurer, "BAJADA: Calzo delante", Offset(w * 0.04f, h * 0.06f), borderColor = DgtSignYellow)

            drawLine(BlueprintGridLine, Offset(w * 0.50f, h * 0.08f), Offset(w * 0.50f, h * 0.92f), strokeWidth = 2f)

            // Pendiente subida derecha
            drawLine(DgtAsphaltLight, Offset(w * 0.54f, h * 0.78f), Offset(w * 0.96f, h * 0.30f), strokeWidth = 10f, cap = StrokeCap.Round)
            rotate(degrees = -24f, pivot = Offset(w * 0.76f, h * 0.46f)) {
                drawDetailedRigidTruckRight(
                    leftX = w * 0.60f,
                    rightX = w * 0.90f,
                    topY = h * 0.25f,
                    groundY = h * 0.56f,
                    cabColor = DgtSignOrange,
                    axleCount = 2,
                    showMirror = false
                )
            }
            // Calzo detrás de la rueda en subida
            drawRect(DgtSignYellow, Offset(w * 0.62f, h * 0.58f), Size(14f, 12f))
            drawCanvasTag(textMeasurer, "SUBIDA: Calzo detrás", Offset(w * 0.54f, h * 0.06f), borderColor = DgtSignOrange)
        }
        DiagramLegendFlow(
            listOf(
                "Bajada: ruedas hacia bordillo" to DgtTruckSteel,
                "Subida: ruedas hacia centro" to DgtSignBlue,
                "Obligatorio >3.500 kg" to DgtSignYellow
            )
        )
    }
}

@Composable
private fun DiagramDocumentacionItv(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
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
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Parabrisas realista con pegatina V-19 arriba a la derecha
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .clip(RoundedCornerShape(16.dp))
                        .background(TruckGlass)
                        .border(3.dp, BlueprintCyan, RoundedCornerShape(16.dp))
                        .padding(10.dp)
                ) {
                    Text(
                        text = "PARABRISAS\nÁngulo sup. derecho",
                        style = MaterialTheme.typography.labelSmall,
                        color = DgtLaneWhite.copy(alpha = 0.85f),
                        modifier = Modifier.align(Alignment.CenterStart)
                    )
                    Surface(
                        color = DgtGreenZone,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.align(Alignment.TopEnd)
                    ) {
                        Text(
                            text = "V-19 ITV",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                Column(
                    modifier = Modifier.weight(1.05f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    DiagramBadgePill("1 a 10 años: ANUAL", DgtSignBlue)
                    DiagramBadgePill("> 10 años: SEMESTRAL", DgtSignOrange)
                    DiagramBadgePill("Negativa: solo en grúa", DgtSignRed)
                }
            }
        }
        DiagramLegendFlow(
            listOf(
                "Desfavorable: plazo 2 meses taller" to DgtSignOrange,
                "Seguro + Permiso + Ficha ITV" to DgtTruckSteel
            )
        )
    }
}

@Composable
private fun DiagramCapAdr(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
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
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Panel naranja ADR oficial
                Column(
                    modifier = Modifier
                        .width(126.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .border(3.5.dp, Color.Black, RoundedCornerShape(6.dp))
                        .background(DgtSignOrange)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("X33", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = Color.Black)
                    }
                    Box(modifier = Modifier.fillMaxWidth().height(3.5.dp).background(Color.Black))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("1203", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = Color.Black)
                    }
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    DiagramBadgePill("Arriba: Peligro (X = sin agua)", DgtSignOrange, Color.Black)
                    DiagramBadgePill("Abajo: Nº ONU Producto", DgtAsphalt)
                    DiagramBadgePill("CAP: 280h / 140h · 35h/5a", DgtSignBlue)
                }
            }
        }
        DiagramLegendFlow(
            listOf(
                "CAP obligatorio transporte profesional" to DgtSignBlue,
                "ADR: carta de porte + 2 calzos + extintores" to DgtSignRed
            )
        )
    }
}

@Composable
private fun DiagramTacografo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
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
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TachoSymbolPill("◯", "Conducción", DgtSignBlue)
                TachoSymbolPill("⚒", "Otros trab.", DgtSignOrange)
                TachoSymbolPill("⧄", "Disponib.", DgtAsphaltLight)
                TachoSymbolPill("🛏", "Descanso", DgtGreenZone)
            }
        }
        DiagramLegendFlow(
            listOf(
                "A bordo: día + 56 días" to DgtSignRed,
                "Descarga: 28d tarjeta / 90d VU" to DgtTruckSteel,
                "G2V2 >2,5 t internac. (jul. 2026)" to DgtSignOrange
            )
        )
    }
}

@Composable
private fun TachoSymbolPill(symbol: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(color)
                .border(1.5.dp, Color.White.copy(alpha = 0.4f), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(symbol, style = MaterialTheme.typography.titleLarge, color = Color.White)
        }
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White)
    }
}

@Composable
private fun DiagramTiemposConduccion(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            color = BlueprintBgTop,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    "Jornada CE 561/2006 (límite ininterrumpido)",
                    style = MaterialTheme.typography.labelSmall,
                    color = BlueprintCyan
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .clip(RoundedCornerShape(10.dp))
                ) {
                    Box(
                        modifier = Modifier.weight(4f).fillMaxSize().background(DgtSignBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("4h 30m", style = MaterialTheme.typography.labelLarge, color = Color.White)
                    }
                    Box(
                        modifier = Modifier.weight(2.2f).fillMaxSize().background(DgtGreenZone),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("45m (15+30)", style = MaterialTheme.typography.labelSmall, color = Color.White)
                    }
                    Box(
                        modifier = Modifier.weight(4f).fillMaxSize().background(DgtTruckSteel),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("4h 30m", style = MaterialTheme.typography.labelLarge, color = Color.White)
                    }
                }
            }
        }
        DiagramLegendFlow(
            listOf(
                "Diaria: 9h (10h x2 sem.)" to DgtSignBlue,
                "Semanal: 56h / Bisem.: 90h" to DgtTruckSteel,
                "Descanso: 11h diario / 45h sem." to DgtGreenZone
            )
        )
    }
}

@Composable
private fun DiagramAlcoholAnguloMuerto(modifier: Modifier = Modifier) {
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
            Surface(
                color = DgtSignRed,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(0.95f)
                    .fillMaxSize()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("0,15 mg/l", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = Color.White)
                    Text("aire espirado", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.9f))
                    Text("(0,30 g/l sangre)", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.9f))
                }
            }
            Canvas(
                modifier = Modifier
                    .weight(1.25f)
                    .fillMaxSize()
            ) {
                drawBlueprintBackdrop()
                val w = size.width
                val h = size.height
                // Camión visto desde arriba + zona ángulo muerto derecho
                drawRoundRect(TruckWhiteBody, Offset(w * 0.12f, h * 0.16f), Size(w * 0.30f, h * 0.68f), CornerRadius(10f, 10f))
                drawRoundRect(DgtSignBlue, Offset(w * 0.12f, h * 0.16f), Size(w * 0.30f, h * 0.22f), CornerRadius(10f, 10f))
                val blindZone = Path().apply {
                    moveTo(w * 0.42f, h * 0.22f)
                    lineTo(w * 0.92f, h * 0.10f)
                    lineTo(w * 0.92f, h * 0.88f)
                    lineTo(w * 0.42f, h * 0.78f)
                    close()
                }
                drawPath(blindZone, color = DgtSignOrange.copy(alpha = 0.42f))
                drawCircle(DgtSignRed, radius = 9f, center = Offset(w * 0.72f, h * 0.50f))
                drawCanvasTag(textMeasurer, "Ángulo muerto derecho", Offset(w * 0.44f, h * 0.06f), borderColor = DgtSignOrange)
            }
        }
        DiagramLegendFlow(
            listOf(
                "Profesionales >3.500 kg: 0,15 mg/l" to DgtSignRed,
                "Descanso cada 2h o 200 km" to DgtSignBlue
            )
        )
    }
}

@Composable
private fun DiagramFrenosNeumaticos(modifier: Modifier = Modifier) {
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

            // Línea neumática principal conectando los 4 bloques
            drawLine(BlueprintCyan, Offset(w * 0.14f, h * 0.48f), Offset(w * 0.86f, h * 0.48f), strokeWidth = 5f)
            drawCanvasTag(textMeasurer, "1. Compresor", Offset(w * 0.04f, h * 0.22f), borderColor = BlueprintCyan)
            drawCanvasTag(textMeasurer, "2. Secador", Offset(w * 0.29f, h * 0.56f), borderColor = DgtGreenZone)
            drawCanvasTag(textMeasurer, "3. Calderines", Offset(w * 0.52f, h * 0.22f), borderColor = BlueprintAmber)
            drawCanvasTag(textMeasurer, "4. Válv. 4 vías", Offset(w * 0.72f, h * 0.56f), borderColor = DgtSignOrange)
        }
        DiagramLegendFlow(
            listOf(
                "Sin aire: muelles bloquean ruedas" to DgtSignRed,
                "Bajada: Retarder + freno motor" to DgtGreenZone,
                "Fading: sobrecalentamiento" to DgtSignOrange
            )
        )
    }
}

@Composable
private fun DiagramMotorNeumaticos(modifier: Modifier = Modifier) {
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

            // Rueda de gran detalle a la izquierda
            drawTruckWheel(Offset(w * 0.22f, h * 0.52f), radius = h * 0.34f, isDriveHighlight = true)
            drawCanvasTag(textMeasurer, "Dibujo ≥ 1,6 mm", Offset(w * 0.04f, h * 0.08f), borderColor = BlueprintAmber)

            // Testigos / módulos a la derecha
            drawCanvasTag(textMeasurer, "AdBlue SCR: tapón AZUL", Offset(w * 0.44f, h * 0.16f), borderColor = DgtSignBlue)
            drawCanvasTag(textMeasurer, "Gemelas bajas = incendio", Offset(w * 0.44f, h * 0.44f), borderColor = DgtSignOrange)
            drawCanvasTag(textMeasurer, "Reventón: NO frenar brusco", Offset(w * 0.44f, h * 0.72f), borderColor = DgtSignRed)
        }
        DiagramLegendFlow(
            listOf(
                "Presión siempre en FRÍO" to DgtTruckSteel,
                "Cadenas en eje motriz" to DgtSignBlue,
                "Reesculturado: REGROOVABLE" to DgtGreenZone
            )
        )
    }
}

@Composable
private fun DiagramEficienteEmergencias(modifier: Modifier = Modifier) {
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

            // Cuentarrevoluciones detallado con zona verde y aguja
            val dialCenter = Offset(w * 0.22f, h * 0.54f)
            val dialR = h * 0.34f
            drawArc(
                color = DgtAsphaltLight,
                startAngle = 145f,
                sweepAngle = 250f,
                useCenter = false,
                topLeft = Offset(dialCenter.x - dialR, dialCenter.y - dialR),
                size = Size(dialR * 2, dialR * 2),
                style = Stroke(width = 14f, cap = StrokeCap.Round)
            )
            drawArc(
                color = DgtGreenZone,
                startAngle = 175f,
                sweepAngle = 95f,
                useCenter = false,
                topLeft = Offset(dialCenter.x - dialR, dialCenter.y - dialR),
                size = Size(dialR * 2, dialR * 2),
                style = Stroke(width = 16f, cap = StrokeCap.Round)
            )
            drawArc(
                color = DgtSignRed,
                startAngle = 340f,
                sweepAngle = 55f,
                useCenter = false,
                topLeft = Offset(dialCenter.x - dialR, dialCenter.y - dialR),
                size = Size(dialR * 2, dialR * 2),
                style = Stroke(width = 14f, cap = StrokeCap.Round)
            )
            // Aguja en zona verde
            drawLine(Color.White, dialCenter, Offset(dialCenter.x - dialR * 0.55f, dialCenter.y - dialR * 0.45f), strokeWidth = 4f, cap = StrokeCap.Round)
            drawCircle(BlueprintAmber, radius = 6f, center = dialCenter)
            drawCanvasTag(textMeasurer, "Zona Verde RPM", Offset(w * 0.05f, h * 0.07f), borderColor = DgtGreenZone)

            // Camión con V-16 encendida en el techo
            drawDetailedRigidTruckRight(
                leftX = w * 0.44f,
                rightX = w * 0.94f,
                topY = h * 0.28f,
                groundY = h * 0.84f,
                axleCount = 2
            )
            drawCircle(DgtSignOrange, radius = 9f, center = Offset(w * 0.84f, h * 0.24f))
            drawCircle(DgtSignYellow, radius = 4.5f, center = Offset(w * 0.84f, h * 0.24f))
            drawCanvasTag(textMeasurer, "Baliza V-16 DGT 3.0 (2026)", Offset(w * 0.45f, h * 0.07f), borderColor = DgtSignOrange)
        }
        DiagramLegendFlow(
            listOf(
                "Cinturón reparto: SIEMPRE (RD 518/2026)" to DgtSignRed,
                "Chaleco antes de bajar" to DgtSignOrange,
                "Protocolo P · A · S (112)" to DgtSignBlue
            )
        )
    }
}
