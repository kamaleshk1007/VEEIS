import requests
from dataclasses import asdict

from config import BACKEND_URL
from model.detection_event import DetectionEvent


class VeeisClient:

    def send_detection(self, event: DetectionEvent):

        try:

            response = requests.post(

                BACKEND_URL,

                json=asdict(event),

                timeout=5

            )

            return response.json()

        except requests.exceptions.ConnectionError:

            print("Unable to connect to VEEIS Backend.")

        except requests.exceptions.Timeout:

            print("Connection Timeout.")

        except Exception as ex:

            print(ex)