package GreenerAIr.Hplus.MeaLog.resources.inAnimation

import android.graphics.BlurMaskFilter
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.AnimationState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun animationUI(
    imageResources: List<Int>,
    onAnimationComplete: () -> Unit
) {
    var currentState by remember { mutableStateOf(statesAnimation.STACKING) }
    var fallingPhotos by remember { mutableStateOf(emptyList<fallingPics>()) }

    LaunchedEffect(key1 = currentState) {
        when (currentState) {
            statesAnimation.STACKING -> {
                // Start the falling animation
                fallingPhotos = createFallingSequence(imageResources)
                animateFallingPhotos(fallingPhotos as MutableList<fallingPics>) {
                    currentState = statesAnimation.TRANSITIONING
                }
            }
            statesAnimation.TRANSITIONING -> {
                delay(1000) // Brief pause before login
                onAnimationComplete()
            }
            statesAnimation.LOGIN -> {
                // Handled by parent
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        when (currentState) {
            statesAnimation.STACKING, statesAnimation.TRANSITIONING -> {
                FallingPhotosStack(
                    fallingPhotos = fallingPhotos,
                    modifier = Modifier.fillMaxSize()
                )

                // Fade in transition text during transition
                if (currentState == statesAnimation.TRANSITIONING) {
                    Crossfade(
                        targetState = true,
                        modifier = Modifier.align(Alignment.Center)
                    ) { visible ->
                        if (visible) {
                            Text(
                                text = "Welcome",
                                style = MaterialTheme.typography.displayMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
            statesAnimation.LOGIN -> {
                // This will be handled by the parent after onAnimationComplete
            }
        }
    }
}

@Composable
fun FallingPhotosStack(
    fallingPhotos: List<fallingPics>,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        // Draw in reverse order so later photos appear on top
        fallingPhotos.sortedByDescending { it.targetOffset.y }.forEach { photo ->
            if (photo.progress > 0) {
                drawPhotoWithEffects(photo, this)
            }
        }
    }
}

private fun drawPhotoWithEffects(photo: fallingPics, scope: DrawScope) {
    // Draw shadow for depth
    if (photo.progress > 0.3f) {
        val shadowAlpha = (photo.progress * 0.3f).coerceAtMost(0.3f)
        scope.drawIntoCanvas { canvas ->
            val shadowPaint = Paint().apply {
                color = Color.Black.copy(alpha = shadowAlpha)
                this.asFrameworkPaint().maskFilter =
                    BlurMaskFilter(8f, BlurMaskFilter.Blur.NORMAL)
            }

            canvas.drawRect(
                left = photo.currentOffset.x - 8f,
                top = photo.currentOffset.y + photo.image.height - 3f,
                right = photo.currentOffset.x + photo.image.width + 8f,
                bottom = photo.currentOffset.y + photo.image.height + 10f,
                paint = shadowPaint
            )
        }
    }

    // Draw the photo with rotation and scaling
    scope.withTransform({
        translate(
            left = photo.currentOffset.x + photo.image.width * 0.5f,
            top = photo.currentOffset.y + photo.image.height * 0.5f
        )
        rotate(photo.rotation * photo.progress)
        scale(photo.scale, photo.scale)
        translate(
            left = -photo.image.width * 0.5f,
            top = -photo.image.height * 0.5f
        )
    }) {
        drawImage(
            image = photo.image,
            topLeft = Offset.Zero,
            alpha = photo.progress.coerceIn(0f, 1f)
        )
    }
}

private fun createFallingSequence(imageResources: List<Int>): MutableList<fallingPics> {
    val context = LocalContext.current
    val photos = mutableListOf<fallingPics>()
    val random = Random.Default

    // Convert resources to bitmaps
    val imageBitmaps = imageResources.map { resId ->
        ImageBitmap.imageResource(context.resources, resId)
    }

    val containerWidth = 360f // Approximate width
    var currentStackHeight = 0f
    val baseY = 600f // Base stacking position

    imageBitmaps.forEachIndexed { index, image ->
        val isLastPhoto = index == imageBitmaps.lastIndex

        // Calculate target position for stacking
        val targetX = if (isLastPhoto) {
            // Center the last photo
            containerWidth / 2f - image.width / 2f
        } else {
            // Random positions for other photos, avoiding edges
            random.nextFloat() * (containerWidth - image.width - 40) + 20
        }

        val targetY = if (isLastPhoto) {
            // Place last photo prominently, above the stack
            baseY - 100f
        } else {
            // Stack with slight offsets
            baseY - currentStackHeight
        }

        // Starting position (above the screen)
        val startX = targetX + random.nextFloat() * 100f - 50f

        val photo = fallingPics(
            image = image,
            currentOffset = Offset(startX, -image.height.toFloat()),
            targetOffset = Offset(targetX, targetY),
            rotation = random.nextFloat() * 10f - 5f,
            scale = if (isLastPhoto) 1.1f else 0.8f + random.nextFloat() * 0.3f,
            isLastPhoto = isLastPhoto
        )

        photos.add(photo)

        // Increase stack height for next photo
        if (!isLastPhoto) {
            currentStackHeight += 8f
        }
    }

    return photos
}

private fun calculateFallingPosition(
    start: Offset,
    target: Offset,
    progress: Float,
    isLast: Boolean
): Offset {
    val baseX = start.x + (target.x - start.x) * progress
    val baseY = start.y + (target.y - start.y) * progress

    // Add horizontal wobble during fall
    val wobble = if (!isLast) {
        sin(progress * Math.PI * 3) * 8f
    } else {
        // Less wobble for the last photo
        sin(progress * Math.PI * 2) * 4f
    }

    return Offset(baseX + wobble.toFloat(), baseY)
}

private suspend fun animateFallingPhotos(
    photos: MutableList<fallingPics>,
    onComplete: () -> Unit
) {
    photos.forEachIndexed { index, photo ->
        // Stagger the start of each photo
        delay(300L * index)

        // Animate this individual photo
        val startTime = System.currentTimeMillis()
        val duration = if (photo.isLastPhoto) 2000L else 1200L

        while (photo.progress < 1f) {
            val elapsed = System.currentTimeMillis() - startTime
            photo.progress = (elapsed.toFloat() / duration).coerceIn(0f, 1f)

            // Apply easing with slight bounce at the end
            val easedProgress = when {
                photo.isLastPhoto -> FastOutSlowInEasing.transform(photo.progress)
                else -> LinearEasing.transform(photo.progress)
            }

            // Calculate current position with wobble effect
            photo.currentOffset = calculateFallingPosition(
                start = Offset(photo.currentOffset.x, -photo.image.height.toFloat()),
                target = photo.targetOffset,
                progress = easedProgress,
                isLast = photo.isLastPhoto
            )

            // Add rotation during fall
            if (!photo.isLastPhoto) {
                photo.rotation = (easedProgress * 8f) * (if (index % 2 == 0) 1f else -1f)
            }

            delay(16L) // ~60fps
        }

        // Special effect for the last photo
        if (photo.isLastPhoto) {
            // Add a final settle effect
            repeat(10) { i ->
                photo.rotation = photo.rotation * 0.9f
                delay(50L)
            }
        }
    }

    onComplete()
}