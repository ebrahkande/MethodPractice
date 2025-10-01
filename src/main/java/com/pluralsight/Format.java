package com.pluralsight;

import javax.swing.*;

public class Format {
    public static void main(String[] args) {

        String firstName = "Bob";
        String lastName = "Smith";

        System.out.println("--- Direct Print ---");
        System.out.println("Formatted Name (Direct Call): " + formatName(firstName, lastName));

        String formattedName = formatName(firstName, lastName);

        System.out.println("\n--- Variable Print ---");
        System.out.println("Formatted Name (Variable): " + formattedName);
    }

    public static String formatName(String first, String last) {

        String formattedString = last + ", " + first;

        return formattedString;
    }

}
