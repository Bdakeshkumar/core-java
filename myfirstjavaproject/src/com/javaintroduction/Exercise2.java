package com.javaintroduction;

public class Exercise2 {

	static void hello()
	{
		System.out.println("static method");
		hi();
	}
	
	static void hi()
	{
		System.out.println("static method2");
		play();

	}
	
	static void play()
	{
		System.out.println("static method3");
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Exercise2 ex = new Exercise2 ();
		ex.dance();
		ex.cry();
		ex.smile();
		hello();
	}
	void dance()
	{
		System.out.println("instance method");
		hello();
		cry();
		smile();
	}

	void cry()
	{
		System.out.println("instance method2");
	}
	void smile()
	{
		System.out.println("instance method3");
	}
}
