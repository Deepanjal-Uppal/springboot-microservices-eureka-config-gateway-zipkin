# springboot-microservices-eureka-config-gateway-zipkin

This project demonstrates a complete **Microservices Architecture** built using **Spring Boot 3** and **Spring Cloud**.

It includes service discovery, centralized configuration, API Gateway, inter-service communication, and distributed tracing.

---

## 🧠 Architecture Overview

This system consists of the following components:

* **Service Registry (Eureka Server)**
* **Config Server (Centralized Configuration)**
* **API Gateway (Routing & Entry Point)**
* **Department Service**
* **Employee Service**
* **Distributed Tracing (Zipkin)**

---

## ⚙️ Tech Stack

* Java 17
* Spring Boot 3
* Spring Cloud
* Eureka Server
* Spring Cloud Gateway
* Spring Config Server
* WebClient (Reactive)
* HTTP Exchange (Spring 6)
* Zipkin (Distributed Tracing)
* Maven

---

## 🔁 Microservices Flow

1. All services register with **Eureka Server**
2. Configurations are fetched from **Config Server**
3. API Gateway routes incoming requests to respective services
4. Department Service communicates with Employee Service using **HTTP Exchange**
5. All requests are traced using **Zipkin**

---

## 🏗️ Services & Ports

| Service            | Port |
| ------------------ | ---- |
| Config Server      | 8088 |
| Eureka Server      | 8761 |
| API Gateway        | 8060 |
| Department Service | 8081 |
| Employee Service   | 8082 |
| Zipkin             | 9411 |

---

## 🚀 How to Run

### 1. Start Zipkin (Docker)

```bash
docker run -d -p 9411:9411 openzipkin/zipkin
```

---

### 2. Run Services in Order

1. Config Server
2. Eureka Server
3. Department Service
4. Employee Service
5. API Gateway

---

### 3. Access Services via API Gateway

#### Get Departments

```
GET http://localhost:8060/department
```

#### Get Employees

```
GET http://localhost:8060/employee
```

#### Get Departments with Employees

```
GET http://localhost:8060/department/with-employees
```

---

## 🔗 Key Features

* ✅ Service Discovery using Eureka
* ✅ Centralized Configuration using Config Server
* ✅ API Gateway Routing
* ✅ Load Balancing via Service Registry
* ✅ Inter-service Communication using HTTP Exchange
* ✅ Distributed Tracing using Zipkin

---

## ⚠️ Note

* Currently uses **in-memory data storage**
* Can be extended with MySQL/PostgreSQL for production use

---

## 📈 Future Enhancements

* Add Database (JPA + MySQL)
* Implement Spring Security (JWT Authentication)
* Dockerize all services
* Deploy using Kubernetes

---

## 👨‍💻 Author

**Deepanjal Uppal**

---

## ⭐ If you found this useful

Give it a ⭐ on GitHub and share!

