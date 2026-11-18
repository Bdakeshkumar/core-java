package com.langfundamentals.constructors;
import java.util.Scanner;
public class Student {
	int sid;
	String sname;
	String college;
	long phone;
	double fee;
	
	// no arg constructor
	Student(){
		System.out.println("no arg constructor");
	}
	Student(int sid,String sname,String college,int phone,double fee){
		System.out.println("constructor with arguments");
		
	}

	public static void main(String[] args) {

		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		Student s = new Student();
		System.out.println("enter student details");
		System.out.println("enter sid");
		int sid=sc.nextInt();
		System.out.println("sid is:"+ sid);
		System.out.println("enter sname");
		String sname=sc.next();
		System.out.println("sid is:"+ sname);

		System.out.println("enter college name");
		String college=sc.next();
		System.out.println("sid is:"+ college);

		System.out.println("enter phone number");
		int phone=sc.nextInt();
		System.out.println("sid is:"+ phone);

		System.out.println("enter fee");
		double fee=sc.nextDouble();
		System.out.println("sid is:"+ fee);

		
	}

}
