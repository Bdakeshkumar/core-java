package com.logicalstatements.loops;

import java.util.Scanner;

// WAP to print factors of a given number
//  WAP the given number is perfect or not? the sum of factors of given number=given number
//6->1+2+3=6
// 28-> 1+2+4+7+14=28
public class TestLpDemo3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n = sc.nextInt();

		for (int i = 1; i < n / 2; i++) { // for(int i=1; i<n;i++)
			if (n % i == 0) {
				System.out.print(i + "");
			}
		}
		System.out.println(n);
		sc.close();
	}

}
