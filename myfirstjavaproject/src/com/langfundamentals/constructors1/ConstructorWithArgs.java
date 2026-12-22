//Constructor with arguments
package com.langfundamentals.constructors1;

public class ConstructorWithArgs {

	String productName;
	String productType;
	String company;
	String model;
	double price;
	int quantity;
	
	ConstructorWithArgs(){
		System.out.println("No arg constructor Called");
	}
	
	ConstructorWithArgs(String productName){
		this.productName=productName;
		System.out.println("one arg constructor Called");
	}
	ConstructorWithArgs(String productName, String productType){
		this.productName=productName;
		this.productType=productType;
		System.out.println("two arg constructor Called");
	}
	ConstructorWithArgs(String productName, String productType,String company){
		this.productName=productName;
		this.productType=productType;
		this.company=company;
		System.out.println("three arg constructor Called");	
	}
	
	ConstructorWithArgs(String productName, String productType,String company,String model){
		this.productName=productName;
		this.productType=productType;
		this.company=company;
		this.model=model;
		System.out.println("four arg constructor Called");	
	}
	
	ConstructorWithArgs(String productName, String productType,String company,String model,double price){
		this.productName=productName;
		this.productType=productType;
		this.company=company;
		this.model=model;
		this.price=price;
		System.out.println("five arg constructor Called");	
	}
	ConstructorWithArgs(String productName, String productType,String company,String model,double price,int quantity){
		this.productName=productName;
		this.productType=productType;
		this.company=company;
		this.model=model;
		this.price=price;
		this.quantity=quantity;
		System.out.println("six arg constructor Called");	
	}
	
	public static void main(String[] args) {

		ConstructorWithArgs c = new ConstructorWithArgs();
		c.productInfo();
		
		ConstructorWithArgs c1 = new ConstructorWithArgs("mobile");
		c1.productInfo();
		
		ConstructorWithArgs c2 = new ConstructorWithArgs("mobile","Android");
		c2.productInfo();
		
		ConstructorWithArgs c3 = new ConstructorWithArgs("mobile","Android","Vivo");
		c3.productInfo();
		
		ConstructorWithArgs c4 = new ConstructorWithArgs("mobile","Android","Vivo","y21");
		c4.productInfo();
		
		ConstructorWithArgs c5 = new ConstructorWithArgs("mobile","Android","Vivo","y21",80000.00);
		c5.productInfo();
		
		ConstructorWithArgs c6 = new ConstructorWithArgs("mobile","Android","Vivo","y21",80000.00,100);
		c6.productInfo();
	}

	void productInfo(){
		System.out.println("***********Product information**********************");
		System.out.println("Name of the product: "+productName);
		System.out.println(" Product Type: "+productType);
		System.out.println("Name of the Company: "+company);
		System.out.println("Name of the model: "+model);
		System.out.println("Price of the product: "+price);
		System.out.println("No of the items: "+quantity);
		System.out.println("*****************************************************");
		
	}
}
