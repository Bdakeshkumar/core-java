package com.logicalstatements;

import java.util.Scanner;

public class JobRecruitment {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your name");
		String name=sc.next();
		System.out.println("hello mr."+ name);
		System.out.println("are you grduated?(yes or no)");
		String graduated = sc.next();
		if(graduated.equalsIgnoreCase("yes")) {
			System.out.println(" very good!!");
			System.out.println("what is your percentage in your graduation");
			double percentage=sc.nextDouble();
			if(percentage>=70.0) {
				System.out.println("Great!!!");
				System.out.println("what is your age");
				int age=sc.nextInt();
				if(age>=21&&age<=30) {
					System.out.println(" yeah young man your age is eligible for the job");
					
					System.out.println("Did you cleared your technical test (yes or no)");
				//	boolean technical =sc.nextBoolean();
					String technical=sc.next();
					  if (technical.equalsIgnoreCase("yes")) {
						System.out.println("you are very close");
						System.out.println("what about your interview did you cleared it (yes or no)");
						String interview = sc.next();
						if(interview.equalsIgnoreCase("yes")) {
							System.out.println("thats nice!");
							System.out.println("finally what about background verification did you cleared it? (yes or no)");
							String backgroundTest= sc.next();
							if(backgroundTest.equalsIgnoreCase("yes")) {
								System.out.println("congratulations mr."+ name +" you are selected");
							}else {
								System.out.println("better luck next time mr." + name);
							}
						}else {
							System.out.println("you can leave for the day");
						}
					}else {
						System.out.println(" To get this job you must clear it");
					}
				}else {
					System.out.println("sorry your age is not matching for this job");
				}
			}else {
				System.out.println("you should have at least 70%");
			}
		}else {
			System.out.println("sorry graduation is must for this job");
			sc.close();
		}
	}

}
