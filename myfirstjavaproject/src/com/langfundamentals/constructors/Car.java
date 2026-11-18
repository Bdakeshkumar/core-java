//13-07-26
package com.langfundamentals.constructors;

public class Car {
	String brand;
	String model;
	double price;
	
	
	Car(String brand,String model, double price){
		this.brand=brand;
		this.model=model;
		this.price=price;
		
	}

	public static void main(String[] args) {

		System.out.println("main method started");
		Car c = new Car("kia","abc",2000000.00);
		System.out.println("Car details");
		c.display();
	}
void display(){
	System.out.println("brand: "+brand);
	System.out.println("model: "+model);
	System.out.println("price: "+ price);

}
}
