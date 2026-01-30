package org.studyeasy;

/**
 * Demonstrates runtime exceptions and manual exception throwing
 */
public class CalculatorService {

    public static int divide(int a, int b) {
        return a / b; // May throw ArithmeticException
    }

    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
        System.out.println("Age validated successfully");
    }
}
