package com.logicalstatements.loops;

import java.util.Scanner;


class StrongNumber {
    // Recursively calculate factorial of a digit
    static int factorial(int n) {
        // Base case
        if (n <= 1)
            return 1;

        return n * factorial(n - 1);
    }

    static boolean isStrong(int n) {
        // Keep a copy of the original number
        int original = n;

        int sum = 0;

        // Process every digit of the number
        while (n > 0) {
            int digit = n % 10;

            // Add factorial of current digit
            sum += factorial(digit);

            n /= 10;
        }

        // A number is Strong if the sum of
        // factorials of its digits equals itself
        return sum == original;
    }

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println();
       int n = sc.nextInt();
        System.out.print(isStrong(n) ? "true" : "false");
    }
}