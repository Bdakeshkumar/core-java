package com.logicalstatements.loops;
//WAP to print 0 to 100 prime number..?
//A prime number is a natural number greater than 1 that has exactly
//Two positive divisors: 1 and itself. this means that a prime number cannot be
import java.util.Scanner;

public class Prime {

	static boolean isPrime(int n) {
		boolean status=true;
		
		if(n==0|| n==1) {
			status=false;
		}
		for (int i = 2; i<n;i++) {
			if(n%i==0) {
				status = false;
			}
		}
		return status;
		
	}

	public static void main(String[] args) {

		System.out.println(" main method started");
		
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enetr a number upto where you want to print");
		int n= sc.nextInt();
		
		for( int i=0; i<=n; i++) {
			if(isPrime(i)) {
				System.out.print(i+ " ");
			}	
		}
		System.out.println("\n main method ended");
	}

}
