package com.bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankSystem {
    private List<Account> accounts;
    private Scanner scanner;
    
    public BankSystem() {
        accounts = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    public void createAccount() {
        System.out.println("\n========== CREATE ACCOUNT ==========");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        System.out.print("Enter account holder name: ");
        String accountHolder = scanner.nextLine();
        
        System.out.print("Enter initial balance: $");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.println("Select account type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice (1/2): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        Account account = null;
        if (choice == 1) {
            System.out.print("Enter interest rate (%): ");
            double interestRate = scanner.nextDouble();
            scanner.nextLine();
            account = new SavingsAccount(accountNumber, accountHolder, initialBalance, interestRate);
            System.out.println("Savings Account created successfully!");
        } else if (choice == 2) {
            System.out.print("Enter overdraft limit: $");
            double overdraftLimit = scanner.nextDouble();
            scanner.nextLine();
            account = new CurrentAccount(accountNumber, accountHolder, initialBalance, overdraftLimit);
            System.out.println("Current Account created successfully!");
        } else {
            System.out.println("Invalid choice!");
            return;
        }
        
        accounts.add(account);
        System.out.println("===================================\n");
    }
    
    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
    
    public void performTransaction() {
        System.out.print("\nEnter account number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        System.out.println("\n1. Deposit");
        System.out.println("2. Withdraw");
        System.out.print("Enter choice (1/2): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter amount: $");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        
        if (choice == 1) {
            account.deposit(amount);
        } else if (choice == 2) {
            account.withdraw(amount);
        } else {
            System.out.println("Invalid choice!");
        }
    }
    
    public void viewAccountDetails() {
        System.out.print("\nEnter account number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        account.displayAccountDetails();
    }
    
    public void viewTransactionHistory() {
        System.out.print("\nEnter account number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        account.displayTransactionHistory();
    }
    
    public void applyInterest() {
        System.out.print("\nEnter Savings Account number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        if (account instanceof SavingsAccount) {
            ((SavingsAccount) account).applyInterest();
        } else {
            System.out.println("Interest can only be applied to Savings Accounts!");
        }
    }
    
    public void listAllAccounts() {
        System.out.println("\n========== ALL ACCOUNTS ==========");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for (Account account : accounts) {
                account.displayAccountDetails();
            }
        }
        System.out.println("==================================\n");
    }
    
    public void displayMenu() {
        System.out.println("\n========== BANK SYSTEM MENU ==========");
        System.out.println("1. Create Account");
        System.out.println("2. Perform Transaction");
        System.out.println("3. View Account Details");
        System.out.println("4. View Transaction History");
        System.out.println("5. Apply Interest (Savings Account)");
        System.out.println("6. List All Accounts");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    public void run() {
        System.out.println("Welcome to Bank System!");
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    performTransaction();
                    break;
                case 3:
                    viewAccountDetails();
                    break;
                case 4:
                    viewTransactionHistory();
                    break;
                case 5:
                    applyInterest();
                    break;
                case 6:
                    listAllAccounts();
                    break;
                case 7:
                    System.out.println("\nThank you for using Bank System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        BankSystem bank = new BankSystem();
        bank.run();
    }
}