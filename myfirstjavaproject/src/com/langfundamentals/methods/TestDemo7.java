package com.langfundamentals.methods;
class Employee{
	int empId;
	String empName;
	int empAge;
	String empState;
	String empCity;
	String empStreet;
}
class Student2{
		int sid;
		String sname;
		int age;
		String state;
		String city;
		String street;
}
public class TestDemo7 {

	public static void main(String[] args) {

		Student s= new Student();
		TestDemo7 t= new TestDemo7();
		
		System.out.println("***********Student Details**********");
		s.age=10;
		s.sname="ramu";
		s.city="hyd";
		s.state="TG";
		s.street="KPHB";
		s.sid=502;
		t.getStudentInfo(s);
		
		Employee e= new Employee();
		System.out.println("***********Employee Details**********");
		e.empAge=25;
		e.empCity="hyd";
		e.empId=101;
		e.empState="TG";
		e.empStreet="JNTU";
		e.empName="krishna";
		t.getEmployeeInfo(e);
	}
	void getStudentInfo(Student s) {
		System.out.println("student ID: "+s.sid);
		System.out.println("student Name: "+s.sname);
		System.out.println("student Age: "+s.age);
		System.out.println("student City: "+s.city);
		System.out.println("student State: "+s.state);
		System.out.println("student Street: "+s.street);
	}
	void getEmployeeInfo(Employee e) {
		System.out.println("emp ID: "+e.empId);
		System.out.println("emp Name: "+e.empName);
		System.out.println("emp Age: "+e.empAge);
		System.out.println("emp City: "+e.empCity);
		System.out.println("emp State: "+e.empState);
		System.out.println("emp Street: "+e.empStreet);
	}
		
	}

