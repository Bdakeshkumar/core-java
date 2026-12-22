package com.logicalstatements.loops;

import java.util.Scanner;

public class Magic {

    // Method to find sum of digits
    static int sumOfDigits(int num) {

        int sum = 0;

     while (num > 0) {
            sum = sum + (num % 10);
            num = num / 10;
        }

        return sum;
    }

    // Method to check magic number
    static boolean isMagicNumber(int num) {

        while (num > 9) {
            num = sumOfDigits(num);
        }

        return num == 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (isMagicNumber(num)) {
            System.out.println(num + " is a Magic Number.");
        } else {
            System.out.println(num + " is Not a Magic Number.");
        }

        sc.close();
    }
}
