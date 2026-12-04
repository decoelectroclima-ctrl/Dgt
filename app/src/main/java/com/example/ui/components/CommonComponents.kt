package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Assignment
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.rounded.AddRoad
import androidx.compose.material.icons.rounded.AvTimer
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Highlight
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.LocalParking
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Scale
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.TireRepair
import androidx.compose.material.icons.rounded.Traffic
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

fun lessonIconForKey(key: String): ImageVector {
    return when (key) {
        "badge" -> Icons.Rounded.Badge
        "truck" -> Icons.Rounded.LocalShipping
        "scale" -> Icons.Rounded.Scale
        "dimensions" -> Icons.Rounded.Straighten
        "light" -> Icons.Rounded.Highlight
        "mirror" -> Icons.Rounded.Visibility
        "inventory" -> Icons.Rounded.Inventory2
        "lane" -> Icons.Rounded.AddRoad
        "speed" -> Icons.Rounded.Speed
        "distance" -> Icons.AutoMirrored.Rounded.CompareArrows
        "overtake" -> Icons.Rounded.SwapHoriz
        "priority" -> Icons.Rounded.SwapVert
        "sign" -> Icons.Rounded.Traffic
        "parking" -> Icons.Rounded.LocalParking
        "document" -> Icons.Rounded.Description
        "cargo_doc" -> Icons.AutoMirrored.Rounded.Assignment
        "tachograph" -> Icons.Rounded.AvTimer
        "schedule" -> Icons.Rounded.Schedule
        "alcohol" -> Icons.Rounded.HealthAndSafety
        "brakes" -> Icons.Rounded.TireRepair
        "build" -> Icons.Rounded.Build
        "shield" -> Icons.Rounded.Shield
        else -> Icons.Rounded.Speed
    }
}

@Composable
fun TrickQuestionBadge(
    modifier: Modifier = Modifier,
    text: String = "Pregunta Trampa DGT"
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        shape = RoundedCornerShape(999.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.WarningAmber,
                contentDescription = null,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
fun StatusPill(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = containerColor,
        contentColor = contentColor,
        shape = RoundedCornerShape(999.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun LessonBadgeIcon(
    iconKey: String,
    number: Int,
    passed: Boolean,
    isLocked: Boolean = false,
    modifier: Modifier = Modifier
) {
    val bgColor = when {
        isLocked -> MaterialTheme.colorScheme.surfaceVariant
        passed -> MaterialTheme.colorScheme.tertiaryContainer
        else -> MaterialTheme.colorScheme.primaryContainer
    }
    val iconTint = when {
        isLocked -> MaterialTheme.colorScheme.onSurfaceVariant
        passed -> MaterialTheme.colorScheme.onTertiaryContainer
        else -> MaterialTheme.colorScheme.onPrimaryContainer
    }
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isLocked) Icons.Rounded.Lock else lessonIconForKey(iconKey),
            contentDescription = if (isLocked) "Tema $number bloqueado" else "Tema $number",
            tint = iconTint,
            modifier = Modifier.size(22.dp)
        )
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(4.dp)
                .size(16.dp)
                .clip(CircleShape)
                .background(
                    if (isLocked) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.primary
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number.toString(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

fun formatDuration(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return "%02d:%02d".format(mins, secs)
}
