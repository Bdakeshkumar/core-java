package com.langfundamentals.operators;

public class Operators {

	public static void main(String[] args) {
// increment and decrement operations
		int a=10;
		int b= 20;
		int c;
//		System.out.println(a++);//displays 10 but stores 11
//		System.out.println(a);//11
//
//		System.out.println(++a);//before 11 + pre- increment so 12
//		System.out.println(b--);// displays 20 but stores 19
//		System.out.println(b);//19
//		System.out.println(--b);//before became 19 and pre-decrement=18
//		System.out.println();
		
		//Arithamatic operations
		System.out.println("value of a is:"+ a);//10
		System.out.println("value of b is:"+ b);//20
		System.out.println("addition:"+(c=a+b));
		System.out.println("subtraction:"+(c=a-b));
		System.out.println("multiplication:"+(c=a*b));
		System.out.println("division:"+(c=a/b));
		System.out.println("modulus:"+(c=a%b));
		
		System.out.println("addition:"+(c=b+a));
		System.out.println("subtraction:"+(c=b-a));
		System.out.println("multiplication:"+(c=b*a));
		System.out.println("division:"+(c=b/a));
		System.out.println("modulus:"+(c=b%a));
		
		System.out.println("relational operators");
		System.out.println(a==b);
		System.out.println(a<=b);
		System.out.println(a>=b);
		System.out.println(a!=b);
		System.out.println(a<b);
		System.out.println(a>b);


	}

}
