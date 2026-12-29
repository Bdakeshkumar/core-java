package com.langfundamentals;   //30/06/2026 DATA TYPES CLASS 2

import java.math.BigInteger;
import java.math.BigDecimal;

class Dog{
	
}

class Student{
	
}
// Object data types
public class DataTypes2 {
// instance variables
//pre-defined  object data type
	// string means collection of characters storing into a single variables with double quotes
	String s="Dakesh";// string literal---> are storing inside the SCP(string constant pool)
	String str= new String("java");// String object are stored inside the heap
	
	//Scanner cannot be resolved to a type
	//Scanner sc= new Scanner() we  not create an object with scanner
	//Scanner sc= new Scanner(System.in);
	StringBuffer s1=new StringBuffer("vcube");
	StringBuilder s2=new StringBuilder("JNTUH");
	
	//Type mismatch: cannot convert from int to BigInteger
	//BigInteger b=2000;
	BigInteger b= new BigInteger("987654321234567899998765432123456789");// we can store it due to math.java
	BigInteger b1=new BigInteger("2345678908765432123456987654321");
//BigInteger is an object data type so we cannot not small values like 10,100 because it is not a primitive sata type
	
// wrapper object data types
	//Auto Boxing: "converting PRIMITIVE data types to WRAPPER object data types"
	Integer i=100;//Integer i=Integer.valueOf(100)--> internal work
	Character c='A';
	Float f=3.5f;
	Double d=55.5;
//Auto Unboxing: converting WRAPPER object data types to PRIMITIVE	
	//int i1=i.intValue();
	int i1=i;//xxx Value()--->intValue
 char c1=c;//charValue();
 float f1=f;
 double d1=d;
  //CACHING
 	Integer i5=100;
 	Integer i6=100;
 	
 	Integer i7=130;
 	Integer i8=130;
 
 
	// user defined data types
	Dog dog;
	Student st1;
	public static void main(String[] args) {

		System.out.println("main method started");
		DataTypes2 t = new DataTypes2();
		
		// WRAPPER CACHING:whenever we create object data with the values of -128 to 127 the values are storin inside the same object,internally its not creating new object
		 // but if we store more than 127 value, its create everytime a new object.
		 // here ,== opertor checks address of the object,NOT values
		 //== opertor checks values if the data is primitive
		 //where was in 2nd scenario its creating 2 different objects so its giving FALSE
		System.out.println(t.i5==t.i6);// true--> same address
		System.out.println(t.i7==t.i8);//fales---> different address
		System.out.println("******************");
		System.out.println(t.i);
		System.out.println(t.c);
		System.out.println(t.f);
		System.out.println(t.d);
		System.out.println("******************");

		System.out.println(t.i1);
		System.out.println(t.c1);
		System.out.println(t.f1);
		System.out.println(t.d1);
		System.out.println("******************");

		System.out.println(t.dog);
		System.out.println(t.st1);
		
		System.out.println("******************");

		System.out.println(t.s);
		System.out.println(t.str);

		System.out.println(t.s1);
		System.out.println(t.s2);

//The operator + is undefined for the argument type(s) java.math.BigInteger, java.math.BigInteger
//System.out.println(t.b+t.b1);---> '+' operator can work for string concatination and primitive data types  but not works for object data types
// java.math.BigInteger,  cannot work for object data types
		
		System.out.println("******************");
	
		System.out.println(t.b);
		System.out.println(t.b1);
		System.out.println("product of two big integers");
		System.out.println(t.b.multiply(t.b1));

		System.out.println("******************");
		System.out.println(t.d1);
		System.out.println(t.st1);


	}

}
