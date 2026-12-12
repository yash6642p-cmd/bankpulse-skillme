package com.student;


import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts;
    private int nextAccountNumber;

    public Bank() {
        accounts = new ArrayList<>();
        nextAccountNumber = 1001;
    }

    // Open new account
    public Account openAccount(String name) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid account holder name!");
            return null;
        }

        String accountNumber = String.valueOf(nextAccountNumber++);

        Account account = new Account(accountNumber, name);

        accounts.add(account);

        System.out.println("Account opened successfully!");
        System.out.println("Your Account Number: " + accountNumber);

        return account;
    }

    // Find account
    public Account findAccount(String accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    // List all accounts
    public void listAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }

        System.out.println("\n----- All Bank Accounts -----");

        for (Account account : accounts) {
            account.displayAccount();
            System.out.println("--------------------------");
        }
    }
}
