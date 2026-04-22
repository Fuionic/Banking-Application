# Banking App

## Introduction

This is a simple Banking Application built with Java and Spring Boot. It provides REST APIs for managing bank accounts, including creating accounts, depositing, withdrawing, transferring funds, and retrieving transaction history. The application uses Maven for dependency management and can be run as a standalone Spring Boot application.

## Features

- Create, read, update, and delete bank accounts.
- Deposit and withdraw money from accounts.
- Transfer funds between accounts.
- Retrieve transaction history for an account.
- RESTful API endpoints.

## Technologies Used

- **Java**: Programming language.
- **Spring Boot**: Framework for building the REST API.
- **Maven**: Build tool and dependency management.
- **Spring Data JPA**: For database interactions (assuming based on typical setup).
- **H2 Database**: In-memory database for development (or specify if different).

## Prerequisites

- Java 17 or higher installed.
- Maven 3.6 or higher installed.
- An IDE like IntelliJ IDEA for development.

## Setup

1. **Clone the repository**:
   ```
   git clone <repository-url>
   cd banking-app
   ```

2. **Install dependencies**:
   ```
   mvn clean install
   ```

3. **Configure the database** (if using a persistent database, update `application.properties` accordingly).

## How to Run

1. **Run the application**:
   ```
   mvn spring-boot:run
   ```

   The application will start on `http://localhost:8080`.

2. **Access the API**:
   Use tools like Postman or curl to interact with the endpoints.

## API Endpoints

### Account Management

- **POST** `/api/accounts`: Create a new account.
  - Request Body: `accountDTO` (JSON).
  - Response: `accountDTO`.

- **GET** `/api/accounts/{id}`: Get account by ID.
  - Response: `accountDTO`.

- **PUT** `/api/accounts/{id}/deposit`: Deposit money.
  - Request Body: `{"amount": <double>}`.
  - Response: `accountDTO`.

- **PUT** `/api/accounts/{id}/withdraw`: Withdraw money.
  - Request Body: `{"amount": <double>}`.
  - Response: `204 No Content`.

- **POST** `/api/accounts/transfer`: Transfer funds.
  - Request Body: `{"fromAccountId": <long>, "toAccountId": <long>, "amount": <double>}`.
  - Response: `200 OK`.

- **GET** `/api/accounts`: Get all accounts.
  - Response: List of `accountDTO`.

- **PUT** `/api/accounts`: Update an account.
  - Request Body: `accountDTO` with ID.
  - Response: `accountDTO`.

- **DELETE** `/api/accounts/{id}`: Delete an account.
  - Response: `204 No Content`.

### Transaction History

- **GET** `/api/accounts/{accountId}/transactions`: Get transactions for an account.
  - Response: List of `TransactionDTO`.

## Project Structure

- `src/main/java/com/BankingApp/Controller/`: Controllers for handling API requests.
- `src/main/java/com/BankingApp/Service/`: Business logic services.
- `src/main/java/com/BankingApp/Model/`: Entity classes.
- `src/main/java/com/BankingApp/DTO/`: Data Transfer Objects.
- `src/main/resources/`: Configuration files like `application.properties`.

## Testing

Run unit tests with:
```
mvn test
```

## Contributing

1. Fork the repository.
2. Create a feature branch.
3. Commit changes.
4. Push to the branch.
5. Create a Pull Request.

