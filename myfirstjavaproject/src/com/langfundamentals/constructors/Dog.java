/*package com.langfundamentals.constructors;

class Animall {

    String name;
    int age;

    Animall() {
        System.out.println("Animal No-Arg Constructor");
    }

    Animall(String name, int age) {
        System.out.println("Animal Parameterized Constructor");
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Animal Name : " + name);
        System.out.println("Animal Age  : " + age);
    }
}

public class Dog extends Animal {

    Dog() {
        super();
        System.out.println("Dog No-Arg Constructor");
    }

    Dog(String name, int age) {
        super(name, age);
        System.out.println("Dog Parameterized Constructor");
    }

    public static void main(String[] args) {

        Dog d1 = new Dog();
        d1.display();

        System.out.println();

        Dog d2 = new Dog("Tommy", 5);
        d2.display();
    }
}*/