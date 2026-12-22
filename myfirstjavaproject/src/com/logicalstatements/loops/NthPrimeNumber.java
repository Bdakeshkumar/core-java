package com.logicalstatements.loops;

import java.util.Scanner;

public class NthPrimeNumber {

    // Method to check whether a number is prime or not
    static boolean isPrime(int num) {

        boolean status = true;

        if (num < 2) {
            status = false;
        }

        for (int i = 2; i < num; i++) {

            if (num % i == 0) {
                status = false;
                break;
            }
        }

        return status;
    }

    // Method to print the nth prime number
    static void printNthPrime(int n) {

        int count = 0;
        int number = 2;

        while (true) {

            if (isPrime(number)) {

                count++;

                if (count == n) {

                    System.out.println("\n" + n + "th Prime Number is : " + number);
                    break;
                }
            }

            number++;
        }
    }

    public static void main(String[] args) {

        System.out.println("******** Main Method Started ********");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter which Prime Number you want: ");
        int n = sc.nextInt();

        printNthPrime(n);

        System.out.println("******** Main Method Ended ********");

        sc.close();
    }
}