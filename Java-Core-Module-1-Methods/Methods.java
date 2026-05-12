/*
 * Methods in Java:
 * A method is a block of code that performs a specific task.
 *
 * Types:
 * 1. Non-Parameterized Method
 * 2. Parameterized Method
 */

public class Methods {

    // NON-PARAMETERIZED METHOD
    // Real-time example: displaying welcome message
    public void displayMessage() {
        System.out.println("Welcome to Java Programming");
    }

    // PARAMETERIZED METHOD
    // Real-time example: calculating sum of two numbers

    public void addNumbers(int a, int b) {
        int sum = a + b;
        System.out.println("Sum of two numbers: " + sum);
    }

    public static void main(String[] args) {

        // Creating object to call methods
        Methods obj = new Methods();

        // Calling non-parameterized method
        obj.displayMessage();

        // Calling parameterized method
        obj.addNumbers(10, 20);
    }
}