//13-07-26
package com.langfundamentals.constructors;

class Vehicle{
	String model="Nexon";
	String brand="TATA";
	double price=1500000.00;
}

//extends is a keyword to helpful for inheritance
// Inheritance: getting the parent class functionalities into child class
// IS-A Relationship
//Whenever we have two classes.The two classes should provide IS-A relationship, Then only we can consider that as a inheritance

class Car1 extends Vehicle{
	
	String model="Seltos";
	String brand="Kia";
	double price=1900000.00;
	
	void show() {//here super keyword is used to get super class content
		System.out.println("****show method called*********");
		System.out.println("Brand of the car: "+super.brand);
		System.out.println("Model of the car: "+super.model);
		System.out.println("Price of the car: "+super.price);
	}
	// static void carInfo()---> whenever the method is static you can not use "this" and "super"
	 void carInfo() {//here this keyword is used to get present  class content
		System.out.println("****carInfo method called*********");
		System.out.println("Brand of the car: "+this.brand);
		System.out.println("Model of the car: "+this.model);
		System.out.println("Price of the car: "+this.price);

	}
}

//driver class
public class TestConstructorsDemo1 {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		Car1 c1= new Car1();
		c1.show();
		c1.carInfo();
		
		System.out.println("main method ended");


	}

}
