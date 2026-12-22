package com.logicalstatements.loops;

import java.util.Scanner;

public class FactorialUsingRecursion {

	static int fact(int n) {
		if (n == 1) {
			return 1;
		}
		return fact(n - 1) * n;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method Started");
		System.out.println(" enter the number");
		int n = sc.nextInt();

		int fact = fact(n);
		System.out.println("Factorial of a given number " + fact);
	}

}
