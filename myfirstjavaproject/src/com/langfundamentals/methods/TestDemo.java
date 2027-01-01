//date:3-7-26
package com.langfundamentals.methods;

//No Return Type + No Arguments
public class TestDemo {

	static void show() {
		System.out.println("show method called");
	}
	public static void main(String[] args) {

		System.out.println("main method started");
		TestDemo t = new TestDemo();
		t.welcome();
		show();
		System.out.println("main method ended");

	}

	void welcome() {
		System.out.println("welcome method called");
	}
	{
		System.out.println("hi dakesh");
	}
	
	static {
		System.out.println("hare krishna");
	}
	static {
		System.out.println("Radhe Radhe");
	}
	
}
