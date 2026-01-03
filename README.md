# ATM Simulator – Java

A console-based ATM Simulator built using Java that demonstrates clean architecture, object-oriented design, and separation of concerns.
This project simulates real-world ATM operations such as authentication, balance inquiry, deposits, and withdrawals with support for multiple accounts.

## Key Highlights

- Object-Oriented Programming (OOP)
- Clean, modular architecture
- Multi-account support
- Centralized account management
- Robust validation & error handling
- Easily extensible to database / REST API

## Design Philosophy

This project is structured to reflect industry-grade backend design, rather than a basic student assignment.
The codebase is divided into model, service, and utility layers to ensure maintainability and scalability.

## Project Structure

``` atm-simulator/
│
├── model/
│   └── Account.java        # Account entity & core business rules
│
├── service/
│   └── ATMService.java     # ATM business operations
│
├── util/
│   └── AccountStore.java   # Centralized account storage & lookup
│
└── ATMSimulator.java       # Application entry point
```

## Features

- Secure PIN-based authentication
- Balance inquiry
- Deposit funds
- Withdraw funds with validation
- Multiple account handling
- Graceful error handling using exceptions

## Sample Accounts (for testing)

```
PIN	Initial Balance
1234	₹10,000
4321	₹5,000
1111	₹20,000
```

## Tech Stack

Language: Java

Concepts: OOP, Encapsulation, Exception Handling

Input Handling: Scanner

Java Version: JDK 8+

## How to Run

1. Compile 
``` 
javac ATMSimulator.java 
```
2. Run 
```
java ATMSimulator
```

3. ATM Menu
```
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Exit
```
## Error Handling

- Invalid PIN authentication
- Negative or zero transaction amounts
- Insufficient balance during withdrawal
- Invalid menu selections
- All errors are handled gracefully using exceptions, mimicking real-world backend systems.

## OOP Concepts Used

- Encapsulation: Account data is fully protected
- Abstraction: ATM operations handled via service layer
- Separation of Concerns: UI, business logic, and data storage are isolated
- Extensibility: Easy to replace in-memory storage with DB

## Author
Akshat Jaiswal