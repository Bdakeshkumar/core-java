package com.langfundamentals.constructors;

public class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    // Parameterized Constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Copy Constructor
    BankAccount(BankAccount b) {
        this.accountNumber = b.accountNumber;
        this.holderName = b.holderName;
        this.balance = b.balance;
    }

    // Deposit Method
    void deposit(double amount) {
        balance = balance + amount;
    }

    // Display Method
    void display() {
        System.out.println("*****************************");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Balance        : ₹" + balance);
    }

    public static void main(String[] args) {

        // Original Account
        BankAccount acc1 = new BankAccount(101, "Dakesh Kumar", 25000);

        // Copied Account
        BankAccount acc2 = new BankAccount(acc1);

        // Deposit ₹5000 into copied account only
        acc2.deposit(5000);

        // Display both accounts-
        System.out.println("Original Account");
        acc1.display();

        System.out.println("\nCopied Account");
        acc2.display();
    }
}
