package com.langfundamentals.constructors1;



class Animal {
    String color;
    int age;

    Animal(String color, int age) {
        this.color = color;
        this.age = age;
        System.out.println("Animal parameterised constructor called");
    }

    void animalInfo() {
        System.out.println("Color: " + color + " Age: " + age); 
    }
}

class Dog extends Animal {
    String breed;

    Dog(String color, int age, String breed) {
        super(color, age); // Passes color and age to Animal 
        this.breed = breed;
        System.out.println("Dog parameterised constructor called"); 
    }

    void dogInfo() {
        animalInfo(); // Calling parent class functionality directly 
        System.out.println("Breed: " + breed); 
    }

    public static void main(String[] args) {
        System.out.println("Main method started");
        Dog d = new Dog("White", 3, "Golden Retriever"); 
        d.dogInfo();
    }
}
