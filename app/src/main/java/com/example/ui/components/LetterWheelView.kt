package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.LocalSeasonPalette
import com.example.ui.theme.PlusJakartaSansFontFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun LetterWheelView(
    letters: List<Char>,
    hapticsEnabled: Boolean,
    onSelectionChanged: (String) -> Unit,
    onLetterPicked: (Int) -> Unit,
    onWordSubmitted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val seasonPalette = LocalSeasonPalette.current
    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current

    val currentOnSelectionChanged by rememberUpdatedState(onSelectionChanged)
    val currentOnLetterPicked by rememberUpdatedState(onLetterPicked)
    val currentOnWordSubmitted by rememberUpdatedState(onWordSubmitted)
    val currentHapticsEnabled by rememberUpdatedState(hapticsEnabled)

    val selectedIndices = remember(letters) { mutableStateListOf<Int>() }
    var activePointer by remember(letters) { mutableStateOf<Offset?>(null) }

    BoxWithConstraints(
        modifier = modifier
            .testTag("letter_wheel"),
        contentAlignment = Alignment.Center
    ) {
        val wheelSizeDp = minOf(maxWidth, maxHeight, 248.dp).coerceAtLeast(188.dp)
        val nodeSizeDp = if (letters.size >= 7) 52.dp else 56.dp

        val wheelSizePx = with(density) { wheelSizeDp.toPx() }
        val nodeSizePx = with(density) { nodeSizeDp.toPx() }
        val centerPx = Offset(wheelSizePx / 2f, wheelSizePx / 2f)
        val orbitRadiusPx = (wheelSizePx / 2f) - (nodeSizePx * 0.68f)
        val hitRadiusPx = nodeSizePx * 0.60f

        val nodeCenters = remember(letters, wheelSizePx, nodeSizePx) {
            val count = letters.size.coerceAtLeast(1)
            List(count) { idx ->
                val angleRad = (-PI / 2.0) + (2.0 * PI * idx / count)
                Offset(
                    x = centerPx.x + (orbitRadiusPx * cos(angleRad)).toFloat(),
                    y = centerPx.y + (orbitRadiusPx * sin(angleRad)).toFloat()
                )
            }
        }

        val wheelSurfaceColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.86f)
        val wheelBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)

        Box(
            modifier = Modifier
                .size(wheelSizeDp)
                .background(wheelSurfaceColor, CircleShape)
                .border(1.5.dp, wheelBorderColor, CircleShape)
                .pointerInput(letters, nodeCenters) {
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        selectedIndices.clear()
                        activePointer = down.position

                        fun findHitNode(pos: Offset): Int {
                            var bestIndex = -1
                            var bestDist = Float.MAX_VALUE
                            nodeCenters.forEachIndexed { idx, center ->
                                val dist = hypot(pos.x - center.x, pos.y - center.y)
                                if (dist <= hitRadiusPx && dist < bestDist) {
                                    bestDist = dist
                                    bestIndex = idx
                                }
                            }
                            return bestIndex
                        }

                        val firstHit = findHitNode(down.position)
                        if (firstHit != -1) {
                            selectedIndices.add(firstHit)
                            if (currentHapticsEnabled) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            }
                            currentOnLetterPicked(0)
                            currentOnSelectionChanged(
                                selectedIndices.map { letters[it] }.joinToString("")
                            )
                        }

                        while (true) {
                            val event = awaitPointerEvent()
                            val change = event.changes.firstOrNull() ?: break
                            if (!change.pressed) {
                                val word = selectedIndices.map { letters[it] }.joinToString("")
                                selectedIndices.clear()
                                activePointer = null
                                currentOnSelectionChanged("")
                                if (word.isNotEmpty()) {
                                    currentOnWordSubmitted(word)
                                }
                                break
                            }

                            change.consume()
                            activePointer = change.position
                            val hitIdx = findHitNode(change.position)
                            if (hitIdx != -1) {
                                if (selectedIndices.size >= 2 && selectedIndices[selectedIndices.size - 2] == hitIdx) {
                                    // Smooth backtrack deselect
                                    selectedIndices.removeAt(selectedIndices.lastIndex)
                                    if (currentHapticsEnabled) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    }
                                    currentOnSelectionChanged(
                                        selectedIndices.map { letters[it] }.joinToString("")
                                    )
                                } else if (hitIdx !in selectedIndices) {
                                    selectedIndices.add(hitIdx)
                                    if (currentHapticsEnabled) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    }
                                    currentOnLetterPicked(selectedIndices.lastIndex)
                                    currentOnSelectionChanged(
                                        selectedIndices.map { letters[it] }.joinToString("")
                                    )
                                }
                            }
                        }
                    }
                }
        ) {
            // Smooth continuous line connection trail
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeWidthPx = 9.dp.toPx()
                if (selectedIndices.isNotEmpty()) {
                    for (i in 0 until selectedIndices.size - 1) {
                        val start = nodeCenters[selectedIndices[i]]
                        val end = nodeCenters[selectedIndices[i + 1]]
                        drawLine(
                            color = seasonPalette.wheelLine.copy(alpha = 0.85f),
                            start = start,
                            end = end,
                            strokeWidth = strokeWidthPx,
                            cap = StrokeCap.Round
                        )
                    }
                    val lastNode = nodeCenters[selectedIndices.last()]
                    val pointer = activePointer
                    if (pointer != null) {
                        drawLine(
                            color = seasonPalette.wheelLine.copy(alpha = 0.50f),
                            start = lastNode,
                            end = pointer,
                            strokeWidth = strokeWidthPx * 0.85f,
                            cap = StrokeCap.Round
                        )
                        drawCircle(
                            color = seasonPalette.wheelLine.copy(alpha = 0.35f),
                            radius = 10.dp.toPx(),
                            center = pointer
                        )
                    }
                }
            }

            // Letter Nodes around the circle
            letters.forEachIndexed { idx, ch ->
                val isSelected = idx in selectedIndices
                val scale by animateFloatAsState(
                    targetValue = if (isSelected) 1.14f else 1f,
                    animationSpec = spring(dampingRatio = 0.55f),
                    label = "wheelNodeScale"
                )
                val center = nodeCenters[idx]
                val offsetX = (center.x - nodeSizePx / 2f).roundToInt()
                val offsetY = (center.y - nodeSizePx / 2f).roundToInt()

                Surface(
                    modifier = Modifier
                        .offset { IntOffset(offsetX, offsetY) }
                        .size(nodeSizeDp)
                        .scale(scale)
                        .semantics { contentDescription = "Letter $ch" },
                    shape = CircleShape,
                    color = if (isSelected) {
                        seasonPalette.wheelNodeSelected
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHigh
                    },
                    shadowElevation = if (isSelected) 6.dp else 2.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = ch.toString(),
                            fontFamily = PlusJakartaSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = if (letters.size >= 7) 21.sp else 23.sp,
                            color = if (isSelected) {
                                seasonPalette.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }
                }
            }
        }
    }
}
