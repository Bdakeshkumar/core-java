package com.logicalstatements.loops;

import java.util.Scanner;

// WAP to print nth odd number
public class Task {
	static int count=0;;
	
	void findOdd(int n, int pos) {
		for(int i=1;i<=n;i++) {
			if(i % 2 == 1) {
				count++;
				if(pos == count) {
					System.out.println(i+ "");
					return;
				}
				
			}
			
		}
	}
	public static void main(String[] args) {

		Task t = new Task();
		System.out.println("main method started");
		System.out.println(" Enter  number");
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println("enter position");
		int pos = sc.nextInt();
		t.findOdd(n,pos);
		sc.close();
	}

}
