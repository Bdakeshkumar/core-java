package com.logicalstatements;

import java.util.Scanner;

public class CheckNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		if(num>0) {
			System.out.println("the entered number is postive "+num );
		}else if(num<0) {
			System.out.println("the entered number is negative "+num );
		}else {
			System.out.println("the entered number is zero");
		}
	}

}
