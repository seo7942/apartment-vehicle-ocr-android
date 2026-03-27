import csv
from collections import defaultdict
from typing import Dict, List
from core_engine.utils import extract_last4


class CSVResidentImporter:
    def load(self, csv_path: str) -> Dict[str, List[str]]:
        """
        CSV 파일을 읽어 CoreEngine용 resident_db 생성
        반환 형식:
        {
          "1234": ["101-1203"],
          "5678": ["102-903", "103-1101"]
        }
        """
        resident_db = defaultdict(list)

        with open(csv_path, newline='', encoding="utf-8") as f:
            reader = csv.DictReader(f)

            for row in reader:
                dong = row.get("dong", "").strip()
                ho = row.get("ho", "").strip()
                plate = row.get("plate", "").strip()

                if not (dong and ho and plate):
                    continue

                last4 = extract_last4(plate)
                if not last4:
                    continue

                unit = f"{dong}-{ho}"
                resident_db[last4].append(unit)

        return dict(resident_db)
