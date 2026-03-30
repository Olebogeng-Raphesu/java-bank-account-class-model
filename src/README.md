# Java Bank Account Class Model

A simple Java console application that models bank accounts using OOP, with deposits, withdrawals, balance tracking, and account summaries.

## Project Overview

This project was built as part of my Java developer learning roadmap.

The program introduces object-oriented programming by modeling a `BankAccount` class with private fields, a constructor, getters, deposit and withdraw methods, and a custom `toString()` method for displaying account details.

In the `main` method, multiple account objects are created and tested with different transactions.

## Business Scenario

This project simulates a simple banking system where each bank account belongs to a different account holder and manages its own balance and transaction history.

It demonstrates how account data and account behavior can be grouped together inside objects, which is a core idea in Java OOP and backend development.

## Features

- create bank account objects
- store account number and owner name
- track account balance
- count successful transactions
- deposit funds with validation
- withdraw funds with validation
- prevent invalid or over-limit withdrawals
- print account summaries using `toString()`

## Concepts Practiced

- classes and objects
- encapsulation
- private fields
- constructors
- getters
- instance methods
- validation
- `toString()`
- object state management

## Technologies Used

- Java
- IntelliJ IDEA

## Example Output

```text
Deposit successful: R1200.00
Deposit successful: R1800.00
Withdrawal successful: R200.00

==============================
    BANK ACCOUNT
==============================
Account:        ACC001
Owner:          Lebo Raphesu
Balance:        R2800.00
Transactions:   3
==============================
```
## How to Run
1. Open the project in IntelliJ IDEA
2. Open the App.java file
3. Run the main method
4. View the output in the console

## Project Structure
- BankAccount.java → the class model
- App.java → the program entry point used to test accounts

## Future Improvements
- add account transfer functionality
- prevent duplicate account numbers
- add transaction history arrays or lists
- support interest calculations
- separate printing into helper methods
- use packages for cleaner structure

## Author

Built by Olebogeng Raphesu as part of my Java developer roadmap toward fintech and banking backend development.