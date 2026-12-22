package com.logicalstatements.loops;

import java.util.Scanner;
public class PerfectNumber {
static boolean isPerfect(int n) {
	boolean flag=false;
	int sum=0;
	
	if(n==1) {
		return true;
	}
	
	for(int i=1;i<=n/2;i++) {
		if(n % i == 0) {
			sum=sum+i;
		}
	}if(sum==n) {
		flag = true;
	}
	return flag;
}

	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 
		System.out.println(" Enter the Number");
		int n = sc.nextInt();
		
		
		boolean status= isPerfect(n);
		if (status) {
			System.out.println(" the give number is perfect");
		}else {
			System.out.println(" the number is not perfect");
		}
	}

}
