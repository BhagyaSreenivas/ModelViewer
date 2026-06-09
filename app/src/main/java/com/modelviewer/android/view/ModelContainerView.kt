package com.modelviewer.android.view

import android.annotation.SuppressLint
import android.content.Context
import android.util.AttributeSet
import android.widget.FrameLayout
import android.view.LayoutInflater
import android.view.MotionEvent
import com.modelviewer.android.databinding.ViewModelContainerBinding
import kotlin.math.sqrt

class ModelContainerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    var isInteractionMode = false

    private val binding = ViewModelContainerBinding.inflate(
        LayoutInflater.from(context), this, true
    )

    val modelName get() = binding.tvModelName
    val sceneView      get() = binding.sceneView
    val header         get() = binding.header
    val closeButton    get() = binding.btnClose
    val interactButton get() = binding.btnInteract

    //Drag state
    private var dragLastRawX = 0f
    private var dragLastRawY = 0f
    private var isDragging = false

    //Pinch-resize state
    private var pinchInitialDistance = 0f
    private var isPinching = false
    private var pinchInitialScaleX = 1f
    private var pinchInitialScaleY = 1f
    override fun onInterceptTouchEvent(event: MotionEvent): Boolean {
        if (isTouchInsideHeader(event)) {
            return false
        }

        return !isInteractionMode
    }

    private fun isTouchInsideHeader(
        event: MotionEvent
    ): Boolean {

        val location = IntArray(2)
        header.getLocationOnScreen(location)

        val left = location[0]
        val top = location[1]
        val right = left + header.width
        val bottom = top + header.height

        return event.rawX >= left &&
                event.rawX <= right &&
                event.rawY >= top &&
                event.rawY <= bottom
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        return when (event.actionMasked) {

            MotionEvent.ACTION_DOWN -> {
                dragLastRawX = event.rawX
                dragLastRawY = event.rawY
                isDragging = true
                isPinching = false
                true
            }

            MotionEvent.ACTION_POINTER_DOWN -> {
                if (event.pointerCount == 2) {
                    isDragging = false
                    isPinching = true
                    pinchInitialDistance = fingersDistance(event)
                    pinchInitialScaleX = scaleX
                    pinchInitialScaleY = scaleY
                }
                true
            }

            MotionEvent.ACTION_MOVE -> {
                when {
                    isPinching && event.pointerCount >= 2 -> handlePinchResize(event)
                    isDragging && event.pointerCount == 1 -> handleDrag(event)
                }
                true
            }

            MotionEvent.ACTION_POINTER_UP -> {
                isPinching = false
                isDragging = false
                pinchInitialDistance = 0f
                true
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                isDragging = false
                isPinching = false
                true
            }

            else -> false
        }
    }

    //Gesture handlers
    private fun handleDrag(event: MotionEvent) {
        if (isPinching) return

        val dx = event.rawX - dragLastRawX
        val dy = event.rawY - dragLastRawY

        x += dx
        y += dy

        dragLastRawX = event.rawX
        dragLastRawY = event.rawY
    }

    private fun handlePinchResize(event: MotionEvent) {
        if (pinchInitialDistance <= 0f) return

        val scale = fingersDistance(event) / pinchInitialDistance
        val newScale = (pinchInitialScaleX * scale)
            .coerceIn(0.5f, 2.5f)

        if (kotlin.math.abs(newScale - scaleX) > 0.01f) {
            scaleX = newScale
            scaleY = newScale
        }
    }

    private fun fingersDistance(event: MotionEvent): Float {
        val dx = event.getX(0) - event.getX(1)
        val dy = event.getY(0) - event.getY(1)
        return sqrt(dx * dx + dy * dy)
    }
}