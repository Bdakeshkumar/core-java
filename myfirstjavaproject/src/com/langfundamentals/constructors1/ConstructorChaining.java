//Constructor Chaining
package com.langfundamentals.constructors1;

public class ConstructorChaining {

    String gadgetName;
    String gadgetCompany;
    String gadgetModel;
    double gadgetPrice;
    String processor;
    String color;
    int noofGadgets;

    // No-argument constructor
    ConstructorChaining() {
        this("Laptop");
        System.out.println("No argument constructor called");
    }

    // One-argument constructor
    ConstructorChaining(String gadgetName) {
        this(gadgetName, "Lenovo");
        System.out.println("One argument constructor called");
    }

    // Two-argument constructor
    ConstructorChaining(String gadgetName, String gadgetCompany) {
        this(gadgetName, gadgetCompany, "LOQ");
        System.out.println("Two argument constructor called");
    }

    // Three-argument constructor
    ConstructorChaining(String gadgetName, String gadgetCompany, String gadgetModel) {
        this(gadgetName, gadgetCompany, gadgetModel, 85000.00);
        System.out.println("Three argument constructor called");
    }

    // Four-argument constructor
    ConstructorChaining(String gadgetName, String gadgetCompany, String gadgetModel, double gadgetPrice) {
        this(gadgetName, gadgetCompany, gadgetModel, gadgetPrice, "Intel i5");
        System.out.println("Four argument constructor called");
    }

    // Five-argument constructor
    ConstructorChaining(String gadgetName, String gadgetCompany, String gadgetModel,
                        double gadgetPrice, String processor) {
        this(gadgetName, gadgetCompany, gadgetModel, gadgetPrice, processor, "Ash");
        System.out.println("Five argument constructor called");
    }

    // Six-argument constructor
    ConstructorChaining(String gadgetName, String gadgetCompany, String gadgetModel,
                        double gadgetPrice, String processor, String color) {
        this(gadgetName, gadgetCompany, gadgetModel, gadgetPrice, processor, color, 100);
        System.out.println("Six argument constructor called");
    }

    // Seven-argument constructor (Final constructor)
    ConstructorChaining(String gadgetName, String gadgetCompany, String gadgetModel,
                        double gadgetPrice, String processor, String color,
                        int noofGadgets) {

        this.gadgetName = gadgetName;
        this.gadgetCompany = gadgetCompany;
        this.gadgetModel = gadgetModel;
        this.gadgetPrice = gadgetPrice;
        this.processor = processor;
        this.color = color;
        this.noofGadgets = noofGadgets;

        System.out.println("Seven argument constructor called");
    }

    void display() {
        System.out.println("************ Gadget Details ************");
        System.out.println("Gadget Name      : " + gadgetName);
        System.out.println("Company          : " + gadgetCompany);
        System.out.println("Model            : " + gadgetModel);
        System.out.println("Price            : " + gadgetPrice);
        System.out.println("Processor        : " + processor);
        System.out.println("Color            : " + color);
        System.out.println("No. of Gadgets   : " + noofGadgets);
        System.out.println("***************************************");
    }

    public static void main(String[] args) {

        System.out.println("******** Main Method Started ********");

        ConstructorChaining c = new ConstructorChaining();
        c.display();

        System.out.println();

        ConstructorChaining c1 = new ConstructorChaining("Mobile");
        c1.display();

        System.out.println();

        ConstructorChaining c2 = new ConstructorChaining("Tablet", "Samsung");
        c2.display();

        System.out.println();

        ConstructorChaining c3 = new ConstructorChaining("Laptop", "HP", "Victus");
        c3.display();

        System.out.println();

        ConstructorChaining c4 = new ConstructorChaining("Laptop", "Dell", "Inspiron", 70000);
        c4.display();

        System.out.println();

        ConstructorChaining c5 = new ConstructorChaining("Laptop", "Asus", "ROG", 95000, "Ryzen 7");
        c5.display();

        System.out.println();

        ConstructorChaining c6 = new ConstructorChaining("Laptop", "Acer", "Nitro", 80000, "Intel i7", "Black");
        c6.display();

        System.out.println();

        ConstructorChaining c7 = new ConstructorChaining("Laptop", "Lenovo", "LOQ", 85000, "Intel i5", "Ash", 100);
        c7.display();
    }
}

