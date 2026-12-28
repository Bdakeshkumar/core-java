package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo11 {

	 static String getGradeDetails(String grade) {
		String gradeDetails=switch(grade) {
	
		case"A" -> { 
			System.out.println("A grade = 90% ");
			yield "excellent";
		}
		case"B" -> { 
			System.out.println("B grade = 80% ");
			yield "Good";
		}case"C" -> { 
			System.out.println("C grade = 70% ");
			yield "AVG";
		}case"D" -> { 
			System.out.println("D grade = 60% ");
			yield "ok";
		}case"E" -> { 
			System.out.println("E grade = 50% ");
			yield "passed";
		}
		default -> "Fail";
		};
		return gradeDetails;
	}
	public static void main(String[] args) {

		System.out.println(" main method started");
		Scanner sc=new Scanner(System.in);
		
		System.out.println(" enter your grade");
		String grade=sc.next();
		
		 String details=getGradeDetails(grade);
		 System.out.println("Grade details:" + details);
	}

}
