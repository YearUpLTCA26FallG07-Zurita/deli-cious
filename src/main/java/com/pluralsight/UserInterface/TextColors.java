package com.pluralsight.UserInterface;

public class TextColors {

    static String RESET = "\u001B[0m";
    //todo TITLE:                   color = ... , text = DELIcious ASCII Logo

    // Generic Text Formatting

    /**
     * Holds the tan-gradient border string that separates pages from one another.
     */
    public static String BORDER() {
        String RESET = "\u001B[0m";

        String b1 = "\u001B[38;2;130;59;40m";    // #502519 darkest
        String b2 = "\u001B[38;2;160;101;64m";  // #D18454
        String b3 = "\u001B[38;2;216;154;90m";  // #D89A5A
        String b4 = "\u001B[38;2;249;197;144m"; // #FFB66D lightest

        String dash = "=";
        String line = "\u001B[1m" + b1 + dash.repeat(6) + b2 + dash.repeat(6) + b3 + dash.repeat(6)
                + b4 + dash.repeat(21)
                + b3 + dash.repeat(6) + b2 + dash.repeat(6) + b1 + dash.repeat(6) + "\n" + RESET;
        return line;
    }

    //todo INSTRUCTION:             color = ...

    //todo COMMAND:                 color = ... , text = "Enter your command"
    public static int ENTER_YOUR_COMMAND() {
        return Console.promptForInt("\u001B[38;2;255;190;0m" + "Enter your command: " + RESET);
    }

    // Input Response Formatting
    //todo ERROR:                   color = ...
    //todo COMMAND_ERROR            color = ... , text = "Invalid entry. Please try again."
    //todo Warning color            color = ...
    //todo Confirmation color       color = ...

    // Data Output Formatting
    //todo Command listing          color = ...
    //todo Menu listing color       color = ...
    //todo Receipt format           color = ...

}
