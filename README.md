# BankPulse — Enterprise Banking & Transaction Management System

**SkillMe Java / Spring Boot Internship — Week 1 Milestone**
**Accounts and Transactions in the Console**

A Java console program that can create bank accounts and record deposits and
withdrawals in memory. This week focuses on classes, objects and basic control
flow before moving to Spring Boot in later weeks.

## What it does

- Open a new bank account with an auto-generated account number
- Deposit money into an account
- Withdraw money, with checks for negative amounts and insufficient balance
  (over-withdrawal is rejected with a clear message, balance never goes negative)
- List all accounts with holder name and balance
- Menu loop runs until the user chooses Exit

## Project structure

```
src/main/java/com/student/
  Account.java   -> account details + deposit/withdraw balance logic
  Bank.java      -> manages the list of accounts (ArrayList)
  Main.java      -> Scanner-based menu loop
pom.xml          -> Maven project configuration
```

## How to compile and run

**In IntelliJ IDEA:** open the project folder, open
`src/main/java/com/student/Main.java` and click **Run**.

**From the terminal (Maven):**

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.student.Main"
```

**From the terminal (plain javac):**

```bash
javac -d out src/main/java/com/student/*.java
java -cp out com.student.Main
```

## Sample run

```
===== BANK MANAGEMENT SYSTEM =====
1. Open Account
2. Deposit
3. Withdraw
4. List Accounts
5. Exit
Enter your choice: 1
Enter Account Holder Name: yash medtiya
Account opened successfully!
Your Account Number: 1001
```

## Concepts used

- Classes and objects with fields, constructors and methods
- `ArrayList` to store a collection of objects
- `if / else` and `while` loop control flow
- Reading user input with `Scanner`
- Input validation (negative amounts, over-withdrawal)

## Author

Yash Medtiya — SkillMe Java / Spring Boot Internship, Week 1
