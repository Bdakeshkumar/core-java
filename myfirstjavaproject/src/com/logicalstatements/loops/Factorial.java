package com.logicalstatements.loops;
//WAP to find factorial of a number
import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {

		System.out.println(" main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();//use long for higher number
		int fact = findFactorial(n);
		 
		System.out.println("factorial of a given number " + fact);
		
	}

	private static int findFactorial(int n) {
		int fact=1;
		
		for( int i=n; i>=1;i--) {
			fact=fact*i;
		}
		return fact;
		
	}
}
