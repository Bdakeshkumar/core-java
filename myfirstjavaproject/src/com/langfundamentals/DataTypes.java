package com.langfundamentals;


//29/06/2026  DATA TYPES CLASS-1

//for every primitive data types with instance data JVM will provide default values when we create an object
	// static data loads directly
	// for numbers like byte short int long---->0
	//  for decimal point data, float& double----->0.0
	//for single character----> space
	//for boolean ---> false

//byte-> short----> int---> long----> float----> double: is known as implicit type casting


public class DataTypes {

	
	// if we store more than byte range it throws CE like below
	//CE: Type mismatch: cannot convert from int to byte
	//by default RHS values are int value.
	//-128 -127 -126..... 0 1 2 3 ......125 126 127
	//converting int to byte explicitly so will consider this as explicit type casting.
	
	
	byte b= (byte) 128;			// 1byte=8bits -128 to 127    2^7
	byte b1=127;

	
	//type mismatch: cannot convert from int to short
	// converting into to short explicitly so will consider this as explicit type casting
	short s= (short) 32768;		//	-32768 to 32767				2^15
	short s1=  32767;	
	
	//The literal 2147483648 of type int is out of range 
	//int i=2147483648;			//		-2147483648 to 2147483647		2^31
	// type mismatch can not convert long to int
	int i=(int) 2147483648L;
	int i1=2147483647;
	
	long l=9223372036854775807l;
	//CE: The literal 9223372036854775808L of type long is out of range 
	long l1=9223372036854775807L;// 9223372036854775808L to 9223372036854775807L
	
	//int is coverting into long
//smaller data type value is storing into Big data types like int--->long
	long l2=10;//implicit type casting
	
	float f=100;//int can cover to float o/p:100.0
	float f1=9972677655L;
	
	
	//by default decimal point value RHS is Double
	// so we cannot store "double value into float"
	//CE: Type mismatch: cannot convert from double to float
	//if we want to represent float values we must need to use f or F at suffix
	//float f2= 123.5;
	float f2= 123.5F;
	float f3=9223372036854775807987654678.87654F;// gives in exponential terms
	// to avoid exponential we need to go for biginteger.
	//we use float= when we want 5 to 6 decimal points
	float f4=34.6787654654654565F;
	
	double d=34.6787654654654565F; //F at end is no need for double 
//we use double= when we want 15 to 16 decimal points after the decimal.--->-1.7E308
	double d1=123.567D;//D at suffix also no need.
	
	double d2=10;// int to double : ITC( implicit type casting)
	double d3 =20F;// float to double: ITC
	
	//char=-32768 t0 32767:  so char value starts from ) so max value is
	//32768+32767=65535
	// the range of char is 65535
	//1) single quotes
	char c='A';
	
	//2) ASCII codes
	//--> A=65 B=66...Z=90
	//a=97 to z=122
	char c1=97;// converting int to to char is also implicit type casting
	char c2=85;
	char c3='\u0043';//3) unicode characters---> hexa code
	//char c4=65536; CE: Type mismatch: cannot convert from int to char
	char c4=65534;
	char c5=655;			
	char c6= 6567;
	char c7=678;  //c4,c5,c6,c7 are the "JUNK characters"
	int i5='A';//char can convert to int is also called implicit type casting
	
	boolean areYouRegular=true;
	
	
	public static void main(String[] args) {
	

		DataTypes t = new DataTypes();
		System.out.println("byte value:"+t.b);
		System.out.println("byte value:"+t.b1);	
		
		System.out.println("byte value :"+ t.s);
		System.out.println("byte value:"+ t.s1);
		
		System.out.println("int value :"+t.i);		
		System.out.println("int value :"+t.i1);
		System.out.println("int value :"+ t.l);
		System.out.println("int value :"+t.l1);
		System.out.println("int value :"+t.l2);
		
		System.out.println("float value:" + t.f1);
		System.out.println("float value:" +t.f2);
		System.out.println("float value:" +t.f3);
		System.out.println("float value:" +t.f4);
		
		System.out.println("double value:" +t.d);
		System.out.println("double value:" +t.d1);
		System.out.println("double value:" +t.d2);
		System.out.println("double value:" +t.d3);
		
		System.out.println("char value:" + t.c);
		System.out.println("char value:" + t.c1);
		System.out.println("char value:" + t.c2);
		System.out.println("char value:" + t.c3);
		System.out.println("char value:" + t.c4);
		System.out.println("char value:" + t.c5);
		System.out.println("char value:" + t.c6);
		System.out.println("char value:" + t.c7);
		
		System.out.println("int value :"+t.i5);
		
		if(t.areYouRegular) {
			System.out.println(" data types are easy!!");
		}
		System.out.println("boolean value:" + t.areYouRegular);
	}
}