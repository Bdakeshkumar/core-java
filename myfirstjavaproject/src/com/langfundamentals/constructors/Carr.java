package com.langfundamentals.constructors;

class Vehiclee {

    String brand;
    int model;

    Vehiclee() {
        System.out.println("Vehicle No-Arg Constructor");
    }

    Vehiclee(String brand, int model) {
        System.out.println("Vehicle Parameterized Constructor");
        this.brand = brand;
        this.model = model;
    }

   
}

public class Carr extends Vehiclee {

    Carr() {
        System.out.println("Car No-Arg Constructor");
    }

    Carr(String brand, int model) {
        super(brand, model);
        System.out.println("Car Parameterized Constructor");
    }
    void show() {
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
    }

    
    public static void main(String[] args) {

        Carr c1 = new Carr();
        c1.show();

        System.out.println();

        Carr c2 = new Carr("Hyundai", 2025);
        c2.show();
    }
}