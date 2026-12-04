package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R

@DrawableRes
fun lessonPhotoRes(lessonId: Int): Int {
    return when (lessonId) {
        1, 12 -> R.drawable.img_hero_truck_c
        2 -> R.drawable.img_cargo_truck
        3, 4, 21 -> R.drawable.img_axle_weights_diagram
        5, 6, 15, 20 -> R.drawable.img_truck_safety_inspection
        7, 14, 16 -> R.drawable.img_loading_dock_cargo
        8, 9, 10, 11 -> R.drawable.img_highway_truck_lanes
        17, 18 -> R.drawable.img_tacografo_card
        13, 19 -> R.drawable.img_trampas_alert
        22 -> R.drawable.img_emergency_v16_road
        else -> R.drawable.img_hero_truck_c
    }
}

fun lessonVisualCaption(lessonId: Int): String {
    return when (lessonId) {
        1 -> "Esquema visual: Requisitos y masas del Permiso C / C1"
        2 -> "Comparativa visual: Cabina de Camión vs. Furgón integrado"
        3 -> "Diagrama de ejes 2026: 18t / 25-26t / 31-32t, 12t motor y 44t conjuntos"
        4 -> "Cotas oficiales DGT: 12,00 m rígido · 4,00 m alto · 2,55/2,60 m ancho"
        5 -> "Señalización luminosa: gálibo >2,10 m, laterales >6 m y V-6 >12 m"
        6 -> "Equipamiento de seguridad: espejos II-VI, barras y limitador 90"
        7 -> "Esquema de carga sobresaliente (2m/3m) y panel oficial V-20"
        8 -> "Distribución en autopista de 3 carriles: prohibido 3º carril"
        9 -> "Discos oficiales de velocidad genérica para camiones (>3.500 kg)"
        10 -> "Separación mínima en carretera (50 m) y en túneles (150 m / 6 s)"
        11 -> "Ciclistas e inmovilizados (1,50 m y -20 km/h) y barrido del voladizo"
        12 -> "Señales R-5, R-6 y gran pendiente ≥ 7% en pasos estrechos"
        13 -> "Señales clave de prohibición: R-106, R-107 (MMA) vs. R-201 (Real)"
        14 -> "Orientación de ruedas directrices y calzos en subida y bajada"
        15 -> "Ubicación oficial de pegatina V-19 y plazos de ITV pesada"
        16 -> "Panel naranja ADR (peligro / ONU) y cualificación CAP"
        17 -> "Símbolos del tacógrafo digital y regla de 56 días a bordo"
        18 -> "Línea temporal CE 561/2006: 4h30 · pausa 15+30 · descansos"
        19 -> "Tasa profesional 0,15 mg/l y ángulo muerto derecho en giros"
        20 -> "Circuito neumático: compresor, secador, calderines y válvula 4 vías"
        21 -> "Mantenimiento: dibujo mínimo 1,6 mm, AdBlue SCR y reventón"
        22 -> "Conducción en Zona Verde, señal V-16 en techo y protocolo PAS"
        else -> "Esquema técnico oficial DGT Permiso C"
    }
}

/**
 * Ilustración técnica y fotográfica completa para cada una de las 22 lecciones,
 * con lámina panorámica de alta resolución, plano técnico CAD y visor ampliable a pantalla completa.
 */
@Composable
fun LessonIllustrationCard(
    lessonId: Int,
    lessonTitle: String,
    modifier: Modifier = Modifier
) {
    var showZoomDialog by remember { mutableStateOf(false) }

    if (showZoomDialog) {
        LessonIllustrationFullscreenDialog(
            lessonId = lessonId,
            lessonTitle = lessonTitle,
            onDismiss = { showZoomDialog = false }
        )
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Lámina fotográfica / plano ilustrativo en formato 16:9 amplio
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(178.dp)
                .clip(MaterialTheme.shapes.medium)
                .clickable { showZoomDialog = true }
                .testTag("lesson_photo_zoom_$lessonId")
        ) {
            Image(
                painter = painterResource(id = lessonPhotoRes(lessonId)),
                contentDescription = "Ilustración fotográfica del Tema $lessonId: $lessonTitle",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.15f),
                                Color.Black.copy(alpha = 0.68f)
                            )
                        )
                    )
            )
            Surface(
                color = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary,
                shape = RoundedCornerShape(999.dp),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp)
            ) {
                Text(
                    text = "LÁMINA TEMA $lessonId · DGT",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Surface(
                color = Color.Black.copy(alpha = 0.65f),
                contentColor = Color.White,
                shape = RoundedCornerShape(999.dp),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ZoomIn,
                        contentDescription = "Ampliar infografía del tema $lessonId",
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Ampliar",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }

        // Infografía técnica detallada estilo plano CAD / manual DGT
        Surface(
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .fillMaxWidth()
                .height(228.dp)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = MaterialTheme.shapes.medium
                )
                .clip(MaterialTheme.shapes.medium)
                .clickable { showZoomDialog = true }
                .testTag("lesson_diagram_zoom_$lessonId")
        ) {
            if (lessonId <= 11) {
                LessonDiagramPart1(lessonId = lessonId)
            } else {
                LessonDiagramPart2(lessonId = lessonId)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = lessonVisualCaption(lessonId),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Toca para ampliar",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun LessonIllustrationFullscreenDialog(
    lessonId: Int,
    lessonTitle: String,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Infografía · Tema $lessonId",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = lessonTitle,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("close_illustration_zoom_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Cerrar visor ampliado"
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Image(
                        painter = painterResource(id = lessonPhotoRes(lessonId)),
                        contentDescription = "Fotografía ampliada del Tema $lessonId",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(225.dp)
                            .clip(MaterialTheme.shapes.large)
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        shape = MaterialTheme.shapes.large,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outlineVariant,
                                shape = MaterialTheme.shapes.large
                            )
                    ) {
                        if (lessonId <= 11) {
                            LessonDiagramPart1(lessonId = lessonId)
                        } else {
                            LessonDiagramPart2(lessonId = lessonId)
                        }
                    }

                    Text(
                        text = lessonVisualCaption(lessonId),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

/**
 * Miniatura visual con fotografía temática + etiqueta gráfica para cada tarjeta del temario.
 */
@Composable
fun LessonVisualThumbnail(
    lessonId: Int,
    lessonTitle: String,
    isLocked: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(width = 76.dp, height = 60.dp)
            .clip(RoundedCornerShape(12.dp))
    ) {
        Image(
            painter = painterResource(id = lessonPhotoRes(lessonId)),
            contentDescription = "Imagen del Tema $lessonId: $lessonTitle",
            contentScale = ContentScale.Crop,
            alpha = if (isLocked) 0.45f else 1f,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = if (isLocked) 0.48f else 0.16f)
                )
        )
        Surface(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.88f),
            contentColor = Color.White,
            shape = RoundedCornerShape(6.dp),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(4.dp)
        ) {
            Text(
                text = "T$lessonId",
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
            )
        }
    }
}
