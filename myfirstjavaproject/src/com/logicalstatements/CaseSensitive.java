package com.logicalstatements;

import java.util.Scanner;

public class CaseSensitive {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		System.out.println("enter the character");
		char ch= sc.next().charAt(0);
		if(ch>='A'&&ch<='Z' ) {
			System.out.println(ch + " is upper case ");
		}else if(ch>='a'&&ch<='z' ) {
			System.out.println(ch + " is lower case ");
		}else {
			System.out.println("the input you entered is not a character");
		}
	}

}
