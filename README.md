# BankPulse: Enterprise Banking & Transaction Management System

Java console banking application built during my SkillMe Java / Spring Boot internship.

## Week 1 — Accounts and Transactions in the Console
- Open accounts, deposit, withdraw, list accounts
- Menu-driven console UI with input validation
- Classes: `Account`, `Bank`, `Main`

## Week 2 — Transaction History and File Storage
- `Transaction` class with `DEPOSIT` / `WITHDRAWAL` enum and `LocalDateTime` timestamp
- Every account keeps its own transaction history (composition)
- Statement menu option prints transactions oldest to newest
- `FileStorage` saves accounts to `accounts.txt` on exit and loads them on startup, so data survives restarts
- Missing or corrupted data file is handled with try/catch — the program starts with zero accounts instead of crashing

## Run
Open in IntelliJ IDEA and run `Main.java`, or compile with Maven.

## Tech
Java, OOP, Collections (ArrayList), File I/O (BufferedReader/BufferedWriter), Enums, Exception Handling
