package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to print 10 Fibonacci series values
public class FibonacciSeries {

	public static void main(String[] args) {
		System.out.println("main method started");
		int n1=0;
		int n2=1;
		int n3=0;
		Scanner sc = new Scanner(System.in);
		System.out.println(" how many vakues you want to print");
		int n = sc.nextInt();
		System.out.println(n1 + " " + n2);//0 1
		for(int i=1; i<=n;i++) {
			n3=n1+n2;//1
			System.out.println(" " + n3);
			n1=n2;
			n2=n3;
		}
	}

}
