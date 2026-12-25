package com.logicalstatements;

import java.util.Scanner;

// WAP to print grade of the student based on his marks
public class TestLsDemo3 {

	public static void main(String[] args) {
		System.out.println("****** main method Started**********");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your percentage");
		double percentage=sc.nextDouble();
		
		char grade=0;
		if(percentage>100||percentage<0) {
			System.out.println(" your marks are invalid");
		}
		else if(percentage>=90) {
			System.out.println("your grade is A");
		}else if(percentage>=80){
			System.out.println("your grade is B");
		}else if(percentage>70){
			System.out.println("your grade is C");
		}else if(percentage>60){
			System.out.println("your grade is D");
		}else if(percentage>50){
			System.out.println("your grade is E");
		}else {
			System.out.println("your grade is F");
		}
	}

}
