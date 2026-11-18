package com.langfundamentals.constructors;

class WaterBottle {
	int quantityInLitres = 1;
	String color = "blue";
	String madeOf = "plastic";
	double price = 20.0;
}

class PetBottle extends WaterBottle {
	int quantityInLitres = 2;
	String color = "silver";
	String madeOf = "metal";
	double price = 250.0;

	void show() {
		System.out.println(quantityInLitres);
		System.out.println(color);
		System.out.println(madeOf);
		System.out.println(price);
	}

	void info() {
		System.out.println(super.quantityInLitres);
		System.out.println(super.color);
		System.out.println(super.madeOf);
		System.out.println(super.price);
	}
}

public class Bottle {

	public static void main(String[] args) {
		PetBottle p = new PetBottle();
		p.show();
		p.info();
	}
}
