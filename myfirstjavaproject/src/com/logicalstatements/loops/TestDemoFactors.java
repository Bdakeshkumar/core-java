package com.logicalstatements.loops;
// factors of a number
import java.util.Scanner;

public class TestDemoFactors {

	static void findFactors(int n) {
		for (int i=1;i<n;i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
			}
		}
	}
	
	
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number");
		int n= sc.nextInt();
		findFactors(n);
	}
}
