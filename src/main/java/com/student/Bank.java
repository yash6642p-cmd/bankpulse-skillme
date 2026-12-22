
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

    public Account openAccount(String name) {

        if (name == null || name.trim().isEmpty()
                || name.contains(",")
                || name.contains("\n")) {
            System.out.println("Invalid account holder name!");
            return null;
        }

        String accountNumber = String.valueOf(nextAccountNumber++);

        Account account = new Account(accountNumber, name);

        accounts.add(account);

        System.out.println("Account opened successfully!");
        System.out.println("Account Number: " + accountNumber);

        return account;
    }

    public Account findAccount(String accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    public void listAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }

        System.out.println("\n===== ALL ACCOUNTS =====");

        for (Account account : accounts) {
            account.displayAccount();
            System.out.println("----------------------");
        }
    }

    // Return all accounts
    public List<Account> getAccounts() {
        return accounts;
    }

    // Update account number after loading saved accounts
    public void updateNextAccountNumber() {

        int maxNumber = 1000;

        for (Account account : accounts) {
            try {
                int number = Integer.parseInt(
                        account.getAccountNumber());

                if (number > maxNumber) {
                    maxNumber = number;
                }

            } catch (NumberFormatException e) {
                // Ignore non-numeric account numbers
            }
        }

        nextAccountNumber = maxNumber + 1;
    }
}
