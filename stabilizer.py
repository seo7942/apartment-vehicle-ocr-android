class PlateStabilizer:
    def __init__(self, required_hits: int = 2):
        self.required_hits = required_hits
        self.buffer = []

    def push(self, last4: str) -> bool:
        self.buffer.append(last4)

        if len(self.buffer) < self.required_hits:
            return False

        recent = self.buffer[-self.required_hits:]
        return all(x == recent[0] for x in recent)

    def reset(self):
        self.buffer.clear()
