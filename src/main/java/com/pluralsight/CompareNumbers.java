package com.pluralsight;

public class CompareNumbers {
    public static void main(String[] args) {

        // Test values
        int testIntEven = 8;
        int testIntOdd = 5;
        double testDoublePositive = 10.5;
        double testDoubleNegative = -3.2;
        double testDoubleZero = 0.0;

        // Testing isEven(int number)
        System.out.println("--- Testing isEven(int number) ---");
        System.out.println(testIntEven + " is even: " + isEven(testIntEven));
        System.out.println(testIntOdd + " is even: " + isEven(testIntOdd));
        System.out.println("5 is even (Example): " + isEven(5));


        // Testing isPositive(double number)
        System.out.println("\n--- Testing isPositive(double number) ---");
        System.out.println(testDoublePositive + " is positive: " + isPositive(testDoublePositive));
        System.out.println(testDoubleNegative + " is positive: " + isPositive(testDoubleNegative));
        System.out.println(testDoubleZero + " is positive: " + isPositive(testDoubleZero));
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static boolean isPositive(double number) {
        return number > 0;
    }
}
