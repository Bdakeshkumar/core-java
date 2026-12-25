package com.logicalstatements;

import java.util.Scanner;

public class TestLsdemo1 {

	public static void main(String[] args) {

		System.out.println(" ********* Main method Started**********");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age");
		int age=sc.nextInt();
		if(age>=18) {// when there is no curly bracket it considers onlt the next line
			System.out.println("You are eligible for voting and also you can apply for driving licence");
			System.out.println("thank you!!!!");
		}else {
			System.out.println("you are a minor you can not apply for voting and driving licence");
			System.out.println("have a nice day!!!!");

		}
		System.out.println("main method ended");
		sc.close();
	}

}
