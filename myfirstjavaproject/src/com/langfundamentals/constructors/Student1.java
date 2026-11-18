package com.langfundamentals.constructors;

public class Student1 {
	
	int sid;
	String sname;
	String college;
	String state;
	String city;
	
	//no argument constructor
	Student1(){
		System.out.println("no arg constructor");
	}
	
	//parameterized constructor
	Student1(int sid,String sname,String college,String state,String city ){
		System.out.println("Parameterized constructor");
	this.sid=sid;
	this.sname=sname;
	this.college=college;
	this.city=city;
	this.state=state;
	
		
			}

	public static void main(String[] args) {
		System.out.println("main method started");
// the below object is created with the help of default constructor
		Student1 s1=new Student1();
		s1.show();
		
		Student1 s2 = new Student1();
		s2.sid=101;
		s2.sname="Dakesh";
		s2.college="nmrec";
		s2.city="hyd";
		s2.state="TG";
		s2.show();
		
		
		
		Student1 s3=new Student1(103,"santhosh","nrec","uppal","TG");
	
		s3.show();
		
	}
	void show() {
		
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(college);
		System.out.println(city);
		System.out.println(state);
		
	}

}/*int sid=101;
		String sname="dakesh";
		String college="nmrec";
		String city="hyd";
		String state="TG";*/
