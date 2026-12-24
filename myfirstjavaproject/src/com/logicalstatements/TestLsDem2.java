package com.logicalstatements;

import java.util.Scanner;

// WAP to find the given name can add to the pan details..?
// the name length should not exceed 15 characters.
public class TestLsDem2 {
	public static void main(String [] args) {
		
		System.out.println("**********main method started***********");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your full name?");
		String name=sc.nextLine();
		
		if(name.length()>15) {
			System.out.println("your name is too lengthy, make sure your name should not exceed 15 characters");
	
		}else {
			System.out.println("Thank you your name is adding to pan details");
		}
	}

}
