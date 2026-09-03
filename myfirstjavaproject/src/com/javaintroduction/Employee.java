package com.javaintroduction;

public class Employee {

	int empId;
	String empName;
	int empSalary;
	String empDept;
	public static void main(String[] args) {

		Employee e = new Employee();
		System.out.println("-----Employee Details----");
		e.empId = 100;
		e.empName = "raju";
		e.empSalary = 10000;
		e.empDept = "Hardware";
		System.out.println(e.empId);
		System.out.println(e.empName);
		System.out.println(e.empSalary);
		System.out.println(e.empDept);
	}

}
