from dataclasses import dataclass

@dataclass
class DetectionEvent:

    cameraCode: str

    vehicleNumber: str

    capturedAt: str