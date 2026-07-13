from datetime import datetime

from client.veeis_client import VeeisClient
from config import ENTRY_CAMERA, EXIT_CAMERA
from model.detection_event import DetectionEvent
from utils.vehicle_generator import VehicleGenerator


client = VeeisClient()


def send(camera, vehicle):

    event = DetectionEvent(

        cameraCode=camera,

        vehicleNumber=vehicle,

        capturedAt=datetime.now().isoformat(timespec="seconds")

    )

    response = client.send_detection(event)

    print("\n========== BACKEND RESPONSE ==========")

    for key, value in response.items():

        print(f"{key} : {value}")

    print("======================================\n")


while True:

    print("========== VEEIS DEMO ==========")

    print("1. Vehicle Entry")

    print("2. Vehicle Exit")

    print("3. Random Vehicle Entry")

    print("4. Random Vehicle Exit")

    print("5. Exit")

    option = input("\nChoose : ")

    if option == "1":

        vehicle = input("Vehicle Number : ").upper()

        send(ENTRY_CAMERA, vehicle)

    elif option == "2":

        vehicle = input("Vehicle Number : ").upper()

        send(EXIT_CAMERA, vehicle)

    elif option == "3":

        vehicle = VehicleGenerator.generate()

        print("Generated :", vehicle)

        send(ENTRY_CAMERA, vehicle)

    elif option == "4":

        vehicle = VehicleGenerator.generate()

        print("Generated :", vehicle)

        send(EXIT_CAMERA, vehicle)

    elif option == "5":

        break

    else:

        print("Invalid Choice")