from locust import HttpUser, task, between, SequentialTaskSet

class ParkingTestSequence(SequentialTaskSet):

    def on_start(self):
        self.ticket_id = None

    @task
    def park_vehicle(self):
        response = self.client.post(
            "/parking/park",
            json={"vehicleType": "CAR"},
            name="POST /parking/park"
        )

        if response.status_code == 200:
            data = response.json()
            self.ticket_id = data.get("parkingTicketId")
            print(f"✓ Parked: Ticket={self.ticket_id}, Spot={data.get('parkingSpotId')}")
        else:
            print(f"✗ Park failed: {response.status_code}")
            response.failure(f"Park failed")

    @task
    def get_fee(self):
        if not self.ticket_id:
            return

        response = self.client.get(
            "/parking/fee",
            json={"parkingTicket": self.ticket_id},
            name="GET /parking/fee"
        )

        if response.status_code == 200:
            data = response.json()
            print(f"✓ Fee: ${data.get('bill', 0):.2f}")
        else:
            print(f"✗ Fee check failed: {response.status_code}")
            response.failure(f"Fee check failed")

    @task
    def unpark_vehicle(self):
        if not self.ticket_id:
            return

        response = self.client.post(
            "/parking/un-park",
            json={"parkingTicket": self.ticket_id},
            name="POST /parking/un-park"
        )

        if response.status_code == 200:
            data = response.json()
            print(f"✓ Unparked: Bill=${data.get('bill', 0):.2f}, Exit={data.get('exitTime')}")
        else:
            print(f"✗ Unpark failed: {response.status_code}")
            response.failure(f"Unpark failed")

        self.ticket_id = None

class ParkingUser(HttpUser):
    tasks = [ParkingTestSequence]
    wait_time = between(1, 2)
    host = "http://localhost:8080"
