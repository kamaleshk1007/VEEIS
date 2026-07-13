import requests
from dataclasses import asdict

from config import BACKEND_URL


class VeeisClient:

    def send_detection(self, event):

        response = requests.post(

            BACKEND_URL,

            json=asdict(event),

            timeout=5

        )

        return response.json()