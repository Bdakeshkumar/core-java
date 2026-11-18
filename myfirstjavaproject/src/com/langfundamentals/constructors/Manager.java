package com.langfundamentals.constructors;


class Employee {

    int empId;
    String empName;

    Employee() {
        System.out.println("Employee No-Arg Constructor");
    }

    Employee(int empId, String empName) {
        System.out.println("Employee Parameterized Constructor");
        this.empId = empId;
        this.empName = empName;
    }

    void details() {
        System.out.println("Employee ID : " + empId);
        System.out.println("Employee Name : " + empName);
    }
}

public class Manager extends Employee {

    Manager() {
        super();
        System.out.println("Manager No-Arg Constructor");
    }

    Manager(int empId, String empName) {
        super(empId, empName);
        System.out.println("Manager Parameterized Constructor");
    }

    public static void main(String[] args) {

        Manager m1 = new Manager();
        m1.details();

        System.out.println();

        Manager m2 = new Manager(101, "Ramesh");
        m2.details();
    }
}
