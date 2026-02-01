# Fitness Microservices Project

Welcome to the **Fitness Microservices Project**. This is a robust, scalable backend system designed for a fitness application, built using **Java** and **Spring Boot** within a microservices architecture.

## 🏗 Architecture

The project is divided into the following isolated microservices, which communicate via a Service Registry:

| Service | Port | Description | Technology | Databases |
| :--- | :--- | :--- | :--- | :--- |
| **Eureka Server** | `8761` | Service Discovery & Registry | Spring Cloud Netflix Eureka | N/A |
| **User Service** | `8081` | Manages user profiles & authentication | Spring Boot, Data JPA | PostgreSQL |
| **Activity Service** | `8082` | Tracks fitness activities (Reactive) | Spring Boot, WebFlux | MongoDB (Atlas) |
| **AI Service** | `8083` | AI-powered fitness features | Spring Boot | MongoDB (Atlas) |

---

## 🚀 Getting Started

Follow these instructions to get the project up and running on your local machine.

### Prerequisites

Ensure you have the following installed:

*   **Java Development Kit (JDK) 24** (or compatible newer version)
*   **PostgreSQL** (running locally)
*   **Git**

### 1. Database Configuration

#### User Service (PostgreSQL)
Ensure your local PostgreSQL instance is running. The **User Service** is configured to connect with the following defaults:
*   **Host**: `localhost`
*   **Port**: `5432`
*   **Database Name**: `fitness_user_db`
*   **Username**: `postgres`
*   **Password**: `root`

> **Note**: You may need to create the database manually if it doesn't exist:
> ```sql
> CREATE DATABASE fitness_user_db;
> ```
> You can update these credentials in `user-service/src/main/resources/application.yml`.

#### Activity & AI Services (MongoDB)
These services are currently configured to connect to a **MongoDB Atlas** cluster. Ensure you have an active internet connection.
*   **Configuration File**: `src/main/resources/application.yml` in the respective service folders.

---

## 🛠 Installation & Running

It is recommended to run the services in the following order:

### Step 1: Start the Eureka Server
The Service Registry must be running first so other services can register themselves.

```bash
cd eureka
chmod +x mvnw
./mvnw spring-boot:run
```
*Access the Eureka Dashboard at: [http://localhost:8761](http://localhost:8761)*

### Step 2: Start the User Service
Open a new terminal window:

```bash
cd user-service
chmod +x mvnw
./mvnw spring-boot:run
```

### Step 3: Start the Activity Service
Open a new terminal window:

```bash
cd activity-service
chmod +x mvnw
./mvnw spring-boot:run
```

### Step 4: Start the AI Service
Open a new terminal window:

```bash
cd ai-service
chmod +x mvnw
./mvnw spring-boot:run
```

---

## 📡 API Endpoints

Once all services are running, you can interact with them via their respective ports.

*   **Eureka Dashboard**: `http://localhost:8761`
*   **User Service**: `http://localhost:8081`
*   **Activity Service**: `http://localhost:8082`
*   **AI Service**: `http://localhost:8083`

---

## 🔧 Troubleshooting

*   **Connection Refused**: Ensure the Eureka Server is fully started before launching other services.
*   **Database Error**: Verify that PostgreSQL is running and the credentials in `user-service` match your local setup.
*   **Java Version**: This project uses Java 24. Ensure your `JAVA_HOME` environment variable is set correctly.
*   **Port Conflicts**: If the defined ports (`8081`, `8082`, etc.) are in use, you can change them in the `application.yml` file of each service.

---

## 📝 Technologies Used

*   **Spring Boot 3.5.3**
*   **Spring Cloud 2025.0.0**
*   **Spring Data JPA / MongoDB**
*   **Spring WebFlux** (Activity Service)
*   **Lombok**