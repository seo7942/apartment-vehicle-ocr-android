from dataclasses import dataclass
from typing import List, Optional


@dataclass
class ScanResult:
    status: str  # MATCH | DUPLICATE | NO_MATCH | UNREADABLE
    plate_last4: Optional[str]
    matched_units: List[str]
    confidence: float
