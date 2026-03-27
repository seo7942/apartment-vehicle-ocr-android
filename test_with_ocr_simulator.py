from core_engine.ocr_simulator import OCRSimulator
from core_engine.core_engine import CoreEngine
from core_engine.csv_importer import CSVResidentImporter

# DB 로드
importer = CSVResidentImporter()
resident_db = importer.load("data/resident_db_sample.csv")

engine = CoreEngine(resident_db)
ocr = OCRSimulator()

# OCR → CoreEngine 파이프라인 테스트
for _ in range(10):
    ocr_result = ocr.read()

    for text in ocr_result.texts:
        result = engine.process_ocr_text(text)
        print(f"OCR: {text} → {result}")
