//no return type - no arguments
package com.langfundamentals.methods;

public class Task {
	
	String planName="unlimited 299";
	String valididty="28 days";
	String data="1.5GB/day";
	String calls="unlimited";
	void display() {
		System.out.println("current recharge plans are");
		System.out.println("planName:"+planName);
		System.out.println("valididty:"+valididty);
		System.out.println("data:"+data);
		System.out.println("calls:"+calls);

	}
	public  void main(String[] args) {
		 display();
	}

}
