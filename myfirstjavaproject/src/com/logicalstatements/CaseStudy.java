//Case Study 20 multiple choice questions using if
package com.logicalstatements;

import java.util.Scanner;

public class CaseStudy {

	public static void main(String[] args) {
	


		        Scanner sc = new Scanner(System.in);

		        int attempted = 0;
		        int marks = 0;

		        System.out.println("******** ONLINE EXAM ********");
		        System.out.println("Enter:");
		        System.out.println("1 = Correct Answer");
		        System.out.println("0 = Incorrect Answer");
		        System.out.println("-1 = Question Not Attempted");

		        // Question 1
		        System.out.print("Question 1: ");
		        int q1 = sc.nextInt();
		        if (q1 == 1) {
		            attempted++;
		            marks++;
		        } else if (q1 == 0) {
		            attempted++;
		        }

		        // Question 2
		        System.out.print("Question 2: ");
		        int q2 = sc.nextInt();
		        if (q2 == 1) {
		            attempted++;
		            marks++;
		        } else if (q2 == 0) {
		            attempted++;
		        }

		        // Question 3
		        System.out.print("Question 3: ");
		        int q3 = sc.nextInt();
		        if (q3 == 1) {
		            attempted++;
		            marks++;
		        } else if (q3 == 0) {
		            attempted++;
		        }

		        // Question 4
		        System.out.print("Question 4: ");
		        int q4 = sc.nextInt();
		        if (q4 == 1) {
		            attempted++;
		            marks++;
		        } else if (q4 == 0) {
		            attempted++;
		        }

		        // Question 5
		        System.out.print("Question 5: ");
		        int q5 = sc.nextInt();
		        if (q5 == 1) {
		            attempted++;
		            marks++;
		        } else if (q5 == 0) {
		            attempted++;
		        }

		        // Question 6
		        System.out.print("Question 6: ");
		        int q6 = sc.nextInt();
		        if (q6 == 1) {
		            attempted++;
		            marks++;
		        } else if (q6 == 0) {
		            attempted++;
		        }

		        // Question 7
		        System.out.print("Question 7: ");
		        int q7 = sc.nextInt();
		        if (q7 == 1) {
		            attempted++;
		            marks++;
		        } else if (q7 == 0) {
		            attempted++;
		        }

		        // Question 8
		        System.out.print("Question 8: ");
		        int q8 = sc.nextInt();
		        if (q8 == 1) {
		            attempted++;
		            marks++;
		        } else if (q8 == 0) {
		            attempted++;
		        }

		        // Question 9
		        System.out.print("Question 9: ");
		        int q9 = sc.nextInt();
		        if (q9 == 1) {
		            attempted++;
		            marks++;
		        } else if (q9 == 0) {
		            attempted++;
		        }

		        // Question 10
		        System.out.print("Question 10: ");
		        int q10 = sc.nextInt();
		        if (q10 == 1) {
		            attempted++;
		            marks++;
		        } else if (q10 == 0) {
		            attempted++;
		        }

		        // Question 11
		        System.out.print("Question 11: ");
		        int q11 = sc.nextInt();
		        if (q11 == 1) {
		            attempted++;
		            marks++;
		        } else if (q11 == 0) {
		            attempted++;
		        }

		        // Question 12
		        System.out.print("Question 12: ");
		        int q12 = sc.nextInt();
		        if (q12 == 1) {
		            attempted++;
		            marks++;
		        } else if (q12 == 0) {
		            attempted++;
		        }

		        // Question 13
		        System.out.print("Question 13: ");
		        int q13 = sc.nextInt();
		        if (q13 == 1) {
		            attempted++;
		            marks++;
		        } else if (q13 == 0) {
		            attempted++;
		        }

		        // Question 14
		        System.out.print("Question 14: ");
		        int q14 = sc.nextInt();
		        if (q14 == 1) {
		            attempted++;
		            marks++;
		        } else if (q14 == 0) {
		            attempted++;
		        }

		        // Question 15
		        System.out.print("Question 15: ");
		        int q15 = sc.nextInt();
		        if (q15 == 1) {
		            attempted++;
		            marks++;
		        } else if (q15 == 0) {
		            attempted++;
		        }

		        // Question 16
		        System.out.print("Question 16: ");
		        int q16 = sc.nextInt();
		        if (q16 == 1) {
		            attempted++;
		            marks++;
		        } else if (q16 == 0) {
		            attempted++;
		        }

		        // Question 17
		        System.out.print("Question 17: ");
		        int q17 = sc.nextInt();
		        if (q17 == 1) {
		            attempted++;
		            marks++;
		        } else if (q17 == 0) {
		            attempted++;
		        }

		        // Question 18
		        System.out.print("Question 18: ");
		        int q18 = sc.nextInt();
		        if (q18 == 1) {
		            attempted++;
		            marks++;
		        } else if (q18 == 0) {
		            attempted++;
		        }

		        // Question 19
		        System.out.print("Question 19: ");
		        int q19 = sc.nextInt();
		        if (q19 == 1) {
		            attempted++;
		            marks++;
		        } else if (q19 == 0) {
		            attempted++;
		        }

		        // Question 20
		        System.out.print("Question 20: ");
		        int q20 = sc.nextInt();
		        if (q20 == 1) {
		            attempted++;
		            marks++;
		        } else if (q20 == 0) {
		            attempted++;
		        }

		        double percentage = (marks / 20.0) * 100;

		        System.out.println("\n******** RESULT ********");
		        System.out.println("Total Attempted Questions : " + attempted);
		        System.out.println("Total Marks Scored        : " + marks);
		        System.out.println("Percentage                : " + percentage + "%");

		        sc.close();
	}
}
