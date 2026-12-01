package com.pluralsight.UserInterface;

import java.util.Scanner;

public class TextColors {

    private static final Scanner scanner = new Scanner(System.in);
    static String RESET = "\u001B[0m";
    static String BOLD = "\u001B[1m";

    //todo TITLE:                   color = ... , text = DELIcious ASCII Logo

    // Generic Text Formatting

    // Holds the tan-gradient border string that separates pages from one another.
    // Takes in the body text as a String argument.
    public static void BORDER(String bodyText) {
        RESET = "\u001B[0m";

        String tan4 = "\u001B[38;2;130;59;40m";    // Darkest tan shade
        String tan3 = "\u001B[38;2;160;101;64m";   //  |
        String tan2 = "\u001B[38;2;216;154;90m";   //  V
        String tan1 = "\u001B[38;2;249;197;144m";  // Lightest tan shade

        String border = BOLD + tan4 + "=".repeat(6) + tan3 + "=".repeat(6) + tan2 + "=".repeat(6)
                + tan1 + "=".repeat(21)
                + tan2 + "=".repeat(6) + tan3 + "=".repeat(6) + tan4 + "=".repeat(6) + "\n" + RESET;

        System.out.println(border + bodyText);
    }

    //todo INSTRUCTION:             color = ...

    //Holds the golden-colored command prompt with scanner built-in.
    public static int ENTER_YOUR_COMMAND() {

        int result;
        String commandYellow = "\u001B[38;2;255;190;0m";
        String errorRed = "\u001B[38;2;186;32;58m";

        while (true) {
            try {

                System.out.print(commandYellow + "Enter your command: " + RESET);
                result = scanner.nextInt();
                scanner.nextLine();
                return result;
            } catch (Exception e) {
                String border = BOLD + "=".repeat(41) + "\n";

                System.out.print(errorRed + border + "INVALID ENTRY: Enter only numeric values.\n" + border + RESET);
                scanner.nextLine();
            }
        }
    }

    //Holds the red-colored
    public static void ERROR(String bodyText){

        String errorRed = "\u001B[38;2;186;32;58m";
        String border = BOLD + "=".repeat(bodyText.length()) + "\n";

        System.out.print(errorRed + border + bodyText + "\n" + border + RESET);
    }


    //todo Warning color            color = ...
    //todo Confirmation color       color = ...

    // Data Output Formatting
    //todo Command listing          color = ...
    //todo Menu listing color       color = ...
    //todo Receipt format           color = ...

}
