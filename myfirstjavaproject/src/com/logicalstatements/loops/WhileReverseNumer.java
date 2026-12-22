package com.logicalstatements.loops;

import java.util.Scanner;

// to print reverse of a number
//543--->345
public class WhileReverseNumer {

	static int reverseNumber(int n) {
		int rn =0;								//	45678 % 10 = 8
		int r=0;								// 	45678/10=4567
												//	4567%10=7
		while(n>0) {							//	4567/10=456
			r=n % 10;// 543 % 10--->3			//	456%10=6	
			n=n/10;//543/10--->54	
			rn=rn*10+r;									// 	456/10=45	
		}										// 	45%10=5	
		return rn;								//  45/10=4		
	}											//	4%10=4	
	public static void main(String[] args) { 	//	4/10=0			

		System.out.println(" main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter the number");
		int n = sc.nextInt();
		int reverseNumber=reverseNumber(n);
		
		System.out.println("Reverse Number of a given number:" + reverseNumber);
		
		if(reverseNumber==n) {
			System.out.println("the given number is palindrome");
		}else {
			System.out.println("the given number is not a palindrom");
		}
		System.out.println(" main method ended");

	}

}
