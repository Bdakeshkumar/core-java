package com.langfundamentals.methods;

public class TestDemo2 {

	
	public static void main(String[] args) {

		System.out.println("******main method started******");
		TestDemo2 t = new TestDemo2();
		t.addition();
		t.addition(5,10);
		t.subtraction(100, 50);
		t.multiplication(23, 27);
		t.quotient(50, 5);
		t.remainder(50, 7);
		System.out.println("*********main method ended**********");
	}
	void addition() {
		System.out.println("********instance method*********");
		
	}

	void addition(int a, int b) {
		System.out.println("*******instance method with int args********");
		int sum=a+b;
		System.out.println("sum of two numbers is:" + sum);
	
		
	}
	void subtraction(int a, int b) {
		System.out.println("*********subtraction**********");
		int diff= a-b;
		System.out.println("difference between two numbers is:" + diff);
	
	}
	void multiplication(float a, float b) {
		System.out.println("*********multiplicatin*************");
		double multi=a*b;
		System.out.println("multiplication of  two numbers is:" + multi);

	}
	void quotient(int a, int b) {
		System.out.println("**********Quotient***********");
		int quotient=a/b;
		System.out.println("quotient is:"+ quotient);
	}
	void remainder(int a,int b) {
		System.out.println("**********Remainder************");
		int remainder= a%b;
		System.out.println("the remainder is:"+ remainder);
	}
}
