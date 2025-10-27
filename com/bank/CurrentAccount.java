package com.bank;

public class CurrentAccount extends Account {
    private double overdraftLimit;
    
    public CurrentAccount(String accountNumber, String accountHolder, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolder, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance + overdraftLimit) {
            System.out.println("Error: Exceeds overdraft limit of $" + overdraftLimit);
            return;
        }
        balance -= amount;
        Transaction transaction = new Transaction("WITHDRAW", amount, balance);
        transactionHistory.add(transaction);
        System.out.println("Successfully withdrawn: $" + amount);
    }
    
    @Override
    public void displayAccountDetails() {
        super.displayAccountDetails();
        System.out.println("Overdraft Limit: $" + overdraftLimit);
        System.out.println("Available Balance (including overdraft): $" + (balance + overdraftLimit));
    }
}