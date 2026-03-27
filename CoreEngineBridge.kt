package com.platecheck.core

import android.os.VibrationEffect
import android.os.Vibrator
import com.platecheck.ui.ROICameraOverlay
import com.platecheck.ui.ResultOverlayView

class CoreEngineBridge(
    private val engine: CoreEngine,
    private val roiOverlay: ROICameraOverlay,
    private val resultOverlay: ResultOverlayView,
    private val vibrator: Vibrator
) {

    fun onOCRResult(texts: List<String>) {
        for (text in texts) {
            val result = engine.processOCRText(text)

            when (result.status) {
                "MATCH" -> {
                    roiOverlay.setColor(0xFF00FF00.toInt()) // 초록
                    resultOverlay.showResult("입주민", 0xFF00FF00.toInt())
                    vibrate()
                    return
                }

                "DUPLICATE" -> {
                    roiOverlay.setColor(0xFFFFFF00.toInt()) // 노랑
                    resultOverlay.showResult("중복 차량", 0xFFFFFF00.toInt())
                    vibrate()
                    return
                }

                "NO_MATCH" -> {
                    roiOverlay.setColor(0xFFFF0000.toInt()) // 빨강
                    resultOverlay.showResult("외부 차량", 0xFFFF0000.toInt())
                    vibrate()
                    return
                }
            }
        }
    }

    private fun vibrate() {
        vibrator.vibrate(
            VibrationEffect.createOneShot(120, VibrationEffect.DEFAULT_AMPLITUDE)
        )
    }
}
