/*
Problem Statement:
Create a class Person with properties(name and age) with following features
a. Default age should be 18;
b. A person object can be initialized with name and age
c. Method to display name and age of person
*/

import java.util.Scanner;

public class Person {
    int age;
    String name;
    Person() {
        this.age = 18;
    }
    Person(String name) {
        this();
        this.name = name;
    }
    Person(int age, String name) {
        this.age = age;
        this.name = name;
    }
    public void display() {
        System.out.println("The name of the person is " + name  + " whose age is " + age + "\n");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String inputName = sc.nextLine();
        System.out.print("Want to provide an age? (yes/no): ");
        String choice = sc.nextLine().toLowerCase();
        Person obj;
        switch(choice) {
            case "yes":
                System.out.print("Enter age: ");
                int inputAge = sc.nextInt();
                obj = new Person(inputAge, inputName);
                obj.display();
                break;
            case "no":
                System.out.println("No age provided. Default age is 18.");
                obj = new Person(inputName);
                obj.display();
                break;
            default:
                System.out.print("Enter valid choice");
        }
    }
}
