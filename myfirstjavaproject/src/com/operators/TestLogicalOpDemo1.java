package com.operators;

//logical operators
//&& || ! ---> logical operations also gives bollean expresssions
public class TestLogicalOpDemo1 {

	public static void main(String[] args) {

		System.out.println("***********Logical AND**********");
		//CE:The operator && is undefined for the argument type(s) int, int
		//System.out.println(10&&20);
		
		System.out.println(true && true);//true
		System.out.println(true&&true);//false
		System.out.println(false&&true);//false---> dead code
		System.out.println(false&&false);//false

		int a=10;
		int b=20;
		int c=15;
		
		System.out.println("--------------------");
		System.out.println(a<b && b>c);
		System.out.println(a<b && b<c);
		System.out.println(a>b && b>c);
		System.out.println(a<b && b<c);
		
		System.out.println("**********LOGICAL OR**********");
		System.out.println(true || true);//true
		System.out.println(true || false);//true
		System.out.println(false || true);//true
		System.out.println(false || false);//false

		System.out.println(a<b || b>c);
		System.out.println(a<b || b<c);
		System.out.println(a>b || b>c);
		System.out.println(a<b || b<c);
		
		System.out.println("**********LOGICAL NOT**********");
		System.out.println(a>b);//false
		System.out.println(!(a>b));//true

	
	
	}

}
