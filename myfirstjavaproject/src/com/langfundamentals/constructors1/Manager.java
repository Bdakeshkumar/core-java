package com.langfundamentals.constructors1;

		class Employee {
		    int empId;
		    String empName;
		    double salary;

		    // Parent Constructor
		    Employee(int id, String name, double sal) {
		        this.empId = id;
		        this.empName = name;
		        this.salary = sal;
		        System.out.println("Employee parameterised constructor called");
		    }

		    void displayEmployee() {
		        System.out.println("ID: " + empId + " Name: " + empName + " Salary: " + salary);
		    }
		}

		class Manager extends Employee {
		    String department;

		    // Child Constructor passing 3 values to Parent and 1 to local field
		    Manager(int id, String name, double sal, String dept) {
		        super(id, name, sal); // Calls Parent constructor
		        this.department = dept;
		        System.out.println("Manager parameterised constructor called"); 
		    }

		    void displayManagerInfo() {
		        displayEmployee(); // Calling parent method directly
		        System.out.println("Department: " + department);
		    }

		    public static void main(String[] args) {
		        System.out.println("Main method started from Manager"); 
		        Manager m1 = new Manager(101, "Vishnu", 50000.0, "IT");
		        m1.displayManagerInfo(); 
		  
	}

}
