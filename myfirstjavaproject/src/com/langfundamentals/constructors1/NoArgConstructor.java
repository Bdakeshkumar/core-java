package com.langfundamentals.constructors1;

public class NoArgConstructor {
	int countryId;
	String countryName;
	String state;
	int pincode;
	String city;
	//constructor name should be the same name as class Name
	NoArgConstructor(){
		System.out.println("NO Arg constructor called");
		 countryId=91;
		 countryName="INDIA";
		 state="TELANGANA";
		 pincode=500088;
		 city="HYD";
		 	
	}

	public static void main(String[] args) {

		System.out.println("*************Main Method Started******************");
		NoArgConstructor n = new NoArgConstructor();
		n.show();
	}
	void show() {
		System.out.println("country ID: "+ countryId);
		System.out.println("country Name: "+ countryName);
		System.out.println("State Name: "+ state);
		System.out.println("Pincode: "+ pincode);
		System.out.println("Name of the City: "+ city);

	}
}
