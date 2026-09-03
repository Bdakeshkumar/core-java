package com.javaintroduction;

public class Basic {
	static Basic b = new Basic();
	
	static void method2() {
		System.out.println("i am static method");
	}
	
	static {
		
		System.out.println("Static block1");
		
	
	}

	public static void main(String[] args) {

		System.out.println("main method Started");
		method2();
		
		
		System.out.println("main method Ended");
	}

	// instance method
	{
		System.out.println("instance block1");
	
	}
	
}


