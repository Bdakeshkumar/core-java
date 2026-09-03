package com.logicalstatements;

import java.util.Scanner;

public class ATMWithdrawal {

    static int correctPin = 5050;
    static double balance = 80000;
    static double dailyLimit = 30000;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("******** WELCOME TO SBI ATM ********");

        System.out.println("Enter Your ATM PIN:");
        int pin = sc.nextInt();

        if (pin == correctPin) {

            System.out.println("PIN Verified Successfully");

            int transactionCount = 0;
            double totalWithdrawn = 0;

            while (transactionCount < 4) {

                System.out.println("\nTransaction " + (transactionCount + 1) + " of 4");
                System.out.println("Available Balance : rs" + balance);
                System.out.println("Today's Withdrawal : rs" + totalWithdrawn);
                System.out.println("Remaining Daily Limit : rs" + (dailyLimit - totalWithdrawn));

                System.out.println("Enter Withdrawal Amount (0 to Exit):");
                double amount = sc.nextDouble();

                if (amount == 0) {
                    System.out.println("Thank you for using SBI ATM.");
                    break;
                }

                if (amount <= balance) {

                    if (totalWithdrawn + amount <= dailyLimit) {

                        balance = balance - amount;
                        totalWithdrawn = totalWithdrawn + amount;
                        transactionCount++;

                        System.out.println("rs" + amount + " Debited Successfully.");
                        System.out.println("Remaining Balance : rs" + balance);

                    } else {

                        System.out.println("Daily Withdrawal Limit of ₹30000 Exceeded. try after 24 hours");
                    }

                } else {

                    System.out.println("Insufficient Balance.");
                }
            }

            if (transactionCount == 4) {
                System.out.println("\nDaily Transaction Limit Reached.");
                System.out.println("Only 4 withdrawals are allowed per day. you can try tomorrow");
            }

        } else {

            System.out.println("Invalid ATM PIN.");
        }

        sc.close();
    }
}