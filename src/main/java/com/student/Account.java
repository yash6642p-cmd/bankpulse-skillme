
package com.student;

import java.util.ArrayList;
import java.util.List;

public class Account {

    private String accountNumber;
    private String holderName;
    private double balance;

    private List<Transaction> transactions;

    public Account(String accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    // Constructor for loading saved accounts
    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit money
    public boolean deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return false;
        }

        if (!Double.isFinite(balance + amount)) {
            System.out.println("Amount is too large!");
            return false;
        }

        balance += amount;

        transactions.add(new Transaction(
                Transaction.Type.DEPOSIT, amount));

        System.out.println("Deposit successful!");
        System.out.println("Updated Balance: " + balance);

        return true;
    }

    // Withdraw money
    public boolean withdraw(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return false;
        }

        balance -= amount;

        transactions.add(new Transaction(
                Transaction.Type.WITHDRAWAL, amount));

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining Balance: " + balance);

        return true;
    }

    // Print transaction history
    public void printStatement() {

        System.out.println("\n===== ACCOUNT STATEMENT =====");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Current Balance: " + balance);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\nTransaction History:");

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public void displayAccount() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}
