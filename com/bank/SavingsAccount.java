package com.bank;

public class SavingsAccount extends Account {
    private double interestRate;
    private double minimumBalance;
    
    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance, double interestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
        this.minimumBalance = 1000.0;
    }
    
    @Override
    public void withdraw(double amount) {
        if (balance - amount < minimumBalance) {
            System.out.println("Error: Withdrawal would violate minimum balance of $" + minimumBalance);
            return;
        }
        super.withdraw(amount);
    }
    
    public void applyInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        Transaction transaction = new Transaction("INTEREST", interest, balance);
        transactionHistory.add(transaction);
        System.out.println("Interest applied: $" + interest);
    }
    
    @Override
    public void displayAccountDetails() {
        super.displayAccountDetails();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance Required: $" + minimumBalance);
    }
}