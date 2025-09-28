package TASK__3;

import java.util.Scanner;

class BankAccount {
    private double balance;
    
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

class ATM {
    private BankAccount account;
    private Scanner scanner;
    
    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }
    
    public void showMenu() {
        System.out.println("\n=== ATM Menu ===");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
    }
    
    public void start() {
        System.out.println("Welcome to the ATM!");
        
        while (true) {
            showMenu();
            System.out.print("Choose an option (1-4): ");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }
    
    private void checkBalance() {
        System.out.println("Your current balance: Rs." + String.format("%.2f", account.getBalance()));
    }
    
    private void deposit() {
        System.out.print("Enter amount to deposit: Rs.");
        double amount = scanner.nextDouble();
        
        if (account.deposit(amount)) {
            System.out.println("Deposit successful!");
            System.out.println("New balance: Rs." + String.format("%.2f", account.getBalance()));
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    
    private void withdraw() {
        System.out.print("Enter amount to withdraw: Rs.");
        double amount = scanner.nextDouble();
        
  if (account.withdraw(amount)) {
            System.out.println(" Withdrawal successful!");
            System.out.println("Remaining balance: Rs." + String.format("%.2f", account.getBalance()));
        } else {
            System.out.println(" Invalid withdrawal amount or insufficient funds!");
        }
    }
}

public class ATMinterface {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.0); // Initial balance
        ATM atm = new ATM(account);
        atm.start();
    }
}

