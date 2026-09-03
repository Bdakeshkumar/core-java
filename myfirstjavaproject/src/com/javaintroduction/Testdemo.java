//date: 9/6/26
package com.javaintroduction;

public class Testdemo {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("main method started");
		System.out.println("Good morning");

		Class.forName("java.lang.System");//generally should be loaded by bootstrap cls loader
		Class.forName("java.lang.String");//class not found exception due to class is not loaded by bootstrap class loader
		Class.forName("java.util.Scanner");
		Class.forName("com.javaintroduction.Welcometo");
		
		Class.forName("com.mysql.cj.jdbc.Driver");//loaded by app cls loader
		
		System.out.println("main method ended");
	}

}
