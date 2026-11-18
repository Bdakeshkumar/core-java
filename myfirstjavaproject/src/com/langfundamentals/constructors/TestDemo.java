package com.langfundamentals.constructors;

public class TestDemo {
	int stdId;
	String stdName;

	TestDemo(){
		System.out.println(" no arg constructor called");
		
	}
	TestDemo(int stdId, String stdName){
		System.out.println("parametrized constructor called");
	this.stdId=stdId;
	this.stdName=stdName;
	
	
	}
	public static void main(String[] args) {
		System.out.println("main method started");

		TestDemo t= new TestDemo();
		t.stdId=102;
		t.stdName="rakesh";
		t.show();
		TestDemo  t1=new TestDemo(101,"dakesh");
		t1.show();
	}
	void show() {
		System.out.println("Student ID:"+ stdId);
		System.out.println("Student Name:"+ stdName);
	}

}
