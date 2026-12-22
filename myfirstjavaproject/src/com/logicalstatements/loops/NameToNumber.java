package com.logicalstatements.loops;

import java.util.Scanner;

public class NameToNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your name:");
		String name = sc.next().toUpperCase();

		int i = 0;

		while (i < name.length()) {

			char ch = name.charAt(i);

			int number = ch - 64;

			System.out.print(number + " ");

			i++;
		}

		sc.close();
	}
}
