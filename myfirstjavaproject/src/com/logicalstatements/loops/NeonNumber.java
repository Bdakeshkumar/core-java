package com.logicalstatements.loops;

import java.util.Scanner;

public class NeonNumber {
	
	static void neon(int n) {
		int temp=n;
		int r=0;
		n=n*n;
		int sum=0;
		
		while (n>0) {
			r=n%10;
			n=n/10;
			sum=sum+r;
		}
		System.out.println(sum);
		if (temp==sum) {
			System.out.println(" the given number is neon");
		}else {
			System.out.println("The given number is not a neon number");
		}
		
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println(" Enter the Number");
		int n = sc.nextInt();
		
		neon(n);
	}

}
