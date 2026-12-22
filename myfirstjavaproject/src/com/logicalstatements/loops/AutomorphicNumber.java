package com.logicalstatements.loops;

import java.util.Scanner;

public class AutomorphicNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n = sc.nextInt();

        int temp = n;
        int count = 0;

        // Count number of digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int square = n * n;

        // Calculate 10^count
        int power = 1;

        for (int i = 1; i <= count; i++) {
            power = power * 10;
        }

        // Check last digits
        if (square % power == n) {
            System.out.println(n + " is an Automorphic Number");
        } else {
            System.out.println(n + " is not an Automorphic Number");
        }

        sc.close();
    }
}