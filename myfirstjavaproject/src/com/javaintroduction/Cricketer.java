package com.javaintroduction;

public class Cricketer {

	//initialization
	static int countryId=91;
	static String countryName="India";

	public static void main(String[] args) {

		System.out.println("welcome to cricket stadium");
		
		//accessing the static data directly
		System.out.println(countryId);
		System.out.println(countryName);
		
		//accessing the static data using class
		System.out.println(Cricketer.countryId);
		System.out.println(Cricketer.countryName);
	}
	// static block
static {
	System.out.println("Welcome to JVM programming");
}
}
