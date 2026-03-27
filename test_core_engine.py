from core_engine.core_engine import CoreEngine

resident_db = {
    "1234": ["101-1203"],
    "5678": ["102-903", "103-1101"]
}

engine = CoreEngine(resident_db)

samples = [
    "서울12가1234",
    "서울12가1234",
    "부산34나5678",
    "부산34나5678"
]

for text in samples:
    result = engine.process_ocr_text(text)
    print(result)
