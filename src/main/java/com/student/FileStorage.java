
package com.student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    // Save accounts to file
    public static void saveAccounts(
            List<Account> accounts, String path) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(path))) {

            for (Account account : accounts) {

                String line =
                        account.getAccountNumber() + "," +
                                account.getHolderName() + "," +
                                account.getBalance();

                writer.write(line);
                writer.newLine();
            }

            System.out.println("Accounts saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving accounts: "
                    + e.getMessage());
        }
    }

    // Load accounts from file
    public static List<Account> loadAccounts(String path) {

        List<Account> accounts = new ArrayList<>();

        File file = new File(path);

        if (!file.exists()) {
            System.out.println("No saved file found. Starting fresh.");
            return accounts;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 3) {
                    throw new IOException("Invalid account data!");
                }

                String accountNumber = data[0].trim();
                String name = data[1].trim();
                double balance = Double.parseDouble(data[2].trim());

                if (accountNumber.isEmpty()
                        || name.isEmpty()
                        || !Double.isFinite(balance)
                        || balance < 0) {
                    throw new IOException("Corrupted account data!");
                }

                Account account =
                        new Account(accountNumber, name, balance);

                accounts.add(account);
            }

            System.out.println("Accounts loaded successfully!");

        } catch (IOException | NumberFormatException e) {

            System.out.println("File missing or corrupted.");
            System.out.println("Starting bank with zero accounts.");

            accounts.clear();
        }

        return accounts;
    }
}
