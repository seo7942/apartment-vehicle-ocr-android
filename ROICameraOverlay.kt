package com.platecheck.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.view.View

class ROICameraOverlay(context: Context) : View(context) {

    private val paint = Paint().apply {
        color = 0x80FFFFFF.toInt() // 반투명 흰색
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }

    var roiRect: RectF? = null

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (roiRect == null) {
            val width = width * 0.8f
            val height = height * 0.18f

            val left = (this.width - width) / 2
            val top = (this.height - height) / 2

            roiRect = RectF(
                left,
                top,
                left + width,
                top + height
            )
        }

        roiRect?.let {
            canvas.drawRect(it, paint)
        }
    }

    fun setColor(color: Int) {
        paint.color = color
        invalidate()
    }
}
