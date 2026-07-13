import random


class VehicleGenerator:

    letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"

    @staticmethod
    def generate():

        state = "TN"

        district = random.randint(1, 99)

        series = random.choice(VehicleGenerator.letters)

        series += random.choice(VehicleGenerator.letters)

        number = random.randint(1000, 9999)

        return f"{state}{district:02d}{series}{number}"