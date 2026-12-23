package com.logicalstatements;

import java.util.Scanner;

public class CaseStudy1 {

	public static void main(String[] args) {
		
	


		        Scanner sc = new Scanner(System.in);

		        int attempted = 0;
		        int marks = 0;

		        System.out.println("Online Examination");
		        System.out.println("Enter response for each question:");
		        System.out.println("1 = Correct");
		        System.out.println("0 = Incorrect");
		        System.out.println("-1 = Not Attempted");

		        for (int i = 1; i <= 20; i++) {

		            System.out.print("Question " + i + ": ");
		            int answer = sc.nextInt();

		            if (answer == 1) {
		                attempted++;
		                marks++;
		            } 
		            else if (answer == 0) {
		                attempted++;
		            } 
		            else if (answer == -1) {
		                continue;
		            } 
		            else {
		                System.out.println("Invalid Input! Enter only 1, 0 or -1.");
		                i--;
		            }
		        }

		        double percentage = (marks / 20.0) * 100;

		        System.out.println("\n******** RESULT ********");
		        System.out.println("Total Attempted Questions : " + attempted);
		        System.out.println("Total Marks Scored        : " + marks);
		        System.out.println("Percentage               : " + percentage + "%");

		        sc.close();
		    }

}
