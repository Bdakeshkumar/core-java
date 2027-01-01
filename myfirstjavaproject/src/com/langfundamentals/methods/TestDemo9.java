package com.langfundamentals.methods;

// system is class from java.lang package
//out is a static reference variable of printStream class
// Println is a method from printStream class
// so if we want to call out we need to use class name
// so we called as system.out
//out is a reference variable of PrintStream class
// So we are calling system.out.println

//in PrintStream class 10 println methods are there  to print
// and 9 printStream methods
public class TestDemo9 {
	static String name="Dakesh";
	public static void main(String[] args) {
		System.out.println(TestDemo9.name.length());
	}

}
