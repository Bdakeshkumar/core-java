package com.logicalstatements;

import java.util.Scanner;
// WAP to create vegetables or fruit market related console based app
public class TestLSDemo10Market {

	public static void main(String[] args) {

		System.out.println("Fresh Vegetable/ Fruit market");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the category");
		String cate=sc.next();
		
		String yn=" ";
		
		switch(cate) {
		
		case "veg"->{
			do {
	
				System.out.println("Enter the Item: ");
				String item = sc.next();
				
				switch(item) {
				case "tmt" -> System.out.println("Tomato - Price: 50 Rs/kg");
				case "ptt" -> System.out.println("Potato - Price: 40 Rs/kg");
				case "onn" -> System.out.println("Onion - Price: 35 Rs/kg");
				case "crt" -> System.out.println("Carrot - Price: 60 Rs/kg");
				case "cbb" -> System.out.println("Cabbage - Price: 30 Rs/kg");
				case "clf" -> System.out.println("Cauliflower - Price: 45 Rs/kg");
				case "brj" -> System.out.println("Brinjal - Price: 55 Rs/kg");
				case "bns" -> System.out.println("Beans - Price: 80 Rs/kg");
				case "cpp" -> System.out.println("Capsicum - Price: 90 Rs/kg");
				case "rds" -> System.out.println("Radish - Price: 25 Rs/kg");
				case "btr" -> System.out.println("Beetroot - Price: 45 Rs/kg");
				case "grd" -> System.out.println("Bottle Gourd - Price: 35 Rs/kg");
				case "bgd" -> System.out.println("Bitter Gourd - Price: 70 Rs/kg");
				case "drm" -> System.out.println("Drumstick - Price: 120 Rs/kg");
				case "pss" -> System.out.println("Peas - Price: 100 Rs/kg");
				case "spn" -> System.out.println("Spinach - Price: 20 Rs/bunch");
				default -> System.out.println("item available");

				}
				System.out.println("Do you want to Continue (Y/N)");
				yn=sc.next();
			}while(yn.equalsIgnoreCase("y"));
			
		}
		case "fruit"->{
			System.out.println("enter the Item: ");
			String item=sc.next();
			
			switch(item) {
			case "app" -> System.out.println("Apple - Price: 180 Rs/kg");
			case "mng" -> System.out.println("Mango - Price: 120 Rs/kg");
			case "ban" -> System.out.println("Banana - Price: 60 Rs/dozen");
			case "org" -> System.out.println("Orange - Price: 100 Rs/kg");
			case "grp" -> System.out.println("Grapes - Price: 90 Rs/kg");
			case "gva" -> System.out.println("Guava - Price: 80 Rs/kg");
			case "pin" -> System.out.println("Pineapple - Price: 70 Rs/piece");
			case "pap" -> System.out.println("Papaya - Price: 50 Rs/kg");
			case "wtm" -> System.out.println("Watermelon - Price: 30 Rs/kg");
			case "mus" -> System.out.println("Muskmelon - Price: 40 Rs/kg");
			case "str" -> System.out.println("Strawberry - Price: 250 Rs/kg");
			case "che" -> System.out.println("Cherry - Price: 400 Rs/kg");
			case "kiw" -> System.out.println("Kiwi - Price: 40 Rs/piece");
			case "pom" -> System.out.println("Pomegranate - Price: 200 Rs/kg");
			case "lmn" -> System.out.println("Lemon - Price: 80 Rs/kg");
			case "coc" -> System.out.println("Coconut - Price: 45 Rs/piece");
			}
		}
		}
		}

}
