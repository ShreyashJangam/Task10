package org.studyeasy;

import java.util.Scanner;

/**
 * Main application demonstrating exception handling
 */
public class ExceptionHandlingApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            // Runtime exception example
            System.out.print("Enter first number: ");
            int a = scanner.nextInt();

            System.out.print("Enter second number: ");
            int b = scanner.nextInt();

            int result = CalculatorService.divide(a, b);
            System.out.println("Division Result: " + result);

            // Checked exception example
            System.out.print("Enter age: ");
            int age = scanner.nextInt();

            CalculatorService.validateAge(age);

        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed");
            e.printStackTrace();

        } catch (InvalidAgeException e) {
            System.out.println("Validation Error: " + e.getMessage());
            e.printStackTrace();

        } catch (Exception e) {
            System.out.println("Unexpected error occurred");
            e.printStackTrace();

        } finally {
            scanner.close();
            System.out.println("Resources cleaned up (scanner closed)");
        }

        System.out.println("Program execution completed safely");
    }
}
