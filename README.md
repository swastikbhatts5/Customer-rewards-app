# Customer Rewards API

A Spring Boot REST API that calculates customer reward points based on transaction history.

## Overview

This application calculates reward points earned by customers for purchases made over different months.

### Reward Rules

- 2 points for every dollar spent over $100
- 1 point for every dollar spent between $50 and $100

### Example

Purchase Amount: $120

Rewards:

- First $50 → 0 points
- Next $50 → 50 points
- Remaining $20 → 40 points

**Total Rewards = 90 Points**

---

## Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- REST APIs

---

## Project Structure

```text
src/main/java
│
├── controller
│   └── CustomerRewardController
│
├── service
│   └── RewardService
│
├── repository
│   └── TransactionRepository
│
├── model
│   ├── Transaction
│   └── RewardResponse
│
├── exception
│   ├── CustomerNotFoundException
│   └── GlobalExceptionHandler
│
└── CustomerRewardApplication
```

---

## API Endpoints

### Get Rewards for a Specific Customer

```http
GET /api/rewards/{customerId}
```

#### Example

```http
GET /api/rewards/101
```

#### Sample Response

```json
{
  "customerId": 101,
  "customerName": "Swastik",
  "monthlyRewards": {
    "APRIL": 120,
    "MAY": 75,
    "JUNE": 210
  },
  "totalRewards": 405
}
```

---

### Get Rewards for All Customers

```http
GET /api/rewards/allCustomers
```

#### Sample Response

```json
[
  {
    "customerId": 101,
    "customerName": "Swastik",
    "totalRewards": 405
  },
  {
    "customerId": 102,
    "customerName": "Swati",
    "totalRewards": 325
  }
]
```

---

## Exception Handling

The application uses a centralized exception handler via:

```java
@RestControllerAdvice
```

### Customer Not Found

```json
{
  "timestamp": "2026-06-11T10:15:30",
  "status": 404,
  "error": "Customer Not Found",
  "message": "Customer not found with id: 999"
}
```

### Internal Server Error

```json
{
  "timestamp": "2026-06-11T10:15:30",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Unexpected error occurred"
}
```

---

## Sample Data

The application is preloaded with transaction records using:

```sql
data.sql
```

Sample customers:

| Customer ID | Customer Name |
|------------|--------------|
| 101 | Swastik |
| 102 | Swati |
| 103 | Soumitra |
| 104 | Saptarshi |
| 105 | Ujaan |
| 106 | Indrani |
| 107 | Anu |

Transactions are generated across multiple months to demonstrate monthly reward calculations.

---

## Running the Application

### Clone Repository

```bash
git clone https://github.com/<your-username>/customer-rewards-api.git
```

### Navigate to Project

```bash
cd customer-rewards-api
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## Testing APIs

Using Browser:

```http
http://localhost:8080/api/rewards/101
```

Using Postman:

```http
GET http://localhost:8080/api/rewards/101
```

```http
GET http://localhost:8080/api/rewards/allCustomers
```

---

## Assumptions

- Reward points are calculated per transaction.
- Monthly rewards are grouped by transaction month.
- Total rewards are aggregated from all monthly rewards.
- Transactions below $50 do not earn points.
- Customer IDs are unique.

---

## Future Enhancements

- Swagger/OpenAPI Documentation
- Docker Support
- Unit & Integration Tests
- Pagination for large datasets
- Authentication & Authorization
- External Database Support (MySQL/PostgreSQL)

---

## Author

Swastik Bhattacharya

Spring Boot | Microservices | Java Backend Development