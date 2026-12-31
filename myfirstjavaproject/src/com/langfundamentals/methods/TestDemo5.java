package com.langfundamentals.methods;
import java.util.Scanner;
//4) WITH RETURN TYPE + WITH ARGUMENTS
// Q) WAP to print the area of triangle, rectangle,square,circle.
//Triangle:0.5*base* height
//Rectangle: Length* Breadth
//Square: side*side
//Circle: PI*r*r
public class TestDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		TestDemo5 t = new TestDemo5();
		//double aretri=t.getAreOfTriangle(10,15);
		System.out.println("***********Area of Triangle*********");

		System.out.println("enter base");
		double base=sc.nextDouble();
		System.out.println("Enter Height");
		double height=sc.nextDouble();
		double areaTri=t.getAreOfTriangle(base, height);
		System.out.println("area of Triangle is:"+ areaTri);
		
		
		System.out.println("************Area of circle************");
		System.out.println("Enter radius");
		double radius=sc.nextDouble();
		double arcir=t.getAreaOfCircle(radius);
		System.out.println("Area of Circle: "+arcir);
		
		System.out.println("*********area of Rectangle************");
		System.out.println("enter length");
		double length=sc.nextDouble();
		System.out.println("enter breadth");
		double breadth=sc.nextDouble();
		double rect=t.getAreaofRectanle(length, breadth);
		System.out.println("area of rectangle"+ rect);
		
		System.out.println("*********area of Square************");
		System.out.println("enter side");
		double side=sc.nextDouble();
		
		double sqr=t.getSquare(side);
		System.out.println("area of Square"+ sqr);


		//System.out.println("area of triangle: "+ aretri);
		System.out.println("main method ended");


	}
	double getAreaOfCircle(double radius) {
		double arcir=Math.PI* radius * radius;
		return arcir;
	}
	double getAreOfTriangle(double base,double height) {//double can take integer, double so it is prefered
		double aretri=0.5* base* height;
		return aretri;
	}
	double getAreaofRectanle(double length, double breadth) {
		double arearect=length*breadth;
		return arearect;
	}

	double getSquare(double side) {
		double square=side*side;
	return square;
}
}
