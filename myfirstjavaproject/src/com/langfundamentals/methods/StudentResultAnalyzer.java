package com.langfundamentals.methods;

import java.util.Scanner;

public class StudentResultAnalyzer {
	

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		StudentResultAnalyzer s = new StudentResultAnalyzer();
		System.out.println("enter marks of 5 subjects");
		System.out.println("enter M1 marks ");
		int m1 = sc.nextInt();
		System.out.println("enter M2 marks ");
		int m2 = sc.nextInt();
		System.out.println("enter M3 marks ");
		int m3 = sc.nextInt();
		System.out.println("enter M4 marks ");
		int m4 = sc.nextInt();
		System.out.println("enter M5 marks ");
		int m5 = sc.nextInt();
		
		int total = s.calculateTotal(m1, m2, m3, m4, m5);
		
		double percentage = s.calculatePercentage(total);
		double average = s.calculateAverage(total);
		
		System.out.println("***********student result*******");

		System.out.println("total marks" + total);
		System.out.println("percentage" + percentage + "%");
		System.out.println("average marks" + average);
		sc.close();

	}
	int calculateTotal(int m1, int m2, int m3, int m4, int m5) {

		return m1 + m2 + m3 + m4 + m5;
	}

	double calculatePercentage(int total) {
	    return (total / 500.0) * 100;
	}

	double calculateAverage(int total) {
	    return total / 5.0;
	}
}
