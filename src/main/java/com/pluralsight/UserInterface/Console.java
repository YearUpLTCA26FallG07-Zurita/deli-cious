
package com.pluralsight.UserInterface;

import java.util.Scanner;

public class Console {

    private static final Scanner scanner = new Scanner(System.in);

    public static String promptForString(String prompt){
        String commandYellow = "\u001B[38;2;255;190;0m";
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static int ENTER_YOUR_COMMAND(){

        int result;
        String commandYellow = "\u001B[38;2;255;190;0m";

        while(true){
            try{

                System.out.print(commandYellow + "Enter your command: ");
                result = scanner.nextInt();
                scanner.nextLine();
                return result;
            } catch (Exception e) {
                System.out.println("Invalid input, please enter a number.");
                scanner.nextLine();
            }
        }

    }
    public static int promptForDouble(String prompt){

        double result;

        while(true){
            try{

                System.out.print(prompt);
                result = scanner.nextDouble();
                scanner.nextLine();
                return (int) result;
            } catch (Exception e) {
                System.out.println("Invalid input, please enter a float number.");
                scanner.nextLine();
            }
        }

    }

}