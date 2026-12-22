// 20-07-26 task
package com.langfundamentals.constructors1;

public class OnlineShoppingg {

	
	public static void main(String[] args) {

		double orderAmount=550;
		System.out.println("free delivery eligibility status is: " + (orderAmount>=499));
		
		int percentage=74;
		System.out.println("eligible for admission status is : " + (percentage>=75));
		
		int childTicketAge=12;
		System.out.println("child age qualifies for ticket status is: " + (childTicketAge>=12));
		
		double minimumBalance=100.0;
		System.out.println("your account met the minimum balance status is: " +(minimumBalance>=1000) );
	}

}
