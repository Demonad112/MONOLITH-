package com.monolith.biometrics.ui.theme

import androidx.compose.foundation.shape.GenericShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 45-degree chamfered instrument plate silhouette echoing the sculpted MONOLITH logo facets.
 */
fun chamferedPlateShape(cut: Dp = 10.dp): Shape = GenericShape { size, _ ->
    val c = cut.value * 2.5f
    val clamped = c.coerceAtMost(minOf(size.width, size.height) * 0.35f)
    moveTo(clamped, 0f)
    lineTo(size.width, 0f)
    lineTo(size.width, size.height - clamped)
    lineTo(size.width - clamped, size.height)
    lineTo(0f, size.height)
    lineTo(0f, clamped)
    close()
}
