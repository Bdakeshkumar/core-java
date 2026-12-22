package com.logicalstatements.loops;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int sum=0;
		int r=0;
		
		while(n>0) {
			r = n % 10;//123 % 10--->3, 12 % 10--->2, 1 % 10--->1
			n= n/10;// 123/10--> 12,,12/10--->1,1/10-->0
			sum=sum+r;
		}
		System.out.println("sum of all the digits:" + sum);
		
	}

}
