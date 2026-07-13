from detector.demo_detector import DemoDetector
from client.veeis_client import VeeisClient
import time

detector = DemoDetector()
client = VeeisClient()

last_plate = None

print("========== VEEIS Vision Engine ==========")

while True:

    event = detector.detect()

    if event is None:
        time.sleep(1)
        continue

    if event.vehicleNumber == last_plate:
        time.sleep(1)
        continue

    last_plate = event.vehicleNumber

    print(f"\nDetected : {event.vehicleNumber}")

    response = client.send_detection(event)

    print(response)

    time.sleep(2)