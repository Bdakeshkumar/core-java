package com.langfundamentals;

public class Add {
	
	int a;
	int b;
	float p;
	float q;
	double x;
	double y;
	{
		a=5;
		b=10;
		p=10.22f;
		q=9.78f;		
		x=22.55;
		y=17.45;
		double sum=a+x;		
		System.out.println("addition a+x: " + sum);
		System.out.println(a+b+p+q+x+y);
		System.out.println(a*b+p*q+x*y);
		}

	void add() {
		System.out.println("addition of integer" +  (a+b));
		System.out.println("addition of integer" +(p+q));
		System.out.println("addition of integer" +(x+y));
	

	}

	public static void main(String[] args) {

		Add A=new Add();
		A.add();
	}

}
