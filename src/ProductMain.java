/*
Problem Statement:
Create class Product(pid, price, quantity) with parameterized constructor
Create a main function in different class(say ProductMain) and perform following task:
a. Accept five product information from user and store in array
b. Find Pid of the product with the highest price
c. Create method(with array of product's object as argument) in ProductMain class to
calculate and return the total amount spent on all products
(amount spent on single product = price of product * quantity of product)
*/

import java.util.Scanner;

class Product {
    int pid;
    double price;
    int quantity;
    Product(int pid, double price, int quantity) {
        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }
}

public class ProductMain {
    static void highestPrice(Product[] products) {
        double maxPrice = Double.MIN_VALUE;
        int pidOfMaxPrice = -1;
        for (Product product : products) {
            if (product.price > maxPrice) {
                maxPrice = product.price;
                pidOfMaxPrice = product.pid;
            }
        }
        System.out.println("The product with pid: " + pidOfMaxPrice + " has the highest price: " + maxPrice);
    }
    static double totalAmountSpent(Product[] products) {
        double totaAmountSpent = 0;
        for(Product product : products) {
            totaAmountSpent += product.price * product.quantity;
        }
        return totaAmountSpent;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of product info to be used: ");
        int numberOfProducts = sc.nextInt();
        Product[] products = new Product[numberOfProducts];
        for(int i = 0; i < numberOfProducts; i++) {
            System.out.println("Enter the information of product: " + i + 1);
            System.out.print("Enter ID: ");
            int pid = sc.nextInt();
            System.out.print("Enter price: ");
            double price = sc.nextDouble();
            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();
            products[i] = new Product(pid, price, quantity);
        }
        highestPrice(products);
        System.out.println("Total amount spent on all products: " +totalAmountSpent(products) + "\n");
    }
}