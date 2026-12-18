package com.example.coloredballsk

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.view.MotionEvent
import android.view.View
import android.widget.Toast
import kotlin.math.sqrt
import kotlin.random.Random

class GameView(ctx: Context) : View(ctx) {

    private var h = 1000
    private var w = 1000
    private val paint = Paint().apply { isAntiAlias = true }

    private val colors = arrayOf(
        Color.RED, Color.BLUE, Color.YELLOW, Color.MAGENTA,
        Color.CYAN, Color.rgb(255, 165, 0), Color.rgb(128, 0, 128)
    )

    data class Circle(
        var x: Float,
        var y: Float,
        val radius: Float,
        val color: Int
    ) {
        fun contains(px: Float, py: Float): Boolean {
            val dx = px - x
            val dy = py - y
            return dx * dx + dy * dy <= radius * radius
        }
    }

    private val circles = mutableListOf<Circle>()

    private val pocketRect = RectF()
    private var pocketColor: Int = Color.GRAY

    private var draggingCircle: Circle? = null
    private var dragOffsetX = 0f
    private var dragOffsetY = 0f

    private var initialized = false
    private var gameFinished = false

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        super.onLayout(changed, left, top, right, bottom)
        h = bottom - top
        w = right - left

        pocketRect.set(w / 2f - 100f, h - 250f, w / 2f + 100f, h - 50f)

        if (!initialized) {
            initialized = true
            generateCircles()
            updatePocketColor()
        }
    }

    private fun generateCircles() {
        val radius = 80f
        val minDistance = 2 * radius + 40f
        val topLimit = pocketRect.top - radius - 20f // не заходим в зону лузы
        var guard = 0

        while (circles.size < 7 && guard < 2000) {
            guard++
            val x = Random.nextFloat() * (w - 2 * radius) + radius
            val y = Random.nextFloat() * (topLimit - 2 * radius) + radius
            val color = colors[circles.size % colors.size]
            val candidate = Circle(x, y, radius, color)

            val overlaps = circles.any { circle ->
                val (cx, cy) = circle
                val dx = x - cx
                val dy = y - cy
                sqrt(dx * dx + dy * dy) < minDistance
            }
            if (!overlaps) circles.add(candidate)
        }
    }

    private fun updatePocketColor() {
        pocketColor = if (circles.isEmpty()) Color.GRAY else circles.random().color
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.WHITE)

        paint.style = Paint.Style.FILL
        paint.color = pocketColor
        canvas.drawRect(pocketRect, paint)
        paint.style = Paint.Style.STROKE
        paint.color = Color.BLACK
        paint.strokeWidth = 6f
        canvas.drawRect(pocketRect, paint)

        for (circle in circles) {
            val (cx, cy, r, color) = circle
            paint.style = Paint.Style.FILL
            paint.color = color
            canvas.drawCircle(cx, cy, r, paint)
            paint.style = Paint.Style.STROKE
            paint.color = Color.BLACK
            paint.strokeWidth = 3f
            canvas.drawCircle(cx, cy, r, paint)
        }

        if (gameFinished) {
            paint.style = Paint.Style.FILL
            paint.color = Color.BLACK
            paint.textSize = 64f
            paint.textAlign = Paint.Align.CENTER
            canvas.drawText("Игра окончена!", w / 2f, h / 2f, paint)
            paint.textAlign = Paint.Align.LEFT
        }
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        if (event == null) return super.onTouchEvent(event)

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                val circle = circles.lastOrNull { it.contains(event.x, event.y) }
                if (circle != null) {
                    draggingCircle = circle
                    dragOffsetX = circle.x - event.x
                    dragOffsetY = circle.y - event.y
                }
            }

            MotionEvent.ACTION_MOVE -> {
                draggingCircle?.let { circle ->
                    circle.x = (event.x + dragOffsetX).coerceIn(circle.radius, w - circle.radius)
                    circle.y = (event.y + dragOffsetY).coerceIn(circle.radius, h - circle.radius)
                    invalidate()
                }
            }

            MotionEvent.ACTION_UP -> {
                draggingCircle?.let { circle ->
                    if (pocketRect.contains(circle.x, circle.y) && circle.color == pocketColor) {
                        circles.remove(circle)
                        if (circles.isEmpty()) {
                            gameFinished = true
                            Toast.makeText(context, "Игра окончена: все шары собраны!", Toast.LENGTH_LONG).show()
                        } else {
                            updatePocketColor()
                        }
                    }
                    draggingCircle = null
                    invalidate()
                }
                performClick()
            }

            else -> {}
        }
        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }
}