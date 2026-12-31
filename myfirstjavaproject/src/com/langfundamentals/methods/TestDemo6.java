package com.langfundamentals.methods;

class Student{
	int sid;
	String sname;
	int age;
	String state;
	String city;
	String street;
	
}
public class TestDemo6 {

	public static void main(String[] args) {

		TestDemo6 t= new TestDemo6();
		System.out.println(t.method());
		System.out.println(t.method1());

	}
	
	double method3() {
		return 0;
	}
	int method() {
		char c='A';
		return c;
	}
	int method1() {
		return 100;
	}
}
