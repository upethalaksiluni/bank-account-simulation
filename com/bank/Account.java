package com.bank;

import java.util.ArrayList;
import java.util.List;

public class Account {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected List<Transaction> transactionHistory;
    
    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }
    
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be positive.");
            return;
        }
        balance += amount;
        Transaction transaction = new Transaction("DEPOSIT", amount, balance);
        transactionHistory.add(transaction);
        System.out.println("Successfully deposited: $" + amount);
    }
    
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Error: Insufficient balance.");
            return;
        }
        balance -= amount;
        Transaction transaction = new Transaction("WITHDRAW", amount, balance);
        transactionHistory.add(transaction);
        System.out.println("Successfully withdrawn: $" + amount);
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolder() {
        return accountHolder;
    }
    
    public void displayTransactionHistory() {
        System.out.println("\n========== TRANSACTION HISTORY ==========");
        System.out.println("Account: " + accountNumber + " | Holder: " + accountHolder);
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
        System.out.println("Current Balance: $" + balance);
        System.out.println("==========================================\n");
    }
    
    public void displayAccountDetails() {
        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + this.getClass().getSimpleName());
        System.out.println("Current Balance: $" + balance);
        System.out.println("===================================\n");
    }
}