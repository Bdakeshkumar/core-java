package com.langfundamentals.constructors1;

class Vehicle {
    String model;
    String brand;
    double price;

    // Explicit No-Arg Constructor required to avoid compile-time errors 
    Vehicle() {
        System.out.println("no-arg constructor called from Vehicle");
    }

    // Parameterised Constructor [5]
    Vehicle(String model, String brand, double price) {
        this.model = model;
        this.brand = brand;
        this.price = price;
        System.out.println("Parameterised constructor called from Vehicle");
    }
}

class Car extends Vehicle {
    Car() {
        // super(); // JVM calls this implicitly [8, 9]
        System.out.println("no-arg constructor called from Car"); 
    }

    public static void main(String[] args) {
        System.out.println("Main method started");
        Car c = new Car(); 
        System.out.println("Main method ended"); 
    }
}