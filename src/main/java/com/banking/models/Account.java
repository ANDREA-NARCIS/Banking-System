package com.banking.models;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Account {
    @Id
    private String accountId;
    private double balance;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();

    public Account() {}
    public Account(String accountId) { this.accountId = accountId; this.balance = 0; }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, this));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        transactions.add(new Transaction("Withdraw", amount, this));
        return true;
    }

    // Getters and setters
    public String getAccountId() { return accountId; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return transactions; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}