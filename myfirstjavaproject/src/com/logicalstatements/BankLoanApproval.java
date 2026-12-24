package com.logicalstatements;

import java.util.Scanner;

public class BankLoanApproval {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		System.out.println("enter your name");
		String name= sc.next();
		System.out.println("hi mr."+ name);
		System.out.println("how much loan  you want");
		double loan=sc.nextDouble();
		System.out.println(" Enter your salary");
		double sal= sc.nextDouble();
		if(sal>50000) {
			System.out.println("okay thats good");
			System.out.println("enter your credit score");
			int credit=sc.nextInt();
			if(credit<=350) {
				System.out.println("your credit score is poor so i cannot take risk");
			}else if(credit<=500) {
				System.out.println("your credit score is just average");
			}else if(credit<=750) {
				System.out.println("your credit score is good");
			}else if(credit<=900) {
				System.out.println("your credit score is excellent ");
			}else {
				System.out.println("your credit score is invalid");
			}
			System.out.println("how many years of experience do you have");
			int experience=sc.nextInt();
			if(experience>=3) {
				System.out.println("ohh thats great");
				System.out.println("did you submitted your documents for verification(yes/no)");
				String doc=sc.next();
				if(doc.equalsIgnoreCase("yes")) {
					System.out.println(" your loan will be approved shortly");
				}else {
					System.out.println("sorry we cannot provide loan to you");
				}
				}else {
					System.out.println(" you are not eligible and we have trust issues");
				}

		}else {
			System.out.println("sorry you are not eligible for loan");
		}
	}

}
