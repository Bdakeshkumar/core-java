package com.logicalstatements;

import java.util.Scanner;

public class MobileRecharge {

    static double walletBalance = 1000.00;

    // Method to validate mobile number
    static boolean validateMobile(String mobile) {
        return mobile.matches("[6-9][0-9]{9}");
    }

    // Method to validate recharge plan
    static boolean validatePlan(int plan) {

        if (plan == 199 || plan == 299 || plan == 399 || plan == 499) {
            return true;
        } else {
            return false;
        }
    }

    // Method to perform recharge
    static void recharge(int plan) {

        walletBalance = walletBalance - plan;

        System.out.println("\nRecharge Successful");
        System.out.println("Recharge Amount : ₹" + plan);
        System.out.println("Remaining Wallet Balance : ₹" + walletBalance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("******** MOBILE RECHARGE SYSTEM ********");

        System.out.println("Enter Mobile Number:");
        String mobile = sc.next();

        if (validateMobile(mobile)) {

            System.out.println("Valid Mobile Number");

            System.out.println("\nAvailable Recharge Plans");
            System.out.println("199");
            System.out.println("299");
            System.out.println("399");
            System.out.println("499");

            System.out.println("\nEnter Recharge Plan:");
            int plan = sc.nextInt();

            if (validatePlan(plan)) {

                System.out.println("Recharge Plan is Available");

                if (walletBalance >= plan) {

                    recharge(plan);

                } else {

                    System.out.println("Insufficient Wallet Balance");
                }

            } else {

                System.out.println("Invalid Recharge Plan");
            }

        } else {

            System.out.println("Invalid Mobile Number");
            System.out.println("Mobile number must contain 10 digits and should start with 6, 7, 8 or 9.");
        }

        sc.close();
    }
}