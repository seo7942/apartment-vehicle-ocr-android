package com.platecheck.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.view.View

class ResultOverlayView(context: Context) : View(context) {

    private val paint = Paint().apply {
        textSize = 80f
        isAntiAlias = true
        textAlign = Paint.Align.CENTER
    }

    private var message: String = ""
    private var color: Int = 0x00000000

    fun showResult(text: String, color: Int) {
        this.message = text
        this.color = color
        paint.color = color
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (message.isNotEmpty()) {
            canvas.drawText(
                message,
                width / 2f,
                height * 0.85f,
                paint
            )
        }
    }
}
