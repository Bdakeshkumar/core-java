//13-07-26
package com.langfundamentals.constructors;


public class Bike {

	String brand;
	String model;
	String color;
	double price;
	int year;
	double milage;

	Bike(){
		System.out.println("No arg Constructor called");
		brand="Vcube";
		model="java";
		color="blue";
		price=80000.0;
		
	}
	Bike(String brand){
		System.out.println("one arg Constructor called");
		this.brand=brand;
	
	}

	Bike(String brand,String model){
		System.out.println("Two arg Constructor called");
		this.brand=brand;
		this.model=model;
	}
	
	Bike(String brand,String model,double price){
		System.out.println("three arg Constructor called");
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	Bike(String brand,String model,double price, String color){
		System.out.println("three arg Constructor called");
		this.brand=brand;
		this.model=model;
		this.price=price;
		this.color=color;
	}
	public static void main(String[] args) {
		System.out.println("************Bike main method Started*************");
		Bike b= new Bike();
		b.bikeInfo();
		
		Bike b1 = new Bike("Royal enfield");
		b1.bikeInfo();
		
		Bike b2 = new Bike("Yamaha", "Fz");
		b2.bikeInfo();
		
		Bike b3= new Bike("Bajaj","N250",10000);
		b3.bikeInfo();
		
		Bike b4 = new Bike("kwasika","jawa",25000,"green");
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













/*

Bike() {
	this("Vcube");
	System.out.println("No arg constructor called");

}

Bike(String brand) {
	this(brand,"java");
	System.out.println("One arg constructor called");
}

Bike(String brand, String Model) {
	System.out.println("Two arg constructor called");

}

Bike(String brand, String Model, int year) {
	System.out.println("Three arg constructor called");
	this.brand = brand;
	this.model = model;
	this.year = year;
}
Bike(String brand, String Model, int year,String color) {
	System.out.println("Four arg constructor called");
	this.brand = brand;
	this.model = model;
	this.year = year;
	this.color = color;
}
Bike(String brand, String Model, int year,String color,double price) {
	System.out.println("Five arg constructor called");
	this.brand = brand;
	this.model = model;
	this.year = year;
	this.color = color;
	this.price=price;
}
Bike(String brand, String Model, int year,String color,double price,double milage) {
	System.out.println("six arg constructor called");
	this.brand = brand;
	this.model = model;
	this.year = year;
	this.color = color;
	this.price=price;
	this.milage= milage;
	
	
	
	
	
		System.out.println("Bike method started");
		Bike b = new Bike();
		b.bikeInfo();
		Bike b1 = new Bike("Royal Enfield");
		b1.bikeInfo();
		
	
	}

	
}*/