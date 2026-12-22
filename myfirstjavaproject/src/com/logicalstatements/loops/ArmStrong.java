package com.logicalstatements.loops;

import java.util.Scanner;

// WAP to print Armstrong number
//153---> 3digits =>1^3+5^3+3^3
// 370 ---> 3 => 3^3 + 7^3 +0
// 371----> 3  => 3^3 + 7^3 + 1^3
//1634----> 4  => 1^4 + 6^4 + 3^4 + 4^4=1634
//ARMSTRONG NUMBER is a number where the sum of its digits
// raised to the power of the number of digits equals the number itself
public class ArmStrong {
	public static void main(String[] args) {

		System.out.println(" main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a number");
		int num = sc.nextInt();
		
		boolean status = isArmstrong(num);
		if(status) {
			System.out.println("The given number is armstrong ");
		}else {
			System.out.println("The given number is not armstrong ");

		}
	}
	static boolean isArmstrong(int num) {
		boolean status = false;
		int temp=num;
		int sumP=0;
		int r=0;
		
		String str=Integer.toString(num);//153
		int digitCount=str.length();
		//System.out.println(Math.pow(2, 3));
		while (num>0) {
			r=num % 10;
			num=num / 10;// 153
		//	sumP=sumP + r*r*r;  it is only valid for 3 digits
			sumP=(int)(sumP + Math.pow(r, digitCount));
			
		}
		if(sumP==temp) {
			status=true;
		}
		return status;
	}

}
