package com.langfundamentals.methods;
import java.util.Scanner;
public class TestDemo4 {
	Scanner sc= new Scanner(System.in);

// return types are necessary to use one method return type as value to another method 
	public static void main(String[] args) {
/*
		System.out.println("main method started");
		TestDemo4 t=new TestDemo4();
		double sal=t.getEmployeesalary();
		double bon=t.getBonus();
		System.out.println("employee salary: " + (sal +bon));
		
		
		
		System.out.println("main method ended");

	}

	double getEmployeesalary() {
		double salary=5000;
		return salary;
	}
	double getBonus() {
		double bonus=2000;
		return bonus;
	}*/
		System.out.println("main method started");
		TestDemo4 t= new TestDemo4();
		/*System.out.println("enter emploee salary");
		double sal=t.employeSalary();
		System.out.println("enter employee bonus");
		double bon=t.employeeBonus();
		System.out.println("employee total income: " + (sal +bon));
		
		
		System.out.println("******Student information:**********");
		System.out.println("Enter you First name:");
		String fname=t.studentInfo();
		System.out.println("Enter you Last name:");
		String lname=t.studentInfo();
		System.out.println("your Full name:"+ fname+" "+lname);

		System.out.println("*********Employee Details*********");
		System.out.println("Enter employee name");
		String ename=t.employeeInfo();
		System.out.println("Enter employee ID");
		String eid=t.employeeInfo();
		System.out.println("Employee name:"+ename);
		System.out.println("Employee ID:"+eid);

		System.out.println("**********Student Marks details**********");
		System.out.println("enter 5 subjects marks marks:");
		int m1=t.studentMarks();
		int m2=t.studentMarks();
		int m3=t.studentMarks();
		int m4=t.studentMarks();
		int m5=t.studentMarks();
		System.out.println("student 5 subject marks are:" +m1+",   "+m2+",   "+m3+",   "+m4+",   "+m5+"");

		System.out.println("**********Student fee details**********");
		System.out.println("Enter student college fee:");
		double clgfee=t.feeDetails();
		System.out.println("college fee:"+clgfee);
		System.out.println("Enter student transport fee:");
		double transport=t.feeDetails();

		System.out.println("Enter student Hostel fee:");
		double hostel=t.feeDetails();

		System.out.println("Enter student Coaching fee:");
		double coaching=t.feeDetails();

		System.out.println("Enter student Expenditure fee:");
		double expenditure=t.feeDetails();

		System.out.println("Enter student Travelling expenses:");
		double travelling=t.feeDetails();
		
		System.out.println("transport fee:"+transport);
		System.out.println("hostel fee:"+hostel);
		System.out.println("coaching fee:"+coaching);
		System.out.println(" expenditure:"+expenditure);
		System.out.println("Travelling expenses:"+travelling);

		System.out.println("*********Enter student internship details**********");
		System.out.println("Enter insternship duration in months");
		int duration=t.internshipDetails();
		System.out.println("Enter insternship  stifund");
		int stifund=t.internshipDetails();
		System.out.println("Enter No.Of student participating");
		int students=t.internshipDetails();
		System.out.println("Enter No.of projects");
		int noofProjects=t.internshipDetails();
		
		System.out.println("Duration:"+duration);
		System.out.println(" Stifund:"+stifund);
		System.out.println("No of students:"+students);
		System.out.println(" no of projects:"+noofProjects);
		
		System.out.println("*********Addition of two numbers**********");
		System.out.println("enter first number");
		double a=t.addtwoNumbers();
		System.out.println("enter second number");
		double b=t.addtwoNumbers();
		System.out.println("addition of two numbers is"+(a+b));
		
		System.out.println("*********subtrction of two numbers**********");
		System.out.println("enter first number");
		double sub1=t.subtwoNumbers();
		System.out.println("enter second number");
		double sub2=t.subtwoNumbers();
		System.out.println("subtraction of two numbers is"+(sub1-sub2));
		
		System.out.println("*********multiplication of two numbers**********");
		System.out.println("enter first number");
		double multi1=t.multwoNumbers();
		System.out.println("enter second number");
		double multi2=t.multwoNumbers();
		System.out.println("multiplication of two numbers is"+(multi1*multi2));
		
		
		System.out.println("*********division of two numbers**********");
		System.out.println("enter first number");
		double div1=t.dividetwoNumbers();
		System.out.println("enter second number");
		double div2=t.dividetwoNumbers();
		System.out.println("Division of two numbers is"+(div1/div2));
		
		
		System.out.println("*********Remainder of two numbers**********");
		System.out.println("enter first number");
		double rem1=t.reminder();
		System.out.println("enter second number");
		double rem2=t.reminder();
		System.out.println("remainder"+(rem1%rem2));*/
		
		System.out.println("*************printing grade**********");
		System.out.println("enter your grade");
		char grade=t.getGrade();
		System.out.println("your grade is:"+ grade);
		
		System.out.println("*************Printing Gender**********");
		System.out.println("enter your gender");
		char gender=t.getGender();
		System.out.println("your grade is:"+ gender);
		
		System.out.println("*************printing Blood Group*********");
		System.out.println("enter your blood group");
		char blood=t.getBloodGroup();
		System.out.println("your blood is:"+ blood);


		
		
		System.out.println("*************Exam Status**********");
		System.out.println("exam result");
		boolean pass=t.getPassStatus();
		System.out.println("your status is:"+ pass);
		
		System.out.println("*************Attendance*********");
		System.out.println("student attendance");
		boolean attend=t.attendanceStatus();
		System.out.println("your attendance is:"+ attend);


		System.out.println("*************exam registration*********");
		System.out.println("student exam registration status");
		boolean reg=t.examRegistrationStatus();
		System.out.println("your registration is:"+ reg);

		System.out.println("*************login status*********");
		System.out.println("login details");
		boolean login=t.loginStatus();
		System.out.println("your login:"+ login);

		
		System.out.println("*************internet connection*********");
		System.out.println("did pay bill?");
		boolean net=t.interNetConnection();
		System.out.println("your connection is:"+ net);

		
		System.out.println("*************hostel availability*********");
		System.out.println("is there any vacancy");
		boolean vacancy=t.attendanceStatus();
		System.out.println("here is the vacancy is:"+ vacancy);

		System.out.println("main method ended");
		
	}
	double employeSalary() {
		double salary=sc.nextDouble();
				return salary;
	}
	double employeeBonus() {
		double bonus=sc.nextDouble();
		return bonus;
	}
	String studentInfo() {
		String name=sc.next();
		return name;
	}
	String employeeInfo() {
		String ename=sc.next();
		return ename;
	}
	int studentMarks() {
		int marks=sc.nextInt();
		return marks;
	}
	double feeDetails() {
		double fee=sc.nextDouble();
		return fee;
	}
	int internshipDetails() {
		int intern=sc.nextInt();
		return intern;
	}
	double addtwoNumbers() {
		double addition=sc.nextDouble();
		return addition;
	}
	double subtwoNumbers() {
		double subtract=sc.nextDouble();
		return subtract;
}
	double multwoNumbers() {
		double multiplication=sc.nextDouble();
		return multiplication;
}
	double dividetwoNumbers() {
		double division=sc.nextDouble();
		return division;
	}
	double reminder() {
		double rem=sc.nextDouble();
		return rem;
	}
	char getGrade() {
		char grade = sc.next().charAt(0);
		return grade;
	}
	char getGender() {
		char gender = sc.next().charAt(0);
		return gender;
	}
	char getBloodGroup() {
		char group = sc.next().charAt(0);
		return group;
	}
	boolean getPassStatus() {
		boolean pass=sc.equals(sc);
		return pass;
	}
	boolean loginStatus() {
		boolean login=sc.equals(sc);
		return login;
	}
	boolean attendanceStatus() {
		boolean attendance=sc.equals(sc);
		return attendance;
	}
	boolean examRegistrationStatus() {
		boolean registered=sc.equals(sc);
		return registered;
	}
	boolean interNetConnection() {
		boolean net=sc.equals(sc);
		return net;
	}
	boolean hostelAvailability() {
		boolean hostel=sc.equals(sc);
		return hostel;
	}
}
