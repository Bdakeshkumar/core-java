package com.langfundamentals.constructors;

public class Bike1 {

	String brand;
	String model;
	String color;
	double price;
	int year;
	double milage;

	Bike1() {
		this("Vcube");
		System.out.println("No arg Constructor called");

	}

	Bike1(String brand) {
		this(brand, "java");
		System.out.println("one arg Constructor called");

	}

	Bike1(String brand, String model) {
		this(brand, model, 30000);
		System.out.println("Two arg Constructor called");

	}

	Bike1(String brand, String model, double price) {
		this(brand, model, price, "blue");
		System.out.println("three arg Constructor called");

	}

	Bike1(String brand, String model, double price, String color) {
		System.out.println("four arg Constructor called");
		this.brand = brand;
		this.model = model;
		this.price = price;
		this.color = color;
	}

	public static void main(String[] args) {
		System.out.println("************Bike main method Started*************");
		Bike1 b = new Bike1();
		b.bikeInfo();

		Bike1 b1 = new Bike1("Royal enfield");
		b1.bikeInfo();

		Bike1 b2 = new Bike1("Yamaha", "Fz");
		b2.bikeInfo();

		Bike1 b3 = new Bike1("Bajaj", "N250", 10000);
		b3.bikeInfo();

		Bike1 b4 = new Bike1("kwasika", "jawa", 25000, "green");
		b4.bikeInfo();
		System.out.println("************Bike main method Ended*************");
	}

	void bikeInfo() {
		System.out.println("***************************");

		System.out.println("Brand of the bike:" + brand);
		System.out.println("Model of the bike:" + model);
		System.out.println("colar of the bike:" + color);
		System.out.println("Price of the bike:" + price);
		System.out.println("Year of the bike:" + year);
		System.out.println("Milage of the bike:" + milage);
		System.out.println("**************************************");

	}
}
