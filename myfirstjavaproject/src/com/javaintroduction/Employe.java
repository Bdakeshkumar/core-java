//Note: JVM Does not provide default values for Local Variables.
package com.javaintroduction;

public class Employe {


		// instance variables data --> Heap

		int eid = 101;

		String ename = "Unknown";

		// static variables data --> Method area

		static String orgName = "Vcube";

		

		//var int t = 10; //Syntax error on token "int", delete this token

		public static void main(String[] args) {

		System.out.println("Employee Info ");

		var m = 10;

		var s = "Srikanth";

		var n = 5.9;

		System.out.println(m);

		System.out.println(s);

		System.out.println(n);
		int a;

		

		//CE: The local variable a may not have been initialized

		

		//System.out.println(a);

		//int x = 10;		--> Stack

		//System.out.println(x);

		//Illegal modifier for parameter orgName; only final is permitted

		//The only modifier we can use for local variables are final.

		//static String orgName = "Srikanth";

		Employe emp1 = new Employe();

		// Static Data we can access directly, By using class name & by using Object

		// Reference variable

		System.out.println(orgName); // Vcube //Srikanth

		System.out.println(Employe.orgName); // static way

		// The static field Employee.orgName should be accessed in a static way

		System.out.println(emp1.orgName);

		System.out.println("-----------");

		//instance data we can access only by using Object Reference variable.
		System.out.println(emp1.eid); // 101

		System.out.println(emp1.ename); // Unknown

		System.out.println("******");

		//

		Employe emp2 = null;// null is a constant literal in java

//		java.lang.NullPointerException: Cannot read field "eid" because
//"emp2" is null

		System.out.println(emp2.orgName);// NPE or VCube

		//System.out.println(emp2.eid); // NPE --> null dot anything is called NP
	}

}
