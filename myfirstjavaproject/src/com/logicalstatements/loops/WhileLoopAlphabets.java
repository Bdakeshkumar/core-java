package com.logicalstatements.loops;

import java.util.Scanner;

public class WhileLoopAlphabets {

	public static void main(String[] args) {

		System.out.println("Main method Started");
		Scanner sc=new Scanner(System.in);
		
		
		while(true){
			System.out.println(" enter the number ");
			int num = sc.nextInt();
		
		if(num==0) {
			System.out.println("program ended");
			break;
		}
		if(num>0||num<27) {
			char ch=(char)(64+num);
			System.out.println(ch++);
		}else {
			System.out.println("invalid entry");
		}
	
	}
	}
}
