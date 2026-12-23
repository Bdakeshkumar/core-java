package com.logicalstatements;

import java.util.Scanner;

public class CheckMultipleOfNumber {

	public static void main(String[] args) {
		int number = 20; // number to check
		int divisor = 4; // divisor
		boolean isMultiple = checkMultiple(number, divisor);
		System.out.println(number + " is a multiple of " + divisor + ": " + isMultiple);
		}

		public static boolean checkMultiple(int num, int div) {
		// Avoid division by zero
		if (div == 0) {
		throw new IllegalArgumentException("Divisor cannot be zero");
		}
		return num % div == 0;
		}
		}