/*package com.langfundamentals.constructors1;

public class ConstructorChaining {

	String gadgetName;
	String gadgetCompany;
	String gadgetModel;
	double gadgetPrice;
	String processor;
	String color;
	int noofGadgets;
	
	ConstructorChaining(){
		System.out.println("no argument constructor called");
		this(gadgetName="laptop");
	}
	ConstructorChaining(String gadgetName){
		System.out.println("one argument constructor called");
		this.gadgetName=gadgetName;
	}
	ConstructorChaining(String gadgetName,String gadgetCompany){
		System.out.println("two argument constructor called");
		this.gadgetName=gadgetName;
		this.gadgetCompany=gadgetCompany;
	}
	
	ConstructorChaining(String gadgetName,String gadgetCompany,String gadgetModel){
		System.out.println("three argument constructor called");
		this.gadgetName=gadgetName;
		this.gadgetCompany=gadgetCompany;
		this.gadgetModel=gadgetModel;	
	}
	

	ConstructorChaining(String gadgetName,String gadgetCompany,String gadgetModel,double gadgetPrice){
		System.out.println("four argument constructor called");
		this.gadgetName=gadgetName;
		this.gadgetCompany=gadgetCompany;
		this.gadgetModel=gadgetModel;	
		this.gadgetPrice=gadgetPrice;
	}
	
	ConstructorChaining(String gadgetName,String gadgetCompany,String gadgetModel,double gadgetPrice,String processor){
		System.out.println("five argument constructor called");
		this.gadgetName=gadgetName;
		this.gadgetCompany=gadgetCompany;
		this.gadgetModel=gadgetModel;	
		this.gadgetPrice=gadgetPrice;
		this.processor=processor;
	}
	
	ConstructorChaining(String gadgetName,String gadgetCompany,String gadgetModel,double gadgetPrice,String processor, String color){
		System.out.println("six argument constructor called");
		this.gadgetName=gadgetName;
		this.gadgetCompany=gadgetCompany;
		this.gadgetModel=gadgetModel;	
		this.gadgetPrice=gadgetPrice;
		this.processor=processor;
		this.color=color;
	}
	ConstructorChaining(String gadgetName,String gadgetCompany,String gadgetModel,double gadgetPrice,String processor, String color, int noofGadgets){
		System.out.println("seven argument constructor called");
		this.gadgetName=gadgetName;
		this.gadgetCompany=gadgetCompany;
		this.gadgetModel=gadgetModel;	
		this.gadgetPrice=gadgetPrice;
		this.processor=processor;
		this.color=color;
		this.noofGadgets=noofGadgets;
	}
	public static void main(String[] args) {

		System.out.println("***************Main Method Started**************");
		ConstructorChaining c = new ConstructorChaining();
		c.display();
		
		ConstructorChaining c1 = new ConstructorChaining("laptop");
		c1.display();
		
		ConstructorChaining c2 = new ConstructorChaining("laptop","lenova");
		c2.display();
		
		ConstructorChaining c3 = new ConstructorChaining("laptop","lenova","LOQ");
		c3.display();
		
		ConstructorChaining c4 = new ConstructorChaining("laptop","lenova","LOQ",85000.00);
		c4.display();
		
		ConstructorChaining c5 = new ConstructorChaining("laptop","lenova","LOQ",85000.00,"I5");
		c5.display();
		
		ConstructorChaining c6 = new ConstructorChaining("laptop","lenova","LOQ",85000.00,"I5","ash");
		c6.display();
		
		ConstructorChaining c7 = new ConstructorChaining("laptop","lenova","LOQ",85000.00,"I5","ash",100);
		c7.display();
	}

	void display() {
		System.out.println("************Gadget Details*****************");
		System.out.println("Gadget name: "+ gadgetName);
		System.out.println("gadgetCompany name: "+ gadgetCompany);
		System.out.println("gadgetModel name: "+ gadgetModel);
		System.out.println("Gadget price: "+ gadgetPrice);
		System.out.println("Gadget processor: "+ processor);
		System.out.println("Gadget color: "+ color);
		System.out.println("No.Of Gadgets : "+ noofGadgets);
		System.out.println("*********************************************");

	}
}*/
