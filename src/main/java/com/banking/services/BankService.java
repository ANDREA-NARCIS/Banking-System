package com.banking.services;

import com.banking.models.Account;
import com.banking.models.Customer;

import java.util.HashMap;
import java.util.Map;

public class BankService {
    private Map<String, Customer> customers = new HashMap<>();

    // Create a customer
    public Customer createCustomer(String id, String name, String email) {
        Customer customer = new Customer(id, name, email);
        customers.put(id, customer);
        return customer;
    }

    // Create an account for customer
    public Account createAccount(String customerId, String accountId) {
        Customer customer = customers.get(customerId);
        if (customer == null) return null;
        Account account = new Account(accountId);
        customer.addAccount(account);
        return account;
    }

    // Deposit money
    public boolean deposit(String customerId, String accountId, double amount) {
        Customer customer = customers.get(customerId);
        if (customer == null) return false;

        for (Account acc : customer.getAccounts()) {
            if (acc.getAccountId().equals(accountId)) {
                acc.deposit(amount);
                return true;
            }
        }
        return false;
    }

    // Withdraw money
    public boolean withdraw(String customerId, String accountId, double amount) {
        Customer customer = customers.get(customerId);
        if (customer == null) return false;

        for (Account acc : customer.getAccounts()) {
            if (acc.getAccountId().equals(accountId)) {
                return acc.withdraw(amount);
            }
        }
        return false;
    }

    // Print transaction history
    public void printTransactions(String customerId, String accountId) {
        Customer customer = customers.get(customerId);
        if (customer == null) return;

        for (Account acc : customer.getAccounts()) {
            if (acc.getAccountId().equals(accountId)) {
                System.out.println("Transactions for Account: " + accountId);
                acc.getTransactions().forEach(System.out::println);
            }
        }
    }

    // Get balance
    public double getBalance(String customerId, String accountId) {
        Customer customer = customers.get(customerId);
        if (customer == null) return 0;

        for (Account acc : customer.getAccounts()) {
            if (acc.getAccountId().equals(accountId)) {
                return acc.getBalance();
            }
        }
        return 0;
    }
}