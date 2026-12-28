package com.logicalstatements;

import java.util.Scanner;

//WAP to find calculated result based on the inputs
public class TestLSDemo9 {

	public static void main(String[] args) {

		System.out.println("main method Started");
		String yn=" ";
	do {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a first number");
		int a = sc.nextInt();
		System.out.println(" enter second number");
		int b = sc.nextInt();

		System.out.println(" enter a symbol to calculate like + - * / %");
		String symbol = sc.next();

		double result = 0;

		// Cannot switch on a value of type double. Only convertible int values, strings
		// or enum variables are permitted
		// switch(5.6) {
		switch (symbol) {
		case "+" -> result = a + b;
		case "-" -> result = a - b;
		case "*" -> result = a * b;
		case "/" -> result = a / b;
		case "%" -> result = a % b;
		default ->{
			result=0;
			System.out.println("invalid sysmbol to proceed");
		}
		}
	System.out.println("Result is:" + result);
	System.out.println("Do you want to continue click Y for Yes and N for exit");
	yn=sc.next();
	}while(yn.equalsIgnoreCase("y"));
	System.out.println("EXIT");
	}

}
