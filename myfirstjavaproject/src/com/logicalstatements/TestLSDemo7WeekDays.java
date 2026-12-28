package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo7WeekDays {

	public static void main(String[] args) {
		System.out.println(" main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter the day number");
		int day=sc.nextInt();
		switch(day) {// from java 10 break is removed
		
		// when we want to give multiple statement use blocks
		case 1 ->{
			System.out.println("sunday is Fun day");
			System.out.println(" enjoy the day");
		}
		case 2 -> System.out.println("Monday is Fresh day");
		case 3 -> System.out.println("Tuesday is devotional day");
		case 4 -> System.out.println("wednesday week day");
		case 5 -> System.out.println("Thursday is boring day");
		case 6 -> System.out.println("Friday is movie day");
		case 7 -> System.out.println("Saturday is week end");
		default -> System.out.println("Invalid entry");
		}
	}

}
