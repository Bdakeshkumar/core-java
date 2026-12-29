package com.langfundamentals.methods;

import java.util.Scanner;

public class Task3 {

	double squareNumber(double num) {
		double sqr = num * num;
		return sqr;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		Task3 t = new Task3();
		System.out.println(" enter the number");
		double sqr = sc.nextDouble();
		double result = t.squareNumber(sqr);
		System.out.println("  number" + result);

	}

}
