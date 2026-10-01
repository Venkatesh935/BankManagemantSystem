# BankManagemantSystem
# 🏦 Smart Banking Management System

A web-based **Banking Management System** developed using **Java Spring Boot, MySQL, HTML, CSS, and JavaScript**.

The application allows users to securely register, log in, create a bank account, deposit money, withdraw money, check their balance, and view their account details. The system also uses **account number and PIN authentication** for banking operations.

---

## 📌 Project Overview

The Smart Banking Management System is designed to provide a simple and user-friendly banking experience through a modern web interface.

The project focuses on:

- 🔐 Secure user authentication
- 👤 User profile and account information
- 🏦 Bank account creation
- 💰 Deposit money
- 💸 Withdraw money
- 💳 Account number and PIN verification
- 📊 Balance checking
- 🚪 Secure logout
- 🎨 Modern banking UI/UX

---

## ✨ Features

### 👤 User Management

- User registration
- User login
- Username/email display after login
- Session-based authentication
- Secure logout
- User information page

### 🏦 Account Management

- Create a new bank account
- Automatically generate a 12-digit account number
- Set account PIN
- Select account type
- Store account holder information
- View account status and details

### 💰 Banking Operations

#### Deposit

Users can deposit money using:

- Account Number
- Account PIN
- Deposit Amount

The system verifies the account number and PIN before processing the transaction.

#### Withdraw

Users can withdraw money using:

- Account Number
- Account PIN
- Withdrawal Amount

The system checks:

- Whether the account exists
- Whether the PIN is correct
- Whether sufficient balance is available

#### Check Balance

Users can check their account balance after successful authentication using:

- Account Number
- PIN

---

## 🔐 Authentication

The banking operations use account-level authentication.

```text
Account Number
       ↓
Find Account
       ↓
Account Exists?
       ↓
Verify PIN
       ↓
PIN Correct?
       ↓
Perform Banking Operation
