// JAVA BANKING PROGRAM 

import java.util.Scanner;

public class BankingSystem{

    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        double balance = 100;

        boolean isRunning = true;

        int choice;

        while(isRunning){

                System.out.println("*************");
        System.out.println("Banking System");
        System.out.println("*************");

        System.out.println("1. SHOW BALANCE");
        System.out.println("2. DEPOSITE BALANCE");
        System.out.println("3. WITHDRAW BALANCE");
        System.out.println("4. EXIT ");

        System.out.print("Enter Your Choice (1-4): ");
        choice = scanner.nextInt();

        switch(choice){
            case 1 -> showBalance(balance);
            case 2-> balance += deposit();
            case 3 -> balance -= withdraw(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("INVALID CHOICE !!");
        }


        }

        System.out.println("************************");
        System.out.println("Thank You Have a Good Day !! ");
        System.out.println("************************");


    }

    static void showBalance(double balance){
        System.out.println("**************");
        System.out.printf("$%.2f\n",balance);
    }

    static double deposit(){

         double amount;

         System.out.println("Enter Amount to be Deposited : ");
         amount = scanner.nextDouble();
         
         if(amount < 0){
            System.out.println("Amount Can't be Negative.. ");

            return 0;

         } else{
             return amount;

         }

        
    }

    static double withdraw(double balance){
        double amount;

        System.out.print("Enter Amount to be Withdrawn : ");
        amount = scanner.nextDouble();

        if(amount>balance){
            System.out.println("Insufficient Fund **");

            return 0;

        } else if(amount < 0){
            System.out.println("Amount can't be Negative..");
            return 0;
        }
        else{
            return amount;
        }

    }

}
