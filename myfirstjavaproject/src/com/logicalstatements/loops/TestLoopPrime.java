package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLoopPrime {

	static boolean isPrime(int n) {
		 boolean status=true;
		 if(n<2) {
			 status=false;
		 }
		 for (int i=2; i<n;i++) {
			 if(n%i==0) {
				 status = false;
			 }
		 }
		return status;
	}
	
	
	public static void main(String[] args) {
		System.out.println(" main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		boolean flag = isPrime(n);
		if(flag) {
			System.out.println("the given number is prime Number");
		}else {
			System.out.println("the given number is not a prime number");

		}
	}

}
