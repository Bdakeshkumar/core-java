package com.langfundamentals;

public class Task5 {
	Integer eno = 101;
	String ename = "raju";
	Integer salary = 5000;
	String hiredate = "03-07-26";
	Integer experience = 5;
	Integer year = 12;
	Integer annual = salary * year;
	Integer bonus = annual / 10;
	Integer month = salary + bonus;
	

	public static void main(String[] args) {
		Task5 t = new Task5();

	}

	{
		System.out.println("annual salary:"+annual);
		System.out.println("bonus:" +bonus);
		System.out.println("month:"+month);
		System.out.println();
		System.out.println();
		System.out.println();

	}
}
