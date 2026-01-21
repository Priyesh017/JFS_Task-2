/*
Problem Statement:
Define a base class Person with attributes name and age
Create a subclass Employee that inherits from Person and adds attributes like employeeID and salary
Use the super keyword to initialize the Person attributes in the Employee Constructor
*/

import java.util.Scanner;

public class Employee extends Person {
    Employee(int age, String name) {
        super(age, name);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        int inputEmployeeID = sc.nextInt();
        System.out.print("Enter Salary: ");
        double inputSalary = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String inputName = sc.nextLine();
        System.out.print("Enter age: ");
        int inputAge = sc.nextInt();
        Employee obj = new Employee(inputAge, inputName);
        System.out.println("Employee Details:\n"
                + "Name: " + obj.name + "\n"
                + "Age: " + obj.age + "\n"
                + "Employee ID: " + inputEmployeeID + "\n"
                + "Salary: " + inputSalary + "\n");
    }
}
