from core_engine.csv_importer import CSVResidentImporter
from core_engine.core_engine import CoreEngine

importer = CSVResidentImporter()
resident_db = importer.load("data/resident_db_sample.csv")

engine = CoreEngine(resident_db)

samples = [
    "서울12가1234",
    "서울12가1234",
    "부산34나5678",
    "부산34나5678",
    "없는차량9999"
]

for text in samples:
    result = engine.process_ocr_text(text)
    print(result)
