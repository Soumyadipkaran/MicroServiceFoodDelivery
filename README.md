#  Microservice Food Delivery Application

This is a **Microservice-based Food Delivery Application** built using **Spring Boot**.  
The project follows a real-world microservices architecture with multiple independent services communicating via **Eureka Service Discovery**.

---

##  Microservices in the Project

- **Eureka Server** – Service discovery for all microservices  
- **API Gateway** – Working On it
- **User Service** – Manages users  
- **Restaurant Service** – Manages restaurants  
- **Food-Catalogue Service** – Manages food items and fetches restaurant details  
- **Order Service** – Creates and manages orders (uses MongoDB for orders)  

---

##  How the System Works

1. All services register themselves with **Eureka Server**.  
2. Requests like:
   - `/api/v1/user/**`
   - `/api/v1/restaurant/**`
   - `/api/v1/foodCatalogue/**`
   - `/api/v1/order/**`  
   -Working on API GATEWAY for single entry point  
4. Services communicate with each other using **RestTemplate** and service names via Eureka:
   - Order Service → calls User Service  
   - Food-Catalogue Service → calls Restaurant Service  
---


##  Future Plans

-  Implement **Authentication & Role-Based Access Control (OAuth2 / JWT)**  
-  Integrate **Payment Gateway**  
-  Add **Security, Logging, and Filters** at API Gateway  
-  Add **Resilience and Fault Tolerance** (Circuit Breaker, etc.)  

---

##  Tech Stack

- Java, Spring Boot  
- Spring Cloud (Eureka, Gateway)  
- Spring Data JPA & MongoDB  
- REST APIs  
- Lombok  

