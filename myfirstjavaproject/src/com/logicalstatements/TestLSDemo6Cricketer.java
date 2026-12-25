package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo6Cricketer {
//WAP to print the cricketer info based on the jersey number
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the cricketer jersey number");
		int jerseyNo=sc.nextInt();
		switch(jerseyNo){
		
		case 18:
			System.out.println("Virat Kohli");
			System.out.println("The Aggressive Cricketer");
			System.out.println("king Kohli");
			break;
			
		case 7:
			System.out.println("Mahendra sing dhoni");
			System.out.println("captain cool");
			break;
		case 45:
			System.out.println("Rohit Sharma");
			System.out.println("Captain cool");
			break;
			default:
			System.out.println("Invalid entry");
		}
		sc.close();
	}

}
