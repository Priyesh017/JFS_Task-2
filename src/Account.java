/*
Problem Statement:
Create class Account with data member as Balance.
Create two constructors(no argument, and with argument) and perform following task:
a. Method to deposit the amount to the account
b. Method to withdraw the amount from the account
c. Method to display the Balance
*/

import java.util.Scanner;

public class Account {
    private double netBalance;
    Account() {
        netBalance = 0;
    }
    Account(double initialBalance) {
        this.netBalance = initialBalance;
    }
    void deposit(double depositAmount) {
        netBalance += depositAmount;
        System.out.println("Deposited successfully");
    }
    void withdraw(double withdrawAmount) {
        if(netBalance >= withdrawAmount) {
            netBalance -= withdrawAmount;
            System.out.println("Withdrawn successfully");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
    void display() {
        System.out.println("Current Balance: " + netBalance + "\n");
    }
    void bankFunction(Scanner sc) {
        boolean isContinue = true;
        while(isContinue) {
            System.out.println("""
                    Choose 1 to deposit the amount to the bank account
                    Choose 2 to withdraw the amount from the bank account
                    Choose 3 to close the bank account""");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch(choice) {
                case 1:
                    System.out.print("Enter amount to be deposited: ");
                    double inputDepositAmount = sc.nextDouble();
                    deposit(inputDepositAmount);
                    display();
                    break;
                case 2:
                    System.out.print("Enter amount to be withdrawn: ");
                    double inputWithdrawAmount = sc.nextDouble();
                    withdraw(inputWithdrawAmount);
                    display();
                    break;
                case 3:
                    isContinue = false;
                    System.out.println("The account has been closed\n");
                    break;
                default:
                    System.out.print("Enter valid choice\n");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account obj = null;
        System.out.print("Open an Account in a bank with initial deposit? (yes/no): ");
        String choice = sc.next().toLowerCase();
        switch(choice) {
            case "yes":
                System.out.print("Enter initial deposit: ");
                double initialDeposit = sc.nextDouble();
                obj = new Account(initialDeposit);
                System.out.println("An account has been created in bank with initial deposit");
                break;
            case "no":
                obj = new Account();
                System.out.println("An account has been created in bank without initial deposit");
                break;
            default:
                System.out.println("Invalid choice. Exited \n");
        }
        if (obj != null) {
            obj.display();
            obj.bankFunction(sc);
        }
    }
}
