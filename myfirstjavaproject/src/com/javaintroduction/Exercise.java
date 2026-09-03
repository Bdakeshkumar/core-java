package com.javaintroduction;

public class Exercise {

	static void hello() {

		System.out.println("static method hello");
		hi();
	}
	static void hi() {

		System.out.println("static method hi");
		greetings();
	
	}
	static void greetings()
	{
		System.out.println("greetings to you");
		
	}

	public static void main (String[] args) 
	
	{
		System.out.println("main method started");
		Exercise e = new Exercise();
		e.play();
		hello();
		System.out.println("main method ended");
	}
	
	void play()
	{
		System.out.println("instance method");
		
		hello();
	}
}