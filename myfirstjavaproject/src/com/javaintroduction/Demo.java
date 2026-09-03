package com.javaintroduction;

public class Demo {


	static {
		
		Demo obj = new Demo();
		System.out.println("good morning");
	}
	public static void main(String[] args) {
 
		System.out.println("welcome to main method");
		
	}

	{
		System.out.println("instance block");
	}
}
