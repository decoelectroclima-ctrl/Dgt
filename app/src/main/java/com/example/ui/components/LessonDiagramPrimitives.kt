package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DgtAsphalt
import com.example.ui.theme.DgtAsphaltLight
import com.example.ui.theme.DgtLaneWhite
import com.example.ui.theme.DgtSignBlue
import com.example.ui.theme.DgtSignOrange
import com.example.ui.theme.DgtSignRed
import com.example.ui.theme.DgtSignYellow
import com.example.ui.theme.DgtTruckSteel
import kotlin.math.cos
import kotlin.math.sin

internal val BlueprintBgTop = Color(0xFF0C1B2E)
internal val BlueprintBgBottom = Color(0xFF132A46)
internal val BlueprintGridLine = Color(0xFF23456E)
internal val BlueprintCyan = Color(0xFF38BDF8)
internal val BlueprintAmber = Color(0xFFFBBF24)
internal val TruckWhiteBody = Color(0xFFF1F5F9)
internal val TruckShadowBody = Color(0xFFCBD5E1)
internal val TruckGlass = Color(0xFF334155)
internal val TruckGlassHighlight = Color(0xFF64748B)
internal val ChassisGray = Color(0xFF1E293B)

internal fun DrawScope.drawBlueprintBackdrop() {
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(BlueprintBgTop, BlueprintBgBottom)),
        topLeft = Offset.Zero,
        size = size,
        cornerRadius = CornerRadius(18f, 18f)
    )
    val step = 28f
    var x = step
    while (x < size.width) {
        drawLine(
            color = BlueprintGridLine.copy(alpha = 0.45f),
            start = Offset(x, 0f),
            end = Offset(x, size.height),
            strokeWidth = 1f
        )
        x += step
    }
    var y = step
    while (y < size.height) {
        drawLine(
            color = BlueprintGridLine.copy(alpha = 0.45f),
            start = Offset(0f, y),
            end = Offset(size.width, y),
            strokeWidth = 1f
        )
        y += step
    }
}

internal fun DrawScope.drawHighwayBackdrop(isNight: Boolean = false) {
    val roadColor = if (isNight) Color(0xFF111827) else DgtAsphalt
    val shoulderColor = if (isNight) Color(0xFF1F2937) else DgtAsphaltLight.copy(alpha = 0.45f)
    drawRoundRect(
        color = roadColor,
        topLeft = Offset.Zero,
        size = size,
        cornerRadius = CornerRadius(18f, 18f)
    )
    drawRect(
        color = shoulderColor,
        topLeft = Offset(0f, size.height * 0.86f),
        size = Size(size.width, size.height * 0.14f)
    )
    drawLine(
        color = DgtLaneWhite.copy(alpha = 0.85f),
        start = Offset(0f, size.height * 0.86f),
        end = Offset(size.width, size.height * 0.86f),
        strokeWidth = 3f
    )
}

internal fun DrawScope.drawTruckWheel(
    center: Offset,
    radius: Float,
    rimHighlight: Color = DgtLaneWhite,
    tireColor: Color = Color(0xFF0F172A),
    isDriveHighlight: Boolean = false
) {
    drawCircle(color = tireColor, radius = radius, center = center)
    drawCircle(
        color = if (isDriveHighlight) DgtSignOrange else Color(0xFF475569),
        radius = radius * 0.84f,
        center = center,
        style = Stroke(width = (radius * 0.14f).coerceAtLeast(2f))
    )
    drawCircle(color = rimHighlight.copy(alpha = 0.88f), radius = radius * 0.56f, center = center)
    drawCircle(color = ChassisGray, radius = radius * 0.25f, center = center)
    // Pernos de rueda
    for (i in 0 until 6) {
        val angle = (i * 60.0) * Math.PI / 180.0
        val bx = center.x + (radius * 0.40f * cos(angle)).toFloat()
        val by = center.y + (radius * 0.40f * sin(angle)).toFloat()
        drawCircle(color = ChassisGray, radius = (radius * 0.06f).coerceAtLeast(1.5f), center = Offset(bx, by))
    }
}

/**
 * Dibuja un camión rígido europeo detallado visto de perfil mirando hacia la DERECHA.
 */
