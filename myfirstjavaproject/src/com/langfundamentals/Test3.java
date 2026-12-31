package com.langfundamentals;

public class Test3 {
	int rollNumber=501;
	String studentName="raju";
	 int age=20;
	 char gender='m';
	 char section='A';
	 int telugu=98;
	 int hindi=95;
	 int english=90;
	 int mathematics=75;
	 int science=80;
	 int social=85;
	int total= telugu+ hindi+mathematics+science+social;
	 float percentage=total/6;
	 String passedStatus="pass";
	 char grade;

	public static void main(String[] args) {
		Test3 t = new Test3 ();
		System.out.println("roll number:" +t.rollNumber);
		System.out.println("student name:"+t.studentName);
		System.out.println("age:"+t.age);
		System.out.println("gender:"+t.gender);
		System.out.println("section:"+t.section);
		System.out.println("telugu:"+t.telugu);
		System.out.println("hindi:"+t.hindi);
		System.out.println("mathematics:"+t.mathematics);
		System.out.println("science:"+t.science);
		System.out.println("social:"+t.social);
		System.out.println("percentage:"+t.percentage);
		System.out.println("passedStatus:"+t.passedStatus);
		System.out.println("gender:"+t.gender);
		System.out.println("grade:"+t.grade);
		System.out.println(t.passedStatus);
		System.out.println(t.total);


}
}