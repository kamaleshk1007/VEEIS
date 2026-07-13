class YOLODetector(Detector):

    def detect(self):

        frame = webcam.read()

        plate = ocr.read(frame)

        if plate is None:
            return None

        return DetectionEvent(...)