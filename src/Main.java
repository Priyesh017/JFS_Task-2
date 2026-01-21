import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isContinue = true;
        while(isContinue) {
            System.out.println("Choose A: Person Class Fundamentals");
            System.out.println("Choose B: Product Inventory System");
            System.out.println("Choose C: Bank Account Simulation");
            System.out.println("Choose D: Employee Inheritance Model");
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