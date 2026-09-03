package com.javaintroduction;

public class Test1 {

	static {
		System.out.println("instance1");
	}
	{
		System.out.println("L1");
	}
	static void x() {
		System.out.println("S2");
	}
	void y() {
		System.out.println("L2");
	}
	static {
		System.out.println("instance2");
	}
	
	public static void main(String[] args) {

		x();
		Test1 t = new Test1();
		x();
		t.y();
		x();
		
	}

}
