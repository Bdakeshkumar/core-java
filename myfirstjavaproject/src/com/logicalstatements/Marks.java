package com.logicalstatements;

import java.util.Scanner;//ctrl + shift + O

public class Marks {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println(" enter no.of subjects");
		String subjects = sc.toString();
		System.out.println(" Enter subject 1 marks");
		int sub1 = sc.nextInt();
		System.out.println(" Enter subject 2 marks");
		int sub2 = sc.nextInt();
		System.out.println(" Enter subject 3 marks");
		int sub3 = sc.nextInt();
		System.out.println(" Enter subject 4 marks");
		int sub4 = sc.nextInt();
		System.out.println(" Enter subject 5 marks");
		int sub5 = sc.nextInt();

		int totalmarks = (sub1 + sub2 + sub3 + sub4 + sub5);
		System.out.println("total marks= " + totalmarks);

		double percentage = (totalmarks / 100) * 100;
		System.out.println(" your percentage is :" + percentage);

		char grade;
		if (percentage > 90) {
			grade = 'A';
		} else if (percentage > 80) {
			grade = 'B';
		} else if (percentage > 70) {
			grade = 'C';
		} else if (percentage > 60) {
			grade = 'D';
		} else {
			grade = 'F';
		}
		System.out.println("**********result**********");
		System.out.println("total marks:" + totalmarks);
		System.out.println("total percentage:" + percentage);
		System.out.println("your grade is:" + grade);
	}

}
