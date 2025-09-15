import java.util.Scanner;

/**
 * Simple Calculator Lab
 * 
 * This program acts as a simple calculator that takes two numbers and an operator
 * (+, -, *, /) as input from the user and prints the result.
 * Uses a switch statement to handle different operations.
 */
public class SimpleCalculator {
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Welcome to the Simple Calculator!");
        System.out.println("Supported operations: +, -, *, /");
        System.out.println();
        
        // Get first number from user
        System.out.print("Enter the first number: ");
        double firstNumber = scanner.nextDouble();
        
        // Get operator from user
        System.out.print("Enter the operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);
        
        // Get second number from user
        System.out.print("Enter the second number: ");
        double secondNumber = scanner.nextDouble();
        
        // Variable to store the result
        double result = 0;
        boolean validOperation = true;
        
        // Use switch statement to handle different operations
        switch (operator) {
            case '+':
                // Addition operation
                result = firstNumber + secondNumber;
                break;
                
            case '-':
                // Subtraction operation
                result = firstNumber - secondNumber;
                break;
                
            case '*':
                // Multiplication operation
                result = firstNumber * secondNumber;
                break;
                
            case '/':
                // Division operation - check for division by zero
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } else {
                    System.out.println("Error: Division by zero is not allowed!");
                    validOperation = false;
                }
                break;
                
            default:
                // Handle invalid operators
                System.out.println("Error: Invalid operator! Please use +, -, *, or /");
                validOperation = false;
                break;
        }
        
        // Display the result if the operation was valid
        if (validOperation) {
            System.out.println();
            System.out.println("Result: " + firstNumber + " " + operator + " " + secondNumber + " = " + result);
        }
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
