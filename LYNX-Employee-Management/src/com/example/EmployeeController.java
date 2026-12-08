package com.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class EmployeeController {

    private final EmployeeDao employeeDao;
    private final Scanner keyboard = new Scanner(System.in);

    public EmployeeController(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    public void start(){

        boolean running = true;

        while(running){
            System.out.println("");
            displayMenu();
            System.out.print("Enter choice: ");
            String choice = keyboard.nextLine();

            switch(choice){
                case "1":
                    System.out.println("Income Calculator");
                    calculateIncome();
                    break;
                case "2":
                    System.out.println("Team Division");
                    calculateTeamDivision();
                    break;
                case "3":
                    System.out.println("View Employee");
                    viewEmployee();
                    break;
                case "0":
                    System.out.println("End!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;              
            }            
        }    
    }

    public void displayMenu(){

        System.out.println("LYNX Software Systems");
        System.out.println("Enter 1(Income calculator), 2(Team division), 3(View Employee), 0(Exit)");
    }

    public void calculateIncome(){     

        try {
            System.out.print("Hours worked: ");
            String hours = keyboard.nextLine();
            int hoursConverted = Integer.parseInt(hours);

            System.out.print("Hourly pay: ");
            double pay = keyboard.nextDouble();
            keyboard.nextLine();

            double result = hoursConverted * pay;
            System.out.println("Total: $" + result);

        } catch (NumberFormatException e) {
            // Handles invalid input when hours worked is not a number.
            System.out.println("Hours worked must be a number!");

        } catch (InputMismatchException e) {
            // Handles invalid input when hourly pay is not a number.
            System.out.println("Hourly pay must be a number!");
            keyboard.nextLine();
        }
    }

    public void calculateTeamDivision(){

        try {
            System.out.print("Enter number of groups for 100 employees: ");
            int groups = keyboard.nextInt();
            keyboard.nextLine();

            int result = 100 / groups;
            System.out.println(result + " people per group!");

        } catch (InputMismatchException e) {
            // Handles invalid input when the number of groups is not a number.
            System.out.println("Group must be a number!");
            keyboard.nextLine();

        } catch (ArithmeticException e) {
            // Handles division by zero when the user enters zero groups.
            System.out.println("Cannot divide by zero!");
        }
    }

    public void viewEmployee(){    

        try {
            Employee employee = null;
            employee.getName();

        } catch (NullPointerException e) {
            // Handles the exception when attempting to access a null employee.
            System.out.println("Please contact customer support for this error!");
        }
    }

}