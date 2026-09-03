package com.logicalstatements;

import java.util.Scanner;

public class ATMWithdrawalUsingMthods {

    static int correctPin = 5678;
    static double balance = 10000;

    // Method to verify PIN
    static boolean verifyPin(int pin) {
        return pin == correctPin;
    }

    // Method to display balance
    static void displayBalance() {
        System.out.println("Available Balance : rs" + balance);
    }

    // Method to withdraw money
    static void withdraw(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            System.out.println("rs" + amount + " Debited Successfully.");
            System.out.println("Remaining Balance : rs" + balance);

        } else {

            System.out.println("Insufficient Balance.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("******** WELCOME TO SBI ATM ********");

        System.out.println("Enter ATM PIN:");
        int pin = sc.nextInt();

        if (verifyPin(pin)) {

            System.out.println("PIN Verified Successfully.");

            int transactionCount = 0;

            while (transactionCount < 4) {

                System.out.println("\nTransaction " + (transactionCount + 1) + " of 4");

                displayBalance();

                System.out.println("Enter Withdrawal Amount (0 to Exit):");
                double amount = sc.nextDouble();

                if (amount == 0) {
                    System.out.println("Thank You for using SBI ATM.");
                    break;
                }

                if (amount <= balance) {

                    withdraw(amount);
                    transactionCount++;

                } else {

                    System.out.println("Insufficient Balance.");
                }

            }

            if (transactionCount == 4) {
                System.out.println("\nDaily Transaction Limit Reached.");
                System.out.println("Only 4 withdrawals are allowed per day.");
            }

        } else {

            System.out.println("Invalid ATM PIN.");
        }

        sc.close();
    }
}