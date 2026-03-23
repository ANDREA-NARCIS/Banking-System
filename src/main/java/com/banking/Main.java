package com.banking;

import com.banking.models.Account;
import com.banking.models.Customer;
import com.banking.services.BankService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService();
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        System.out.println("===== Welcome to Banking System =====");

        while (!exit) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Customer ID: ");
                    String cId = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    Customer customer = bank.createCustomer(cId, name, email);
                    System.out.println("Customer created: " + customer.getName());
                }
                case 2 -> {
                    System.out.print("Enter Customer ID: ");
                    String cId = sc.nextLine();
                    System.out.print("Enter Account ID: ");
                    String aId = sc.nextLine();
                    Account acc = bank.createAccount(cId, aId);
                    if (acc != null) System.out.println("Account created: " + acc.getAccountId());
                    else System.out.println("Customer not found!");
                }
                case 3 -> {
                    System.out.print("Enter Customer ID: ");
                    String cId = sc.nextLine();
                    System.out.print("Enter Account ID: ");
                    String aId = sc.nextLine();
                    System.out.print("Enter Amount to Deposit: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    if (bank.deposit(cId, aId, amount)) System.out.println("Deposit successful!");
                    else System.out.println("Operation failed!");
                }
                case 4 -> {
                    System.out.print("Enter Customer ID: ");
                    String cId = sc.nextLine();
                    System.out.print("Enter Account ID: ");
                    String aId = sc.nextLine();
                    System.out.print("Enter Amount to Withdraw: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    if (bank.withdraw(cId, aId, amount)) System.out.println("Withdrawal successful!");
                    else System.out.println("Insufficient balance or invalid account!");
                }
                case 5 -> {
                    System.out.print("Enter Customer ID: ");
                    String cId = sc.nextLine();
                    System.out.print("Enter Account ID: ");
                    String aId = sc.nextLine();
                    double balance = bank.getBalance(cId, aId);
                    System.out.println("Current Balance: $" + balance);
                }
                case 6 -> {
                    System.out.print("Enter Customer ID: ");
                    String cId = sc.nextLine();
                    System.out.print("Enter Account ID: ");
                    String aId = sc.nextLine();
                    bank.printTransactions(cId, aId);
                }
                case 0 -> {
                    exit = true;
                    System.out.println("Thank you for using Banking System!");
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}