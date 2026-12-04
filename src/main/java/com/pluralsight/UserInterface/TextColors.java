package com.pluralsight.UserInterface;

import com.pluralsight.DeliDataManager.Ingredients;

import java.util.Scanner;

public class TextColors {

    private static final Scanner scanner = new Scanner(System.in);
    static String RESET = "\u001B[0m";
    public static String BOLD = "\u001B[1m";
    public static String ITALIC = "\u001B[3m";
    public static String UNDERLINE = "\u001B[4m";
    public static String BOLD_ITALIC = "\u001B[1m\u001B[3m";
    public static String BOLD_ITALIC_OFF = "\u001B[22m\u001B[23m";
    public static String BOLD_UNDERLINE     = "\u001B[1m\u001B[4m";
    public static String BOLD_UNDERLINE_OFF = "\u001B[22m\u001B[24m";

    public static String errorRed = "\u001B[38;2;186;32;58m";
    public static String warningOrange = "\u001B[38;2;205;119;62m";
    public static String commandYellow = "\u001B[38;2;255;190;0m";
    public static String headerYellow = "\u001B[38;2;232;221;102m";
    public static String confirmGreen = "\u001B[38;2;0;204;113m";
    public static String menuBlue = "\u001B[38;2;157;191;229m";
    public static String instructWhite = "\u001B[38;2;255;255;255m";

    //todo TITLE:                 color = ... , text = DELIcious ASCII Logo

    // Holds the tan-gradient border string that separates pages from one another.
    public static void BORDER(){
        RESET = "\u001B[0m";

        String tan4 = "\u001B[38;2;130;59;40m";    // Darkest tan shade
        String tan3 = "\u001B[38;2;160;101;64m";   //  |
        String tan2 = "\u001B[38;2;216;154;90m";   //  V
        String tan1 = "\u001B[38;2;249;197;144m";  // Lightest tan shade

        System.out.println(BOLD + tan4 + "=".repeat(6) + tan3 + "=".repeat(6) + tan2 + "=".repeat(6)
                + tan1 + "=".repeat(21)
                + tan2 + "=".repeat(6) + tan3 + "=".repeat(6) + tan4 + "=".repeat(6) + RESET);
    }

    //Holds the white-colored instruction string that communicates to the customer what needs to be done.
    public static void INSTRUCT(String bodyText){
        System.out.println(instructWhite + BOLD_ITALIC + bodyText + "\n" + RESET);
    }

    //Holds the golden-colored command prompt with scanner built-in.
    public static int ENTER_YOUR_COMMAND() {
        int result;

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

    //Holds the red-colored error string for exception handling and other errors.
    public static String ERROR(String bodyText) {
        bodyText = "ERROR: " + bodyText;
        String border = BOLD + "=".repeat(longestLine(bodyText));

        return errorRed + BOLD_ITALIC
                + border + "\n"
                + bodyText + "\n"
                + border + "\n" + RESET;
    }

    //Holds the orange-colored warning string that alerts the customer prior to carrying out certain actions.
    public static void WARN(String bodyText) {
        bodyText = "WARNING: " + bodyText;
        String border = BOLD + "=".repeat(longestLine(bodyText));

        System.out.println(warningOrange + BOLD_ITALIC
                + border + "\n"
                + bodyText + "\n"
                + border + "\n" + RESET);
    }

    //Holds the green-colored confirmation string that verifies a process has succeeded.
    public static void CONFIRM(String bodyText) {
        bodyText = "SUCCESS: " + bodyText;
        String border = BOLD + "=".repeat(longestLine(bodyText));

        System.out.print(confirmGreen + BOLD_ITALIC
                + border + "\n"
                + bodyText + "\n"
                + border + "\n" + RESET);
    }

    //Holds the light-blue-colored listing string that specifically displays menu options.
    public static void MENU_LISTING(String bodyText){
        String menuBlue = "\u001B[38;2;157;191;229m";

        System.out.println(menuBlue + bodyText + "\n" + RESET);
    }
    public static <T> void MENU_LISTING(T item){
        System.out.println(menuBlue + item + RESET);
    }

    //Holds the light-yellow-colored header string that identifies which area of menu navigation the program is currently on.
    public static void PAGE_HEADER(String headerText){
        BORDER();
        System.out.println(headerYellow + BOLD_ITALIC + headerText + BOLD_ITALIC_OFF);
        BORDER();
    }

    private static int longestLine(String text) {
        int longest = 0;
        for (String line : text.split("\n")) {
            String visible = line.replaceAll("\u001B\\[[;\\d]*m", "");
            if (visible.length() > longest) {
                longest = visible.length();
            }
        }
        return longest;
    }

    //todo Receipt format           color = ...

}
