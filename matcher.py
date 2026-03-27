from typing import Dict, List


class PlateMatcher:
    def __init__(self, resident_db: Dict[str, List[str]]):
        self.resident_db = resident_db

    def match(self, last4: str):
        units = self.resident_db.get(last4, [])

        if not units:
            return "NO_MATCH", []

        if len(units) == 1:
            return "MATCH", units

        return "DUPLICATE", units
