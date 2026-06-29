# Financial Transaction Record System (FTRS)

## Overview

The **Financial Transaction Record System (FTRS)** is a Java-based banking application that simulates basic financial operations such as account management, deposits, withdrawals, fund transfers, transaction history, and account summary generation. The project demonstrates object-oriented programming concepts, exception handling, collections, and package organization in Java.

---

## Features

* Create and manage bank accounts
* Deposit money into an account
* Withdraw money from an account
* Transfer money between accounts
* View transaction history
* Generate account summary
* Custom exception handling for invalid operations

---

## Technologies Used

* Java
* Eclipse IDE 
* Java Collections (ArrayList)
* Java Time API (`LocalDate`)
* Object-Oriented Programming (OOP)

---

## Project Structure

```

com.wipro.ftrs.entity
  Account.java
  TransactionRecord.java
com.wipro.ftrs.service
  FinancialTransactionService.java
com.wipro.ftrs.util
  AccountNotFoundException.java
  InvalidTransactionException.java
  InsufficientBalanceException.java
com.wipro.ftrs.main
  Main.java
```

---

## Functionalities

### Account Operations

* Add new account
* Search account using Account ID
* Check account balance

### Transaction Operations

* Deposit funds
* Withdraw funds
* Transfer funds between accounts

### Reports

* Transaction History
* Account Summary

---

## Exception Handling

The project includes custom exceptions:

### AccountNotFoundException

Thrown when the specified account ID does not exist.

### InvalidTransactionException

Thrown when the transaction amount is less than or equal to zero.

### InsufficientBalanceException

Thrown when the account balance is insufficient for withdrawal or transfer.

---

## Sample Execution

```
--- Transaction History for A001 ---

Deposit - 1500.0
Withdraw - 500.0
Transfer Out - 2000.0

--- Account Summary ---

Account ID : A001
Account Holder : Vishal Kumar
Current Balance : 4000.0
Total Transactions : 3
Last Transaction : Transfer Out 2000.0 on 2026-06-29
```

---

## Concepts Covered

* Classes and Objects
* Encapsulation
* Constructors
* Getters and Setters
* Packages
* ArrayList
* Exception Handling
* Custom Exceptions
* Method Design
* Java Time API (`LocalDate`)

---

## Future Enhancements

* File-based data storage
* Database integration (MySQL/Oracle)
* User authentication
* Interest calculation
* Mini statement generation
* GUI using Java Swing or JavaFX
* REST API using Spring Boot

---


