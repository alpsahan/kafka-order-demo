# Kafka Order Demo

This project is a simple event-driven architecture demo built with Spring Boot, Apache Kafka, and PostgreSQL.

It consists of two separate Spring Boot services:

- **order-producer-service** → exposes a REST API and publishes order events to Kafka
- **order-consumer-service** → consumes order events from Kafka and stores them in PostgreSQL

---

## 🚀 Technologies

- Java
- Spring Boot
- Spring Web
- Spring for Apache Kafka
- Spring Data JPA
- PostgreSQL
- Lombok

---

## 🧩 Architecture

### Producer Service
The producer service receives order requests through a REST endpoint and publishes an `OrderCreatedEvent` message to Kafka.

### Consumer Service
The consumer service listens to the Kafka topic, consumes the incoming order event, and persists it into the database.

---

## 📡 Flow

1. A client sends a `POST` request to the producer service
2. Producer service creates an order event
3. The event is published to Kafka
4. Consumer service listens to the topic
5. Consumer service saves the event into PostgreSQL

---

## 📂 Project Structure

kafka-order-demo

 ┣ order-producer-service 
 
 ┗ order-consumer-service


📮 Producer Endpoint


Create Order
POST /api/orders

Example request body:
{
  "orderId": "ORD-1001",
  "productName": "Keyboard",
  "quantity": 2,
  "price": 1500
}

Example response:Order event sent successfully


🗄️ Database


Consumed events are stored in the event_log table under the PostgreSQL schema:order_event


🧪 How to Run


1. Start Kafka 

Run Kafka locally on:
localhost:9092

2. Configure PostgreSQL

Make sure PostgreSQL is running and the required schema exists:
CREATE SCHEMA order_event;

3. Run services

Start the services in this order:
order-consumer-service
order-producer-service

4. Send a request

Send a POST request to:http://localhost:8081/api/orders
with the example JSON body above.


✅ Result


When a request is sent:

producer publishes the event to Kafka

consumer receives the event

event is persisted into PostgreSQL
