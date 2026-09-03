/*package com.javaintroduction;

public class Testdemo2 {
	static {
		System.out.println("static block is called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		
		System.out.println("maim method ended");

	}

	//instance
	{
		System.out.println("instance block is called");
	}
}

OUTPUT:
static block is called
main method started
maim method ended
*/






/*
//we can write multiple static blocks in a peogram
package com.javaintroduction;

public class Testdemo2 {
	static {
		System.out.println("static block-1 is called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		
		System.out.println("maim method ended");

	}

	static {
		System.out.println("static block-3 is called");
	}
	
	static {
		System.out.println("static block-2 is called");	}

}
OUTPUT:
	static block-1 is called
	static block-3 is called
	static block-2 is called
	main method started
	maim method ended
	*/



/*
//MULTIPLE INSTANCE BLOCKS
package com.javaintroduction;

public class Testdemo2 {
	//instance block 2
	{
		System.out.println("instance block-2 is called");
	}
	
	static {
		System.out.println("static block-1 is called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Testdemo2 t = new Testdemo2();
		System.out.println("maim method ended");

	}
	//instance block
	{
		System.out.println("instance block-1 is called");
	}
}

OUPUT:
	static block-1 is called
	main method started
	instance block-2 is called
	instance block-1 is called
	maim method ended
	*/







/*
//
package com.javaintroduction;

public class Testdemo2 {
	
	static Testdemo2 t = new Testdemo2();//here static variable executed first
	//HENCE we conclude that among static block and static variable "FIRST ONE WILL BE EXECUTED EITHER BLOCK OR VARIABLE "
	//instance block 
	{
		System.out.println("instance block is called");
	}
	static {
		System.out.println("static block-1 is called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
	
		System.out.println("maim method ended");

	}	
}

OUTPUT:
	instance block is called
	static block-1 is called
	main method started
	maim method ended
*/






/*
// HERE STATIC BLOCK EXECUTES FIRST then after static variable will execute because block is in first position in this program
package com.javaintroduction;

public class Testdemo2 {
	
	static {
		System.out.println("static block-1 is called");
	}

	static Testdemo2 t = new Testdemo2();//here static variable executed first
	
	//instance block 
	{
		System.out.println("instance block is called");
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
	
		System.out.println("maim method ended");
	}
}
OUTPUT:
	static block-1 is called
	instance block is called
	main method started
	maim method ended
*/





/*
//INSTANCE block executes in loop
package com.javaintroduction;

public class Testdemo2 {
	
	
	static Testdemo2 t = new Testdemo2();
	
	//static block
	static 
	{
		System.out.println("Static block is called");
	}
	//INSTANCE BLOCK 
	{
		System.out.println("instance block is called");
		Testdemo2 t = new Testdemo2();
	}
	public static void main(String[] args) {
		System.out.println("main method started");
	
		System.out.println("maim method ended");
	}	
}
OUTPPUT:
	instance block is called (repeatedly)
	Stack overflow error
	EXCEPTION OCCURED: at com.javaintroduction.Testdemo2.<init>(Testdemo2.java:197)
*/





/*
package com.javaintroduction;

public class Testdemo2 {

//static block
	static 
	{
		System.out.println("Welcome to Vcube");
	}
	//INSTANCE BLOCK 
	{
		System.out.println("Hello good morning");	
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Testdemo2 t = new Testdemo2();
		Testdemo2 t1 = new Testdemo2();
		Testdemo2 t2= new Testdemo2();
		System.out.println("maim method ended");
	}
}
OUTPUT:
	Welcome to Vcube
	main method started
	Hello good morning
	Hello good morning
	Hello good morning
	maim method ended
	*/





package com.javaintroduction;

public class Testdemo2 {

	static Testdemo2 t = new Testdemo2();
	
//static block
	static 
	{
		System.out.println("Welcome to Vcube");
	}
	//INSTANCE BLOCK 
	{
		System.out.println("Hello good morning");	
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Testdemo2 t = new Testdemo2();
		Testdemo2 t1 = new Testdemo2();
		Testdemo2 t2= new Testdemo2();
		System.out.println("maim method ended");
	}
}
	
/*

OUTPUT:
	Hello good morning
	Welcome to Vcube
	main method started
	Hello good morning
	Hello good morning
	Hello good morning
	maim method ended
	
*/