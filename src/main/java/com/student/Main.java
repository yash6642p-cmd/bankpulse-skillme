
package com.student;

import java.util.Scanner;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        String filePath = "accounts.txt";

        // Load saved accounts at startup
        List<Account> savedAccounts =
                FileStorage.loadAccounts(filePath);

        bank.getAccounts().addAll(savedAccounts);
        bank.updateNextAccountNumber();

        int choice = 0;

        do {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. List Accounts");
            System.out.println("5. Statement");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();

                    bank.openAccount(name);
                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    String depositAcc = sc.nextLine();

                    Account depositAccount =
                            bank.findAccount(depositAcc);

                    if (depositAccount != null) {

                        System.out.print("Enter Deposit Amount: ");

                        try {
                            double amount =
                                    Double.parseDouble(sc.nextLine());

                            depositAccount.deposit(amount);

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid amount!");
                        }

                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Account Number: ");
                    String withdrawAcc = sc.nextLine();

                    Account withdrawAccount =
                            bank.findAccount(withdrawAcc);

                    if (withdrawAccount != null) {

                        System.out.print("Enter Withdrawal Amount: ");

                        try {
                            double amount =
                                    Double.parseDouble(sc.nextLine());

                            withdrawAccount.withdraw(amount);

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid amount!");
                        }

                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 4:

                    bank.listAccounts();
                    break;

                case 5:

                    System.out.print("Enter Account Number: ");
                    String statementAcc = sc.nextLine();

                    Account statementAccount =
                            bank.findAccount(statementAcc);

                    if (statementAccount != null) {

                        statementAccount.printStatement();

                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 6:

                    FileStorage.saveAccounts(
                            bank.getAccounts(), filePath);

                    System.out.println("Thank you for using our Bank System!");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
