package objectorienteddevelopment;

import java.util.Arrays;

public class App {
    record Product2 (String name, Double price, int quantity){};

//    static Product[] products = {
//            new Product("steamer", 10.00, 50),
//            new Product("hair pins", 5.75, 100),
//            new Product("chargers", 13.99, 5)
//    };

    public static void main(String[] args) {
        Product[] products = {
                new Product("steamer", 10.00, 50),
                new Product("hair pins", 5.75, 100),
                new Product("chargers", 13.99, 5)
        };

        Product.printItems(products);
        Product.printItemsTotals(products);
        Product.changePrice(products[0], 2.00);
        Product.printItems(products);

    }

//    static void printItems() {
//        System.out.println(Arrays.toString(products));
//    }
//
//    static void printItemsTotals() {
//        double total = 0.0;
//
//        for (Product p : products) {
//            total += p.price * p.quantity;
//        }
//
//        System.out.println("Total of all products: " + total);
//    }
}

class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, Double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    static void printItems(Product[] products) {
        for (Product p : products) {
            System.out.println("Product: " + p.name + " for $" + String.format("%.2f", p.price) + " each and we have " + p.quantity + " available.");
        }
    }

    static void printItemsTotals(Product[] products) {
        double total = 0.0;

        for(Product p : products) {
            total += p.price * p.quantity;
        }

        System.out.println("Total of all products: " + total);
    }

    static void changePrice(Product p, double newPrice) {
        p.price = newPrice;
    }
}