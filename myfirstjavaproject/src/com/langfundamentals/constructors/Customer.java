package com.langfundamentals.constructors;
class Person {
    // Instance variables in the Parent class [3]
    int cid;
    int age;
    String name;
    String city;

    // No-arg constructor [4, 5]
    Person() {
        // super(); // Implicitly calls the Object class constructor [5, 6]
        System.out.println("no-arg constructor called from Person");
    }

    // Parameterised constructor generated using fields [7]
    Person(int cid, int age, String name, String city) {
        this.cid = cid;
        this.age = age;
        this.name = name;
        this.city = city;
        System.out.println("Parameterised constructor called from Person");
    }
}

class Customer extends Person { // Inheritance: Customer is a Person [2, 3]
    
    // No-arg constructor [4, 8]
    Customer() {
        // super(); // Implicitly calls Person's no-arg constructor [5, 6]
        System.out.println("no-arg constructor called from Customer");
    }

    // Parameterised constructor [9, 10]
    Customer(int cid, int age, String name, String city) {
        // Explicitly calling the parent constructor to pass values [7, 11, 12]
        super(cid, age, name, city); 
        System.out.println("Parameterised constructor called from Customer");
    }

    // Method to display information using parent class properties [9, 13]
    void info() {
        System.out.println("Customer ID: " + cid);
        System.out.println("Customer Name: " + name);
        System.out.println("Customer Age: " + age);
        System.out.println("Customer City: " + city);
    }

    public static void main(String[] args) {
        System.out.println("Main method started from Customer class");

        // 1. Creating an object using the no-arg constructor [5, 8]
        Customer c1 = new Customer();
        c1.info(); // Displays default values (0 and null) [9]

        System.out.println("------------------------------------");

        // 2. Creating an object using the parameterised constructor [7, 10]
        Customer c2 = new Customer(101, 22, "Ram", "Hyderabad");
        c2.info(); // Displays the passed values [7]
    }
}