internal fun DrawScope.drawDetailedRigidTruckRight(
    leftX: Float,
    rightX: Float,
    topY: Float,
    groundY: Float,
    boxColor: Color = TruckWhiteBody,
    cabColor: Color = DgtSignBlue,
    axleCount: Int = 2,
    highlightDriveAxle: Boolean = false,
    showMirror: Boolean = true,
    showSideBars: Boolean = false,
    showRearBar: Boolean = false,
    showGaliboLights: Boolean = false
) {
    val totalW = rightX - leftX
    val height = groundY - topY
    val wheelR = (height * 0.145f).coerceIn(10f, 24f)
    val wheelCenterY = groundY - wheelR
    val chassisBottomY = wheelCenterY - wheelR * 0.28f

    val cabW = totalW * 0.25f
    val gapW = totalW * 0.025f
    val boxW = totalW - cabW - gapW
    val boxRightX = leftX + boxW
    val cabLeftX = boxRightX + gapW

    // Sombra en el suelo
    drawLine(
        color = Color.Black.copy(alpha = 0.4f),
        start = Offset(leftX + 6f, groundY),
        end = Offset(rightX - 6f, groundY),
        strokeWidth = 4f,
        cap = StrokeCap.Round
    )

    // Larguero del chasis
    drawRect(
        color = ChassisGray,
        topLeft = Offset(leftX + totalW * 0.03f, chassisBottomY - height * 0.08f),
        size = Size(totalW * 0.93f, height * 0.09f)
    )

    // Caja cerrada de carga con nervaduras verticales
    val boxTopY = topY
    val boxH = (chassisBottomY - height * 0.08f) - boxTopY
    drawRoundRect(
        color = boxColor,
        topLeft = Offset(leftX, boxTopY),
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawRoundRect(
        color = TruckShadowBody,
        topLeft = Offset(leftX, boxTopY),
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(6f, 6f),
        style = Stroke(width = 2f)
    )
    val ribs = 6
    for (i in 1 until ribs) {
        val rx = leftX + (boxW / ribs) * i
        drawLine(
            color = TruckShadowBody.copy(alpha = 0.65f),
            start = Offset(rx, boxTopY + 5f),
            end = Offset(rx, boxTopY + boxH - 5f),
            strokeWidth = 1.5f
        )
    }

    // Cabina delantera aerodinámica (mirando a la derecha)
    val cabTopY = topY + height * 0.08f
    val cabBottomY = chassisBottomY
    val cabPath = Path().apply {
        moveTo(cabLeftX, cabBottomY)
        lineTo(cabLeftX, cabTopY)
        lineTo(cabLeftX + cabW * 0.72f, cabTopY)
        lineTo(rightX - cabW * 0.06f, cabTopY + height * 0.36f)
        lineTo(rightX, cabTopY + height * 0.44f)
        lineTo(rightX, cabBottomY)
        close()
    }
    drawPath(cabPath, color = cabColor)
    drawPath(cabPath, color = Color.White.copy(alpha = 0.35f), style = Stroke(width = 1.5f))

    // Deflector aerodinámico sobre cabina
    val deflector = Path().apply {
        moveTo(cabLeftX + cabW * 0.08f, cabTopY)
        lineTo(cabLeftX + cabW * 0.08f, topY + height * 0.01f)
        lineTo(cabLeftX + cabW * 0.58f, cabTopY)
        close()
    }
    drawPath(deflector, color = cabColor.copy(alpha = 0.85f))

    // Parabrisas y ventanilla lateral
    val windshield = Path().apply {
        moveTo(cabLeftX + cabW * 0.68f, cabTopY + height * 0.06f)
        lineTo(rightX - cabW * 0.11f, cabTopY + height * 0.34f)
        lineTo(cabLeftX + cabW * 0.56f, cabTopY + height * 0.34f)
        close()
    }
    drawPath(windshield, color = TruckGlass)
    drawRoundRect(
        color = TruckGlass,
        topLeft = Offset(cabLeftX + cabW * 0.14f, cabTopY + height * 0.09f),
        size = Size(cabW * 0.35f, height * 0.24f),
        cornerRadius = CornerRadius(4f, 4f)
    )

    // Calandra y faro delantero
    drawRoundRect(
        color = ChassisGray.copy(alpha = 0.75f),
        topLeft = Offset(rightX - cabW * 0.22f, cabBottomY - height * 0.23f),
        size = Size(cabW * 0.20f, height * 0.14f),
        cornerRadius = CornerRadius(3f, 3f)
    )
    drawRoundRect(
        color = DgtSignYellow,
        topLeft = Offset(rightX - cabW * 0.15f, cabBottomY - height * 0.14f),
        size = Size(cabW * 0.13f, height * 0.08f),
        cornerRadius = CornerRadius(2f, 2f)
    )

    // Espejos exteriores y antevisor
    if (showMirror) {
        drawRoundRect(
            color = ChassisGray,
            topLeft = Offset(cabLeftX + cabW * 0.54f, cabTopY + height * 0.12f),
            size = Size(cabW * 0.12f, height * 0.22f),
            cornerRadius = CornerRadius(3f, 3f)
        )
        drawCircle(
            color = DgtSignYellow,
            radius = 4f,
            center = Offset(rightX - cabW * 0.04f, cabTopY + height * 0.07f)
        )
    }

    // Depósito de combustible entre ejes
    val tankW = boxW * 0.24f
    val tankX = boxRightX - tankW - boxW * 0.05f
    drawRoundRect(
        color = Color(0xFF94A3B8),
        topLeft = Offset(tankX, chassisBottomY - height * 0.06f),
        size = Size(tankW, height * 0.14f),
        cornerRadius = CornerRadius(5f, 5f)
    )

    // Protecciones antiempotramiento
    if (showSideBars) {
        val barStart = leftX + boxW * 0.38f
        val barEnd = boxRightX - boxW * 0.03f
        drawLine(
            color = DgtSignYellow,
            start = Offset(barStart, chassisBottomY + height * 0.02f),
            end = Offset(barEnd, chassisBottomY + height * 0.02f),
            strokeWidth = 5f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = DgtSignYellow,
            start = Offset(barStart, chassisBottomY + height * 0.09f),
            end = Offset(barEnd, chassisBottomY + height * 0.09f),
            strokeWidth = 5f,
            cap = StrokeCap.Round
        )
    }
    if (showRearBar) {
        drawLine(
            color = DgtSignRed,
            start = Offset(leftX - 8f, chassisBottomY + height * 0.06f),
            end = Offset(leftX + 10f, chassisBottomY + height * 0.06f),
            strokeWidth = 7f,
            cap = StrokeCap.Round
        )
    }

    // Luces de gálibo y laterales
    if (showGaliboLights) {
        drawCircle(DgtLaneWhite, radius = 5f, center = Offset(cabLeftX + cabW * 0.68f, cabTopY + 5f))
        drawCircle(DgtSignRed, radius = 5f, center = Offset(leftX + 5f, boxTopY + 5f))
        listOf(0.18f, 0.45f, 0.72f).forEach { frac ->
            drawCircle(DgtSignYellow, radius = 4f, center = Offset(leftX + boxW * frac, boxTopY + boxH - 4f))
        }
    }

    // Ruedas según número de ejes (2, 3 o 4)
    val frontWheelX = cabLeftX + cabW * 0.48f
    drawTruckWheel(Offset(frontWheelX, wheelCenterY), wheelR, isDriveHighlight = false)

    when (axleCount) {
        2 -> {
            drawTruckWheel(
                Offset(leftX + boxW * 0.24f, wheelCenterY),
                wheelR,
                isDriveHighlight = highlightDriveAxle
            )
        }
        3 -> {
            drawTruckWheel(Offset(leftX + boxW * 0.18f, wheelCenterY), wheelR, isDriveHighlight = false)
            drawTruckWheel(
                Offset(leftX + boxW * 0.35f, wheelCenterY),
                wheelR,
                isDriveHighlight = highlightDriveAxle
            )
        }
        else -> { // 4 ejes (2 direccionales delante + 2 detrás)
            drawTruckWheel(Offset(leftX + boxW * 0.16f, wheelCenterY), wheelR, isDriveHighlight = false)
            drawTruckWheel(
                Offset(leftX + boxW * 0.32f, wheelCenterY),
                wheelR,
                isDriveHighlight = highlightDriveAxle
            )
            drawTruckWheel(Offset(boxRightX - boxW * 0.06f, wheelCenterY), wheelR, isDriveHighlight = false)
        }
    }
}

/**
 * Dibuja una línea de cota CAD con flechas y etiqueta centrada usando TextMeasurer.
 */
internal fun DrawScope.drawDimensionArrow(
    textMeasurer: TextMeasurer,
    start: Offset,
    end: Offset,
    label: String,
    color: Color = BlueprintCyan
) {
    drawLine(color = color, start = start, end = end, strokeWidth = 2.5f)
    val isHorizontal = kotlin.math.abs(end.x - start.x) >= kotlin.math.abs(end.y - start.y)
    val tick = 7f
    if (isHorizontal) {
        drawLine(color, Offset(start.x, start.y - tick), Offset(start.x, start.y + tick), strokeWidth = 2f)
        drawLine(color, Offset(end.x, end.y - tick), Offset(end.x, end.y + tick), strokeWidth = 2f)
    } else {
        drawLine(color, Offset(start.x - tick, start.y), Offset(start.x + tick, start.y), strokeWidth = 2f)
        drawLine(color, Offset(end.x - tick, end.y), Offset(end.x + tick, end.y), strokeWidth = 2f)
    }

    val measured = textMeasurer.measure(
        text = label,
        style = TextStyle(
            color = Color.White,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    )
    val midX = (start.x + end.x) / 2f
    val midY = (start.y + end.y) / 2f
    val padH = 6f
    val padV = 3f
    val bgW = measured.size.width + padH * 2f
    val bgH = measured.size.height + padV * 2f
    val bgLeft = (midX - bgW / 2f).coerceIn(4f, (size.width - bgW - 4f).coerceAtLeast(4f))
    val bgTop = (midY - bgH / 2f).coerceIn(4f, (size.height - bgH - 4f).coerceAtLeast(4f))
    drawRoundRect(
        color = BlueprintBgTop.copy(alpha = 0.92f),
        topLeft = Offset(bgLeft, bgTop),
        size = Size(bgW, bgH),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawRoundRect(
        color = color,
        topLeft = Offset(bgLeft, bgTop),
        size = Size(bgW, bgH),
        cornerRadius = CornerRadius(6f, 6f),
        style = Stroke(width = 1.5f)
    )
    drawText(
        textLayoutResult = measured,
        topLeft = Offset(bgLeft + padH, bgTop + padV)
    )
}

internal fun DrawScope.drawCanvasTag(
    textMeasurer: TextMeasurer,
    text: String,
    topLeft: Offset,
    bgColor: Color = BlueprintBgTop.copy(alpha = 0.88f),
    borderColor: Color = BlueprintCyan,
    textColor: Color = Color.White
) {
    val measured = textMeasurer.measure(
        text = text,
        style = TextStyle(color = textColor, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
    )
    val padH = 7f
    val padV = 3f
    val w = measured.size.width + padH * 2f
    val h = measured.size.height + padV * 2f
    val x = topLeft.x.coerceIn(2f, (size.width - w - 2f).coerceAtLeast(2f))
    val y = topLeft.y.coerceIn(2f, (size.height - h - 2f).coerceAtLeast(2f))
    drawRoundRect(bgColor, Offset(x, y), Size(w, h), CornerRadius(6f, 6f))
    drawRoundRect(borderColor, Offset(x, y), Size(w, h), CornerRadius(6f, 6f), style = Stroke(1.4f))
    drawText(measured, topLeft = Offset(x + padH, y + padV))
}

internal fun DrawScope.drawDashedLaneLine(y: Float, startX: Float = 0f, endX: Float = size.width) {
    drawLine(
        color = DgtLaneWhite.copy(alpha = 0.9f),
        start = Offset(startX, y),
        end = Offset(endX, y),
        strokeWidth = 3f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 14f), 0f)
    )
}

internal fun DrawScope.drawTriangularSign(
    center: Offset,
    radius: Float,
    textMeasurer: TextMeasurer,
    symbolText: String
) {
    val p = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + radius * 0.92f, center.y + radius * 0.72f)
        lineTo(center.x - radius * 0.92f, center.y + radius * 0.72f)
        close()
    }
    drawPath(p, color = DgtLaneWhite)
    drawPath(
        p,
        color = DgtSignRed,
        style = Stroke(width = (radius * 0.22f).coerceAtLeast(4f), join = StrokeJoin.Round)
    )
    val measured = textMeasurer.measure(
        text = symbolText,
        style = TextStyle(color = Color.Black, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    )
    drawText(
        measured,
        topLeft = Offset(
            center.x - measured.size.width / 2f,
            center.y + radius * 0.08f - measured.size.height / 2f
        )
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun DiagramLegendFlow(
    items: List<Pair<String, Color>>,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items.forEach { (label, color) ->
            val textColor = if (color == DgtSignYellow || color == BlueprintAmber || color == BlueprintCyan) {
                Color(0xFF0F172A)
            } else {
                Color.White
            }
            DiagramBadgePill(text = label, bgColor = color, textColor = textColor)
        }
    }
}

@Composable
internal fun DiagramBadgePill(text: String, bgColor: Color, textColor: Color = Color.White) {
    Surface(
        color = bgColor,
        contentColor = textColor,
        shape = RoundedCornerShape(999.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = textColor,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
        )
    }
}
