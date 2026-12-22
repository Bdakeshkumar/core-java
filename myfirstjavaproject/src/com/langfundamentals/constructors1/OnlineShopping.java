package com.langfundamentals.constructors1;


class Product {

    int productId;
    String productName;
    String brand;
    double price;
    int warranty;

    // Parameterized Constructor
    Product(int productId, String productName, String brand,
            double price, int warranty) {

        this.productId = productId;
        this.productName = productName;
        this.brand = brand;
        this.price = price;
        this.warranty = warranty;
    }

    // Copy Constructor
    Product(Product p) {
        this.productId = p.productId;
        this.productName = p.productName;
        this.brand = p.brand;
        this.price = p.price;
        this.warranty = p.warranty;
    }

    // Display Method
    void display() {
        System.out.println("Product ID   : " + productId);
        System.out.println("Product Name : " + productName);
        System.out.println("Brand        : " + brand);
        System.out.println("Price        : ₹" + price);
        System.out.println("Warranty     : " + warranty + " Years");
        System.out.println("-----------------------------");
    }
}

public class OnlineShopping {

    public static void main(String[] args) {

        // Original Product
        Product p1 = new Product(101, "Galaxy S24", "Samsung", 79999, 2);

        // Copy Product
        Product p2 = new Product(p1);

        // Modify only Product ID
        p2.productId = 201;

        System.out.println("Original Product Details");
        p1.display();

        System.out.println("Copied Product Details");
        p2.display();
    }
}
