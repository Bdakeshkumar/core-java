package com.langfundamentals.operators;

public class UnaryOperators {

	public static void main(String[] args) {

		int a=200;
		int b=300;
		int max=(a>b?a:b);
		System.out.println("maximum number is: " +max);
		int c=500;
		int largest=(a>b)?(a>c?a:c):(b>c?b:c);
		System.out.println("largest number is: "+ largest);

	}

}
