package com.logicalstatements.loops;

import java.util.Scanner;

public class Factors {

	static void factors(int num) {
		for (int i=1;i<num/2;i++) {
			if(num % i==0) {
				System.out.println(i + " ");
			}
		}System.out.println(num);
	}
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" ente the number");
		int num = sc.nextInt();
		Factors.factors(num);
		
	}
}
