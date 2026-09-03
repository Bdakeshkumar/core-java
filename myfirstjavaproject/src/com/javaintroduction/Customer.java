package com.javaintroduction;

public class Customer {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize called");
	}
	
	void method()
	{
		Customer c1 = new Customer();
		System.out.println("c1");
		System.out.println("method");
	}

	void welcome() {
		System.out.println("welcome to GC");
	}
	public static void main(String[] args) {

		System.out.println("main method started");
		Customer c1 = new Customer();
		Customer c2 = new Customer();
		Customer c3 = new Customer();
		
	//	System.out.println(c1);//com.javaintroduction.Customer@2b2fa4f7
		//System.out.println(c2);//@1dbd16a6
		//System.out.println(c3);//@7ad041f3
		
		c1=null;// i) nullifying the object
	
		Customer c4 = new Customer();
		c2=c4;// ii) Re-assigning the object
		
		c4.method(); //iii) out of scope
		new Customer(). welcome(); //iv) anonymous object
// runs the garbage collector in the JVM		
	System.gc();
	System.out.println(c1);
	System.out.println(c2);
	System.out.println(c3);
	
	}
	

 
	
}
