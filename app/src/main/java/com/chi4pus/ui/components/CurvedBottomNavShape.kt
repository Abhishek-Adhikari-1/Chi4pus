package com.chi4pus.ui.components

import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import kotlin.apply

class CurvedNavShape(
    private val radius: Float
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val width = size.width
        val height = size.height

        val centerX = width / 2

        val path = Path().apply {
            moveTo(0f, 0f)

            // Left straight edge
            lineTo(centerX - radius - 40f, 0f)

            // Curve dip
            quadraticTo(
                centerX, -radius,
                centerX + radius + 40f, 0f
            )

            // Right straight edge
            lineTo(width, 0f)

            // Down the rectangle
            lineTo(width, height)
            lineTo(0f, height)

            close()
        }

        return Outline.Generic(path)
    }
}
