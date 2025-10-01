package com.pluralsight;

public class Menu {
    public static void main(String[] args) {

        // Call the first displayMenu
        System.out.println("First menu display:");
        displayMenu();

        System.out.println(); // Empty line for separation

        // Call the second displayMenu
        System.out.println("Second menu display:");
        displayMenu();
    }


    public static void displayMenu() {
        // This method displays the menu with items and prices
        System.out.println("=== MENU ===");
        System.out.println("1. Coffee - $3.99");
        System.out.println("2. Tea - $2.99");
        System.out.println("3. Cookie - $1.99");

    }
}
