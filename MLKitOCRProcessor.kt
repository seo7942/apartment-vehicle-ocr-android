class MLKitOCRProcessor {

    private val recognizer = TextRecognition.getClient(
        KoreanTextRecognizerOptions.Builder().build()
    )

    fun process(
        imageProxy: ImageProxy,
        onResult: (List<String>, Float) -> Unit
    ) {
        val mediaImage = imageProxy.image ?: return
        val image = InputImage.fromMediaImage(
            mediaImage,
            imageProxy.imageInfo.rotationDegrees
        )

        recognizer.process(image)
            .addOnSuccessListener { visionText ->
                val texts = visionText.textBlocks
                    .flatMap { it.lines }
                    .map { it.text }

                onResult(texts, 0.9f)
            }
            .addOnCompleteListener {
                imageProxy.close()
            }
    }
}
