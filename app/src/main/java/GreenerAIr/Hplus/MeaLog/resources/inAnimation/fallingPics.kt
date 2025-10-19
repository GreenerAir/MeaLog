package GreenerAIr.Hplus.MeaLog.resources.inAnimation

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap

data class fallingPics(
    val image: ImageBitmap,
    var currentOffset: Offset,
    val targetOffset: Offset,
    var rotation: Float,
    val scale: Float,
    var progress: Float = 0f,
    val isLastPhoto: Boolean = false
)
