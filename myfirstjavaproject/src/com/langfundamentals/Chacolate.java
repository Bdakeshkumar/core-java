package com.langfundamentals;

// task 
public class Chacolate {

	static int chocolateCost = 360;
	static int eachPrice = 18;
	
	static int totalTea=5;
	static int totalCoffe=6;

	public static void main(String[] args) {
		int chocolate = 0;
		chocolate = chocolateCost / eachPrice;
		int free = chocolate / 5;
		int a = free + chocolate;
		System.out.println(chocolate);
		System.out.println(free);
		System.out.println(a);
		
		
		System.out.println("-------Dakesh kumar Expenditure at Tea shop---------");
		int teaprice=10;
		int coffeprice=20 ;
		int totalteabill=teaprice*totalTea;
		int totalCoffebill= coffeprice*totalCoffe;
		
		int Totalbill=totalteabill + totalCoffebill;
		System.out.println("total tea bill:" +totalteabill);
		System.out.println("total Coffe bill: " +totalCoffebill);
		System.out.println("----------------");
		System.out.println("Total bill:" +Totalbill);
		System.out.println("----------------");
	}

}
