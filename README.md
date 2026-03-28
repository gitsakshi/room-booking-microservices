# 🏨 Room Booking Microservices System

## 🚀 Tech Stack

* Java (Spring Boot)
* Microservices Architecture
* Docker & Docker Compose
* MySQL
* Apache Kafka

---

## 📌 Features

* Create room bookings
* Prevent overlapping bookings
* Check room availability
* Cancel bookings
* Event-driven communication using Kafka

---

## 🏗️ Architecture

* room-service → manages rooms
* booking-service → manages bookings
* Kafka → event streaming
* MySQL → database

---

## ▶️ How to Run

```bash
docker-compose up --build -d
```

---

## 🧠 What I Learned

* Designing microservices architecture
* Inter-service communication using REST
* Docker networking (service-to-service communication)
* Handling concurrency (booking conflicts)
* Event-driven architecture using Kafka

