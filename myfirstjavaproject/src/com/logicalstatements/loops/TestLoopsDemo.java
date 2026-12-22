package com.logicalstatements.loops;

import java.util.Scanner;
//WAP to print prime numbers
public class TestLoopsDemo {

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

		System.out.println("main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter the limit to print prime numbers");
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
			
			if(isPrime(i)) {
				System.out.println(i);
			}
		}
	}

}
