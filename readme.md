Event Notification System 

📖 Overview

The Event Notification System is an asynchronous Spring Boot application that accepts notification events (EMAIL, SMS, PUSH), processes them using dedicated worker queues, and triggers callback URLs notifying the client of event success or failure.

This project demonstrates:

✔ Multi-queue architecture
✔ FIFO processing within each queue
✔ Random failure simulation
✔ Asynchronous worker execution
✔ Callback delivery mechanism
✔ Graceful shutdown handling
✔ Docker deployment
✔ Unit test coverage

🔥 Features
✔ Supported Event Types

EMAIL

SMS

PUSH

Each event type:

✔ Has its own queue
✔ Has a worker thread
✔ Maintains FIFO ordering
✔ Has simulated delays:

Event Type	Delay
EMAIL	5 sec
SMS	3 sec
PUSH	2 sec
✔ Callback System

After each event is processed, a callback is triggered to the provided callbackUrl.

Callback payload includes:

eventId

eventType

status

errorMessage

processedAt

✔ Failure Simulation

10% random event failures added to model real-world reliability challenges.

✔ Graceful Shutdown

The system supports:

Stop accepting new events

Continue processing in-flight events

Shutdown cleanly after queues are drained

Trigger using:

POST /api/events/shutdown-accepting

🏗 Architecture Diagram

                      ┌────────────────────────────┐
                      │      API Controller         │
                      │      (/api/events)          │
                      └──────────────┬──────────────┘
                                     │ validates
                                     │
                       ┌─────────────▼───────────────┐
                       │       Event Service          │
                       │  - validate payload          │
                       │  - assign queue              │
                       └─────────────┬───────────────┘
                                     │ dispatch
                                     │
      ┌──────────────────────────────┼──────────────────────────────┐
      │                              │                              │
┌─────▼───────┐               ┌──────▼───────┐              ┌──────▼───────┐
│ EMAIL Queue │               │ SMS Queue    │              │ PUSH Queue   │
└─────▲───────┘               └──────▲───────┘              └──────▲───────┘
│                              │                              │
┌─────┴───────┐               ┌──────┴───────┐              ┌──────┴───────┐
│ EMAIL Worker│               │ SMS Worker    │              │ PUSH Worker   │
│ FIFO Thread │               │ FIFO Thread   │              │ FIFO Thread   │
└─────┬───────┘               └──────┬───────┘              └──────┬───────┘
│                              │                              │
│                              │                              │
┌─────▼──────────────────────────────────────────────────────────────▼──────┐
│                          Callback Service                                   │
└─────────────────────────────────────────────────────────────────────────────┘

                       ┌───────────────────────────┐
                       │ Client Callback API        │
                       │ (/callback implemented)    │
                       └────────────────────────────┘

🛠 Tech Stack

✔ Java 17
✔ Spring Boot (v4.x)
✔ Maven
✔ Docker & Docker Compose
✔ JUnit + Mockito

📂 Project Structure

src/main/java/com/example/eventsystem/
├── controller
├── service
├── processor
├── queue
├── dto
├── model
└── EventSystemApplication.java

🚀 Running the Application Using Docker

In project root:

docker compose up --build

App starts at:

👉 http://localhost:8080

🧪 Testing Using Postman / Curl
1️⃣ Submit EMAIL Event

POST → http://localhost:8080/api/events

{
"eventType": "EMAIL",
"payload": {
"recipient": "user@example.com",
"message": "Hello"
},
"callbackUrl": "http://localhost:8080/callback"
}

2️⃣ Submit SMS Event
{
"eventType": "SMS",
"payload": {
"phoneNumber": "+911234567890",
"message": "OTP 1111"
},
"callbackUrl": "http://localhost:8080/callback"
}

3️⃣ Submit PUSH Event
{
"eventType": "PUSH",
"payload": {
"deviceId": "abc-123",
"message": "Order shipped"
},
"callbackUrl": "http://localhost:8080/callback"
}


✔ Expected: 202 Accepted

📩 Callback Receiver

Ensure this endpoint exists:

POST /callback

Logs appear in console:

Callback received from processor --> {...}

🔁 FIFO Behavior Test

Submit 5–10 EMAIL events quickly.
Check logs for order correctness.

⚠ Failure Simulation Test

Send 20 events.
Observe logs showing occasional:

status: FAILED
errorMessage: Simulated processing failure

🛑 Graceful Shutdown Testing
Step 1 – Stop Accepting Requests
POST http://localhost:8080/api/events/shutdown-accepting


Expected:

System will not accept new events.

Step 2 – Send New Event

Expected:

503 Service Unavailable
Not accepting new events.

Step 3 – Stop Docker Container

✔ Observe remaining events getting processed before shutdown.

🔍 Unit Testing Execution

Run:

mvn test


Expected output:

BUILD SUCCESS
Tests run: 6, Failures: 0


✔ Confirms service logic
✔ Confirms controller behavior
✔ Confirms system boots without bean issues

📌 Postman Collection Included

Create Event — EMAIL

Create Event — SMS

Create Event — PUSH

Invalid type check

Missing payload validation

FIFO batch tests

Shutdown test

Callback test