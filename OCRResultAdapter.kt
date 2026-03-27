package com.platecheck.ocr

class OCRResultAdapter {

    /**
     * ML Kit OCR 결과 텍스트들을
     * CoreEngine에 넘길 문자열 리스트로 정리
     */
    fun adapt(rawTexts: List<String>): List<String> {
        return rawTexts
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()
    }
}
