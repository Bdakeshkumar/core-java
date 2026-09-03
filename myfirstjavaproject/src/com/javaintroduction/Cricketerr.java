package com.javaintroduction;
/* whenever the class loads, al static related data is storing inside the "METHOD AREA"
 * -> whenever the data is same for all objects, then make sure that data should keep it with "static"
 * ->for all objects static data creates only one copy which is sharable
 * 
 * -.whenever data is changing from object to object then  ake sure that data should be keep it with "instance"
 * -. for every object, instance data create a new copywith default values, the data is not sharable
 */
public class Cricketerr {
//static variables
	static int countryId;
	static String countryName;

	// instance variables or non static variables
	int jerseyNo;
	String cricketerName;
	
	public static void main(String[] args) {

		System.out.println("welcome to indian cricket team");
		/*object creation
		 * ->LHS:Cricketerr is a class name & virat is a reference variable
		 * ->RHS:new is a keyword to help to create object with the help of constructor calling
		 * ->Cricketerr(0--> will consider as constructor calling
		 * -> so total RHS will consider as object.
		 * -> = is a assignment operator, we are assigning object into virat reference variable
		 * -> whenever we create object of  a class then
		 * -> all instance data will store it into a memory will consider as " HEAP MEMORY"
		 */
		System.out.println("************object1 info*********");
		
		
		countryId=91;
		countryName="India";

		
		Cricketerr virat = new Cricketerr();//object creation
				virat.jerseyNo=18;
				virat.cricketerName="Virat kohli";
				System.out.println("Cricketer name:" + virat.cricketerName);
				System.out.println("jersey number:" + virat.jerseyNo);
				System.out.println("country ID:" +countryId);
				System.out.println("country Name:"+countryName);
				
				System.out.println("*********object2 creation*********");
				Cricketerr msd = new Cricketerr();
				msd.cricketerName="mahendra singh dhoni";
				msd.jerseyNo = 7;
				System.out.println("Cricketer name:" + msd.cricketerName);
				System.out.println("jersey number:" + msd.jerseyNo);
				System.out.println("country ID:" +countryId);
				System.out.println("country Name:"+countryName);
				
				System.out.println("*****object3 Creation**********");
				Cricketerr rohit = new Cricketerr();
				rohit.cricketerName="Rohith Sharma";
				rohit.jerseyNo = 45;
				System.out.println("Cricketer name:" + rohit.cricketerName);
				System.out.println("jersey number:" + rohit.jerseyNo);
				System.out.println("country ID:" +countryId);
				System.out.println("country Name:"+countryName);
				
				
				System.out.println("*****object4 Creation**********");
				Cricketerr kl = new Cricketerr();
				kl.cricketerName="KL Rahul";
				kl.jerseyNo = 1;
				System.out.println("Cricketer name:" + kl.cricketerName);
				System.out.println("jersey number:" + kl.jerseyNo);
				System.out.println("country ID:" +countryId);
				System.out.println("country Name:"+countryName);
				
				
				countryId=92;
				countryName="Bharath";
				
				System.out.println("*****object 5 Creation**********");
				Cricketerr jadeja = new Cricketerr();
				jadeja.cricketerName="Ravindra jadeja";
				jadeja.jerseyNo = 8;
				System.out.println("Cricketer name:" + jadeja.cricketerName);
				System.out.println("jersey number:" + jadeja.jerseyNo);
				System.out.println("country ID:" +countryId);
				System.out.println("country Name:"+countryName);
				
				/*msd.cricketerName="mahendra singh dhoni";
				msd.jerseyNo = 7;
				System.out.println("Cricketer name:" + msd.cricketerName);
				System.out.println("jersey number:" + msd.jerseyNo);
				System.out.println("country ID:" +countryId);
				System.out.println("country Name:"+countryName);*/
				
						
				
	}

}
