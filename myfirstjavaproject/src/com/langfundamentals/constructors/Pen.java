package com.langfundamentals.constructors;

public class Pen {
	String penColor;
	int noofpens;
	
	Pen(){
		System.out.println("no arg constructor is called");
	}
	Pen(String penColor , int noofpens){
		System.out.println("parameterized constructor called");
		this.penColor=penColor;
		this.noofpens=noofpens;
	}
	public static void main(String[] args) {

		Pen p = new Pen();
		p.show();
		
		Pen p1 = new Pen("blue",10);
		p1.show();
		
		Pen p2 = new Pen("green",20);
		p2.show();
	}
	void show() {
		System.out.println(noofpens);
		System.out.println(penColor);
	}

}
