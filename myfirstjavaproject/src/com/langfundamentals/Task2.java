package com.langfundamentals;

public class Task2 {
	
	String studentName;
	int age;
	int salary;
	int rollNumber;

	public static void main(String[] args) {
		Task2 t= new Task2();
		t.studentName= "raju";
		t.age= 20;
		t.salary=200000;
		t.rollNumber=001;
		
		System.out.println("student name :" + t.studentName);
		System.out.println("student age :"+ t.age);
		System.out.println("salary:" + t.salary);
		System.out.println("roll number:" + t.rollNumber);
		
		int Class= 10;
		System.out.println(Class);

	}

}

