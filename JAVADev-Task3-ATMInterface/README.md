# 🏧 Task 3: ATM Interface

## 📝 About
A console-based Object-Oriented simulation of an ATM machine. This project focuses heavily on encapsulation, class interaction, and managing state across multiple virtual bank accounts.

## ✨ Features
* **Authentication:** 3-attempt lock-out system requiring a valid User ID and PIN.
* **Multiple Account Handling:** Uses a central `Bank` database to manage multiple `Account` objects.
* **Core Transactions:** Supports Deposit, Withdraw (with balance validation), and inter-account Transfers.
* **Transaction History:** Dynamically stores every action as a `Transaction` object inside an `ArrayList` to generate realistic passbook-style logs.

## 🛠️ How to Run
1. Navigate to the `src` folder.
2. Run `Main.java`.
3. Use the predefined dummy credentials (e.g., `ayush_01` / `1234`) to log in and interact with the ATM menu.
