# 🎯 Microservices Quiz Application

A **Spring Boot Microservices** project designed to manage quizzes, questions, and results with centralized routing and service discovery.  
Built to demonstrate clean backend architecture, modular design, and RESTful communication between independent services.

---

## 🧩 Architecture Overview

The application follows a **Microservices Architecture**:

| Service | Description |
|----------|--------------|
| **Service Registry (Eureka Server)** | Registers and discovers all microservices dynamically. |
| **API Gateway** | Central entry point for routing all client requests. |
| **Quiz Service** | Manages quizzes — create, fetch, and map questions to quizzes. |
| **Question Service** | Handles all question-related operations (CRUD, filtering by category, etc.). |

---

## ⚙️ Tech Stack

- **Language:** Java 17+
- **Frameworks:** Spring Boot, Spring Cloud (Eureka, Gateway)
- **Database:** Oracle SQL (JPA/Hibernate)
- **Build Tool:** Maven
- **Version Control:** Git & GitHub
- **Testing Tool:** Postman

---

## 🚀 How to Run

1. **Clone the Repository**
   ```bash
   git clone https://github.com/<your-username>/microservices_quizapp.git
   cd microservices_quizapp
