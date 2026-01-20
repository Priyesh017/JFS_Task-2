import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isContinue = true;
        while(isContinue) {
            System.out.println("Choose A: Create a class Person with properties(name and age) with following features\n" +
                    "a. Default age should be 18;\n" +
                    "b. A person object can be initialized with name and age\n" +
                    "c. Method to display name and age of person");
            System.out.println("Choose B: Create class Product(pid, price, quantity) with parameterized constructor. Create a main function in different class(say ProductMain) and perform following task:\n" +
                    "a. Accept five product information from user and store in array\n" +
                    "b. Find Pid of the product with the highest price\n" +
                    "c. Create method(with array of product's object as argument) in ProductMain class to\n" +
                    "calculate and return the total amount spent on all products\n" +
                    "(amount spent on single product = price of product * quantity of product)");
            System.out.println("Choose C: Create class Account with data member as Balance. Create two constructors(no argument, and with argument) and perform following task:\n" +
                    "a. Method to deposit the amount to the account\n" +
                    "b. Method to withdraw the amount from the account\n" +
                    "c. Method to display the Balance");
            System.out.println("Choose D: Define a base class Person with attributes name and age\n" +
                    "Create a subclass Employee that inherits from Person and adds attributes like employeeID and salary\n" +
                    "Use the super keyword to initialize the Person attributes in the Employee Constructor");
            System.out.println("Choose X: Exit the loop");
            System.out.print("Enter your choice: ");
            char choice = sc.next().charAt(0);
            switch(choice) {
                case 'A':
                    Person.main(args);
                    break;
                case 'B':
                    ProductMain.main(args);
                    break;
                case 'C':
                    Account.main(args);
                    break;
                case 'D':
                    Employee.main(args);
                    break;
                case 'X':
                    isContinue = false;
                    System.out.println("Loop Exited");
                    break;
                default:
                    System.out.println("Enter a valid option\n");
            }
        }
        sc.close();
    }
}