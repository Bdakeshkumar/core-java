//15-6-2026
package com.javaintroduction;

public class TestDemo4 {
// this program has only one thread known as main thread
	public static void show() {

		System.out.println("good morning!!");
		System.out.println("good morning!!");
		System.out.println(Thread.currentThread());// it provides our current thread
	}

	void display() {
		System.out.println("display your ID card");
		System.out.println("display your ID card");
		System.out.println(Thread.currentThread());

	}
	public static void main(String args[]) {
		TestDemo4 t=new TestDemo4();
		System.out.println("main method started");
		System.out.println(Thread.currentThread()); 
//native method stack area is only for native methods to interact with other languages
		show();
		t.display();
	}
}
