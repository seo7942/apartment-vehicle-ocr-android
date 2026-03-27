import re
from typing import Optional


def extract_last4(text: str) -> Optional[str]:
    matches = re.findall(r"\b\d{4}\b", text)
    return matches[-1] if matches else None
