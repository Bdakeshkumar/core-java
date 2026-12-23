package com.logicalstatements;

import java.util.Scanner;

public class Ages {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your Age");
		int age = sc.nextInt();
		if(age>130||age<0) {
			System.out.println("The age you entered is wrong");
		}else if(age<=7) {
			System.out.println(" Hi kid you are so cute");
		}else if(age<=12) {
			System.out.println("Hi Child Enjoy the Day");
		}else if(age<=19) {
			System.out.println("you are a teenager focus on your study");
		}else if(age<=35) {
			System.out.println("hey young star focus on your career");
		}else if(age<=60) {
			System.out.println("salute to the middle age persons for yor responsibilities");
		}else if(age<=80) {
			System.out.println("namaste senior citizen");
		}else if(age<=130) {
			System.out.println("hatts off to the tremendous experienced person");
		}
	}

}



