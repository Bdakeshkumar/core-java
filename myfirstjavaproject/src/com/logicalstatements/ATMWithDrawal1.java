package com.logicalstatements;

import java.util.Scanner;

public class ATMWithDrawal1 {

    static int correctPin = 5050;
    static double balance = 80000;
    static double dailyLimit = 30000;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("******** WELCOME TO SBI ATM ********");

        System.out.print("Enter Your ATM PIN: ");
        int pin = sc.nextInt();

        if (pin == correctPin) {

            System.out.println("PIN Verified Successfully");

            while (true) {

                System.out.println("\n========= SBI ATM MENU =========");
                System.out.println("1. Balance Check");
                System.out.println("2. Cash Withdrawal");
                System.out.println("3. Exit");
                System.out.print("Enter Your Choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Available Balance : Rs." + balance);
                        break;

                    case 2:

                        int transactionCount = 0;
                        double totalWithdrawn = 0;

                        while (transactionCount < 4) {

                            System.out.println("\nTransaction " + (transactionCount + 1) + " of 4");
                            System.out.println("Available Balance : Rs." + balance);
                            System.out.println("Today's Withdrawal : Rs." + totalWithdrawn);
                            System.out.println("Remaining Daily Limit : Rs." + (dailyLimit - totalWithdrawn));

                            System.out.print("Enter Withdrawal Amount (0 to Exit): ");
                            double amount = sc.nextDouble();

                            if (amount == 0) {
                                break;
                            }

                            if (amount <= balance) {

                                if (totalWithdrawn + amount <= dailyLimit) {

                                    balance = balance - amount;
                                    totalWithdrawn = totalWithdrawn + amount;
                                    transactionCount++;

                                    System.out.println("Rs." + amount + " Debited Successfully.");
                                    System.out.println("Remaining Balance : Rs." + balance);

                                } else {

                                    System.out.println("Daily Withdrawal Limit of Rs.30000 Exceeded.");
                                }

                            } else {

                                System.out.println("Insufficient Balance.");
                            }
                        }

                        if (transactionCount == 4) {
                            System.out.println("\nDaily Transaction Limit Reached.");
                            System.out.println("Only 4 withdrawals are allowed per day.");
                        }

                        break;

                    case 3:
                        System.out.println("Thank you for using SBI ATM.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice. Please Try Again.");
                }
            }

        } else {

            System.out.println("Invalid ATM PIN.");
        }

        sc.close();
    }
}
