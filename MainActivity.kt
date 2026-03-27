package com.platecheck.ui

import android.os.Bundle
import android.os.Vibrator
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.view.PreviewView
import com.platecheck.R
import com.platecheck.camera.CameraXManager
import com.platecheck.core.CoreEngineBridge
import com.platecheck.core.CoreEngineProvider
import com.platecheck.ocr.MLKitOCRProcessor
import com.platecheck.ocr.OCRResultAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var previewView: PreviewView
    private lateinit var roiOverlay: ROICameraOverlay
    private lateinit var resultOverlay: ResultOverlayView

    private lateinit var cameraManager: CameraXManager
    private lateinit var ocrProcessor: MLKitOCRProcessor
    private lateinit var ocrAdapter: OCRResultAdapter
    private lateinit var coreBridge: CoreEngineBridge

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // View 연결
        previewView = findViewById(R.id.previewView)
        roiOverlay = findViewById(R.id.roiOverlay)
        resultOverlay = findViewById(R.id.resultOverlay)

        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator

        // OCR + Core 초기화
        ocrProcessor = MLKitOCRProcessor()
        ocrAdapter = OCRResultAdapter()

        coreBridge = CoreEngineBridge(
            engine = CoreEngineProvider.engine,
            roiOverlay = roiOverlay,
            resultOverlay = resultOverlay,
            vibrator = vibrator
        )

        // 카메라 시작
        cameraManager = CameraXManager(
            context = this,
            lifecycleOwner = this,
            previewView = previewView
        ) { imageProxy ->

            ocrProcessor.process(imageProxy) { rawTexts, _ ->
                val texts = ocrAdapter.adapt(rawTexts)
                coreBridge.onOCRResult(texts)
            }
        }

        cameraManager.startCamera()
    }
}
