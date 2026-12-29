package com.langfundamentals.methods;

public class Rectangle {

	void calulateArea(int length, int breadth) {
		System.out.println("lenth of rectangle is:"+length);
		System.out.println("breadth of rectangle is:"+ breadth);
		int area= length*breadth;
		System.out.println("area of rectangle is:"+ area);

	}
	public static void main(String[] args) {
		Rectangle r=new Rectangle();
		r.calulateArea(5, 8);
		
	}

}
