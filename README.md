# Apartment Vehicle OCR Android

아파트/오피스텔 경비 업무를 위한 **실시간 차량 번호판 인식 보조 앱**입니다.  
Android 카메라 프리뷰에서 ROI(인식 영역)를 기준으로 번호판 텍스트를 읽고, Python Core Engine에서 번호판 뒤 4자리를 안정화·매칭하여 **입주민 / 중복 차량 / 외부 차량** 여부를 즉시 판정합니다. :contentReference[oaicite:1]{index=1}

---

## 프로젝트 한 줄 소개

**CameraX + ML Kit OCR + Python Core Engine 브릿지**를 이용해  
실시간 번호판 인식 → last4 추출 → resident DB 매칭 → 상태 판정 → 색상/진동/UI 피드백까지 연결한 Android 기반 차량 인식 보조 앱입니다. :contentReference[oaicite:2]{index=2}

---

## 프로젝트 목적

이 프로젝트의 목표는 단순 OCR 데모가 아니라,  
경비원이나 시설관리자가 순찰 중 한 손으로 바로 사용할 수 있는 **실사용형 차량 판독 보조 도구**를 만드는 것입니다.

핵심은 다음과 같습니다.

- 카메라 화면에서 즉시 번호판 판독
- 입주민 차량 여부를 빠르게 확인
- 중복 차량 / 외부 차량 구분
- 큰 UI 피드백과 진동으로 현장 사용성 확보
- 오프라인 동작 가능 구조 지향 :contentReference[oaicite:3]{index=3}

---

## 전체 구조

```text
Android CameraX Preview
        ↓
ROI Overlay
        ↓
ML Kit OCR
        ↓
OCRResultAdapter
        ↓
Python Core Engine Bridge
        ↓
Plate Last4 Extraction
        ↓
Plate Stabilizer
        ↓
Resident DB Matching
        ↓
MATCH / DUPLICATE / NO_MATCH 판정
        ↓
Overlay UI + Vibration Feedback