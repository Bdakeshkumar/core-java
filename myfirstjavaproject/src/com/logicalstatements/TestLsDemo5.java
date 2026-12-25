package com.logicalstatements;

import java.util.Scanner;

public class TestLsDemo5 {

	public static void main(String[] args) {
		System.out.println("welcome to Vcube process");
		Scanner sc = new Scanner(System.in);

		System.out.println("are you attending daily classes..?");
		boolean dcStatus = sc.nextBoolean();

		System.out.println("Attendance Percentage..?");
		double attendance = sc.nextDouble();

		System.out.println("are you attending weekly test..?");
		boolean wtStatus = sc.nextBoolean();

		System.out.println("what is the marks percentage..?");
		double marks = sc.nextDouble();

		System.out.println("are you attending mock interviews?");
		boolean mockStatus = sc.nextBoolean();

		System.out.println("how many mock interviews do you attended..?");
		int mockattendance = sc.nextInt();

		if (dcStatus && attendance >= 80 && wtStatus && marks >= 50.00 && mockStatus && mockattendance > 95) {
			System.out.println("Job guarantee");
		} else {
			System.out.println("god will save you");
		}
	}
}
