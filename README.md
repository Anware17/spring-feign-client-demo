# Spring Feign Client Demo

This project demonstrates a simple **microservices architecture** using **Spring Boot** and **PostgreSQL**, featuring two independent services that communicate using **Feign Client**.

---

## 🧩 Microservices Overview

### 🧑‍💼 User Service

* Manages user data.
* Connects to its own PostgreSQL database.
* Exposes REST endpoints to retrieve user information.
* Uses Feign Client to call the Order Service and fetch order details for each user.

### 📦 Order Service

* Manages orders linked to users (via `user_id` foreign key).
* Runs independently with its own PostgreSQL database.
* Returns order data when requested by the User Service.

---

## 🔗 How It Works

1. The **User Service** stores user records.
2. The **Order Service** stores orders associated with each user.
3. When a client requests a user’s details, the **User Service** calls the **Order Service** using Feign Client.
4. The response combines both user and order data into one unified JSON result.

---

## ⚙️ Key Technologies

| Component                  | Description                                              |
| -------------------------- | -------------------------------------------------------- |
| **Spring Boot**            | Framework for building microservices.                    |
| **Spring Cloud OpenFeign** | Declarative REST client for inter-service communication. |
| **PostgreSQL**             | Relational database for each service.                    |
| **Spring Data JPA**        | ORM layer for database access.                           |
| **Lombok**                 | Reduces boilerplate code (getters/setters).              |

---

## 🧱 Architecture Highlights

* **Microservices isolation**: Each service runs on its own port and database.
* **Feign Client communication**: Simplifies REST calls between services.
* **DTOs / Records**: Immutable objects (e.g., `OrderResponse`) used for clean and secure data transfer.
* **Layered design**: Each service includes `Controller`, `Service`, `Repository`, and `Entity` layers.
* **Database**: Configurable for both PostgreSQL and MySQL with minimal changes.

---

## 🚀 How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/Anware17/spring-feign-client-demo.git
   ```

2. Start PostgreSQL and create a database (e.g., `microservices_demo`).

3. Update `.env` or `application.properties` for each service with your database credentials.

4. Run each service independently:

   ```bash
   cd user-service
   mvn spring-boot:run

   cd ../order-service
   mvn spring-boot:run
   ```

5. Test in Postman:

   * **GET** `http://localhost:8081/user-service/users/{id}`
   * The response includes both user info and order details fetched from the Order Service.

---

## 📷 Example Request/Response

**Request:**

```
GET /user-service/users/1
```

**Response:**

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "123456789",
  "createdAt": "2025-10-28T11:19:24.945712",
  "orderResponse": {
        "id": 3,
        "productName": "Headphones",
        "quantity": 3
    }
}
```

---

## 🧪 Test the Endpoint

You can use **Postman** or **cURL** to test the communication between services.
Each service runs independently but exchanges data seamlessly through **Feign Client**.

---

## 🧾 License

This project is open source and available under the [MIT License](LICENSE).


