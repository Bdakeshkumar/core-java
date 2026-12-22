package com.logicalstatements.loops;

import java.util.Scanner;

public class NumberToName {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of letters in your name:");
		int n = sc.nextInt();

		System.out.println("Enter " + n + " numbers:");

		int i = 1;

		while (i <= n) {

			int num = sc.nextInt();

			if (num >= 1 && num <= 26) {

				char ch = (char) (64 + num);
				System.out.print(ch);

			} else {

				System.out.print("?");
			}

			i++;
		}

		sc.close();
	}
}