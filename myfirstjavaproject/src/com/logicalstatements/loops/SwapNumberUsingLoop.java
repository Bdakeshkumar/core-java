package com.logicalstatements.loops;

import java.util.Scanner;

public class SwapNumberUsingLoop {

	
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int original=num;
		
		// finding last digit
		int lastDigit=num%10;
		int digits = 0;
		//count no.of digits
		int temp=num;
		
		while(temp>0) {
			digits++;
			temp=temp/10;
		}
		

		//Find divisor (10^(digits-1))
	int divisor=1;
	
	for( int i=1;i<digits;i++) {
		divisor=divisor*10;
	}
	//Finding first digit
	int firstDigit=num/divisor;
	
	// find middle part
	int middle=(num%divisor)/10;
	//form the swapped number
	int result= lastDigit* divisor + middle*10 + firstDigit;
	System.out.println("original number: " + original);
	System.out.println("Swapped number is: "+ result);
	
	}
}









