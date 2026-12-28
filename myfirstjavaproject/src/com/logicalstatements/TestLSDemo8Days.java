package com.logicalstatements;

import java.util.Scanner;

// Based on the day we need to give the description
public class TestLSDemo8Days {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a day:");
		String day=sc.next().toUpperCase();
		
		switch(day) {
		case "SUNDAY" -> System.out.println("Fun day");
		case "MONDAY" -> System.out.println(" Lazy Day");
		case "TUESDAY","WEDNESDAY","THURSDAY" -> System.out.println("Routine day");
		case "FRIDAY" -> System.out.println("movie day");
		case "SATURDAY" -> System.out.println("week end");

		}sc.close();
	}

}
