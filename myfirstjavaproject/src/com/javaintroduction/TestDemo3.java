package com.javaintroduction;

public class TestDemo3 {

	static TestDemo3 t = new TestDemo3();

	static void method1(int b) {
		System.out.println("static method 1: "+b);
		method2(10);
	}

	static void method2(int a) {
		System.out.println("static method 2: " +a);
		method3();
		t.instance1();
	}

	static void method3() {
		System.out.println("static method 3");
	}

	public static void main(String[] args) {

		System.out.println("welcome to main method");
		method1(20);

	}

	void instance1() {
		System.out.println("instance method 1");
		t.instance2();
	}

	void instance2() {
		System.out.println("instance method 2");
		method3();
	}
}
