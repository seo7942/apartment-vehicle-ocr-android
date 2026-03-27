from core_engine.models import ScanResult
from core_engine.matcher import PlateMatcher
from core_engine.stabilizer import PlateStabilizer
from core_engine.utils import extract_last4


class CoreEngine:
    def __init__(self, resident_db: dict):
        self.matcher = PlateMatcher(resident_db)
        self.stabilizer = PlateStabilizer(required_hits=2)

    def process_ocr_text(self, ocr_text: str) -> ScanResult:
        last4 = extract_last4(ocr_text)

        if not last4:
            return ScanResult(
                status="UNREADABLE",
                plate_last4=None,
                matched_units=[],
                confidence=0.0
            )

        stable = self.stabilizer.push(last4)

        if not stable:
            return ScanResult(
                status="UNREADABLE",
                plate_last4=last4,
                matched_units=[],
                confidence=0.5
            )

        status, units = self.matcher.match(last4)
        self.stabilizer.reset()

        confidence = 0.95 if status == "MATCH" else 0.8

        return ScanResult(
            status=status,
            plate_last4=last4,
            matched_units=units,
            confidence=confidence
        )
