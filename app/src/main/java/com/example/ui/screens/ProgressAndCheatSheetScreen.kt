package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.R
import com.example.ui.components.StatusPill
import com.example.ui.viewmodel.DashboardUiState

private data class CheatSheetGroup(
    val title: String,
    val rows: List<Pair<String, String>>
)

@Composable
fun ProgressAndCheatSheetScreen(
    uiState: DashboardUiState,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showResetDialog by remember { mutableStateOf(false) }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("¿Reiniciar todo el progreso?") },
            text = { Text("Se borrarán tus notas de test, fichas dominadas, historial de simulacros y fallos guardados.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    }
                ) {
                    Text("Reiniciar", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    val cheatSheet = remember {
        listOf(
            CheatSheetGroup(
                title = "Velocidades Genéricas Camión (> 3.500 kg)",
                rows = listOf(
                    "Autopista / Autovía" to "90 km/h (mín. 60 km/h)",
                    "Autopista dentro de poblado" to "80 km/h",
                    "Carretera convencional" to "80 km/h (cualquier arcén)",
                    "Urbana 2+ carriles / Travesía" to "50 km/h",
                    "Urbana 1 carril / Plataforma única" to "30 km/h / 20 km/h",
                    "Mercancías peligrosas (ADR)" to "-10 km/h fuera · máx. 40 ciudad"
                )
            ),
            CheatSheetGroup(
                title = "Tacógrafo y Tiempos (CE 561/2006)",
                rows = listOf(
                    "Conducción ininterrumpida" to "Máx. 4h 30m -> Pausa 45m (ó 15+30)",
                    "Conducción diaria" to "9h (10h máx. 2 veces/semana)",
                    "Conducción semanal / bisemanal" to "56h / 90h",
                    "Descanso diario normal" to "11h consecutivas (ó 3h + 9h)",
                    "Descanso diario reducido" to "9h (máx. 3 veces/semana)",
                    "Descanso semanal" to "45h normal · 24h reducido",
                    "Registros a bordo" to "Día en curso + 56 días anteriores"
                )
            ),
            CheatSheetGroup(
                title = "Dimensiones, Masas y Novedades BOE 2026",
                rows = listOf(
                    "Rígido (Largo / Ancho / Alto)" to "12 m / 2,55 m (2,60 frigo) / 4 m (4,50 m exc.)",
                    "MMA Rígido 2 / 3 / 4 ejes" to "18 t / 25-26 t / 31-32 t",
                    "Eje simple motor / no motor" to "12 t (Ley 2026) / 10 t",
                    "Conjuntos >= 5 ejes" to "44 t (46 t intermodal)",
                    "Ciclistas / Inmovilizados (RD 518/26)" to ">= 1,50 m y -20 km/h bajo límite",
                    "Avería 2026 y Reparto urbano" to "Baliza V-16 techo · Cinturón siempre",
                    "Alcoholemia (> 3.500 kg)" to "0,15 mg/l aire (0,30 g/l sangre)",
                    "ITV Camión > 3.500 kg" to "Anual <= 10 años · Semestral > 10",
                    "Renovación Permiso C" to "Cada 5 años (<65) · Cada 3 años (>=65)",
                    "Carga sobresaliente (> 5 m)" to "2 m delante · 3 m detrás (V-20)"
                )
            )
        )
    }

    when (uiState) {
        DashboardUiState.Loading -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is DashboardUiState.Ready -> {
            val totalPassedExams = uiState.examAttempts.count { it.passed }

            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 820.dp),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Text(
                            text = "Tu Progreso y Chuleta DGT",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatCard(
                                label = "Preparación",
                                value = "${uiState.readinessPercent}%",
                                detail = "${uiState.passedLessonsCount}/${uiState.lessons.size} temas APTO",
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                label = "Fichas",
                                value = "${uiState.totalMasteredCards}/${uiState.totalCards}",
                                detail = "dominadas",
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                label = "Tests APTO",
                                value = "$totalPassedExams",
                                detail = "de ${uiState.examAttempts.size} hechos",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    item {
                        Card(
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.EmojiEvents,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = "Dominio por Lección",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                }
                                uiState.lessons.forEach { summary ->
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = "${summary.lesson.number}. ${summary.lesson.title}",
                                                style = MaterialTheme.typography.bodySmall,
                                                modifier = Modifier.weight(1f)
                                            )
                                            Text(
                                                text = summary.lesson.bestScorePercent?.let { "$it%" } ?: "—",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = if (summary.isLessonPassed) {
                                                    MaterialTheme.colorScheme.tertiary
                                                } else {
                                                    MaterialTheme.colorScheme.onSurfaceVariant
                                                }
                                            )
                                        }
                                        LinearProgressIndicator(
                                            progress = { summary.cardsProgress },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(5.dp)
                                                .clip(RoundedCornerShape(999.dp)),
                                            strokeCap = StrokeCap.Round
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Card(
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_tacografo_card),
                                    contentDescription = "Diagrama técnico de tacógrafo digital",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(76.dp)
                                        .clip(MaterialTheme.shapes.medium)
                                )
                                Spacer(Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    StatusPill(
                                        text = "REPASO EXPRESS",
                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = "Chuleta de Cifras Clave DGT",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = "Todas las cifras exactas que más caen en el examen teórico del Permiso C.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    items(cheatSheet) { group ->
                        Card(
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.Bookmark,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = group.title,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                }
                                group.rows.forEach { (key, value) ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Text(
                                            text = key,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            text = value,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        OutlinedButton(
                            onClick = { showResetDialog = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("reset_progress_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Reiniciar estadísticas y progreso",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }

                    item {
                        Text(
                            text = "Carnet C · Versión ${BuildConfig.VERSION_NAME} (Compilación ${BuildConfig.VERSION_CODE})",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .testTag("app_version_text")
                        )
                    }

                    item { Spacer(modifier = Modifier.height(12.dp)) }
                }
            }
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    detail: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = detail,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
