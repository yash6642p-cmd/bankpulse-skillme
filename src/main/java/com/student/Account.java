package com.student;


public class Account {

    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0.0;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public boolean deposit(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Invalid deposit amount!");
            return false;
        }

        balance += amount;

        System.out.println("Amount deposited successfully!");
        System.out.println("Updated Balance: " + balance);

        return true;
    }

    // Withdraw method
    public boolean withdraw(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Invalid withdrawal amount!");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return false;
        }

        balance -= amount;

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining Balance: " + balance);

        return true;
    }

    // Display account details
    public void displayAccount() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

