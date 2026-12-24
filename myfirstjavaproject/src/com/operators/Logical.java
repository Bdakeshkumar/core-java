package com.operators;

public class Logical{

	public static void main(String[] args) {
		
		System.out.println("***************Logical AND************");
		System.out.println(true&&true);
		System.out.println(true&&false);
		System.out.println(false&&true);
		System.out.println(false&&false);
		System.out.println("----------------------------------");

		System.out.println("***************Logical OR************");
		System.out.println(true||true);
		System.out.println(true||false);
		System.out.println(false||true);
		System.out.println(false||false);

		System.out.println("************XOR***************");
		System.out.println(true^true);
		System.out.println(true^false);
		System.out.println(false^true);
		System.out.println(false^false);
		
		
		int a=10;
		int b=20;
		int c;
		c=a^b;
		b=c^a;
		a=a^c;
		System.out.println("value of c:" +c);
		System.out.println("value of a:" +a);
		System.out.println("value of b:" +b);
		System.out.println(a=((28^59)+(30^40)));
	}

}
