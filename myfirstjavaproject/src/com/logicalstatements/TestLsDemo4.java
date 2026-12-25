//24-07-2026
package com.logicalstatements;

import java.util.Scanner;

// WAP to check multiple conditions based on requirements
public class TestLsDemo4 {

	public static void main(String[] args) {

		System.out.println(" main method Started");
		System.out.println("Welcome to Vcube Matrimonial site");

		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter your name:");
		String name = sc.nextLine();
		System.out.println("Welcome mr." + name);

		System.out.println("enter your assets");
		double assets = sc.nextDouble();

		System.out.println("Enter yur salary");
		double salary = sc.nextDouble();

		if (assets >= 50000000.00 && salary >= 2500000.00) {
			System.out.println("Okay lets start the discussion");

			System.out.println("Enter your age");
			int age = sc.nextInt();
			if (age >= 26 && age <= 28) {// NESTEDIF = if in the if
				System.out.println("good to go");

				System.out.println("enter your height");
				float height = sc.nextFloat();

				System.out.println("enter your weight");
				double weight = sc.nextDouble();

				if ((height >= 5.5 && height <= 6.0) && (weight >= 65)) {
					System.out.println("okay will discuss more");

					System.out.println(" do you drink or smoke");
					boolean habitsStatus = sc.nextBoolean();
					if (!habitsStatus) {
						System.out.println("Okay cool!! will discuss more");

						System.out.println("do you have siblings?");
						boolean sibStatus = sc.nextBoolean();

						if (sibStatus) {
							System.out.println("ohh my god!!");

						} else {
							System.out.println("ohh nice !! will meet soon!!");

						}
					} else {
						System.out.println("you can leave for the day");
					}
				} else {
					System.out.println("you must need to go to GYM or you are too short or too height!!");

				}

			} else {
				System.out.println("sorry your age is not matching");
			}
		} else {
			System.out.println(" you can leave for the day");

		}
sc.close();
	}

}
