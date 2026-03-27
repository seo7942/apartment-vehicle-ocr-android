from dataclasses import dataclass
from typing import List


@dataclass
class OCRResult:
    texts: List[str]     # OCR이 인식한 문자열 후보들
    confidence: float    # OCR 전체 신뢰도 (0.0 ~ 1.0)
