package com.logicalstatements.loops;

import java.util.Scanner;

public class Palindrom {
	

	static boolean isPalindrom(int num) {
		
		boolean flag=false;
		int temp=num;
		int rev =0;
		int rem=0;
		while(num>0) {
			rem=num%10;
			num=num/10;
			rev=rev*10+rem;
			// rev =TestLPDemo13.reverseNumber();
		}
	
		if(temp==rev) {
			flag=true;
		}
		return flag;

	}

	public static void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		
		boolean status = isPalindrom(num);
		if(status == true) {
			System.out.println("Given number is palindrom");
		}else {
			System.out.println(" Given number is not a palindrom");
		}
	}

}
