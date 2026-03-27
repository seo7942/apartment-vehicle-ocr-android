import random
from core_engine.ocr_interface import OCRResult


class OCRSimulator:
    """
    실제 OCR 없이 테스트하기 위한 가짜 OCR
    """

    SAMPLE_OUTPUTS = [
        ["서울12가1234"],
        ["서울 12 가 1234", "12가1234"],
        ["12가1234"],
        ["가1234"],
        ["인식실패"],
        ["부산34나5678"],
        ["부산 34 나 5678", "34나5678"]
    ]

    def read(self) -> OCRResult:
        texts = random.choice(self.SAMPLE_OUTPUTS)
        confidence = round(random.uniform(0.6, 0.95), 2)

        return OCRResult(
            texts=texts,
            confidence=confidence
        )
