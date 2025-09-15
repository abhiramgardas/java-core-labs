import java.util.Scanner;

/**
 * Factorial Calculator Lab (Recursive)
 * 
 * This program calculates the factorial of a non-negative integer using recursion.
 * Demonstrates recursive programming concepts including base case and recursive step.
 * Factorial of n (n!) = n × (n-1) × (n-2) × ... × 2 × 1
 */
public class FactorialCalculator {
    
    /**
     * Calculates factorial using recursion
     * 
     * @param n The non-negative integer to calculate factorial for
     * @return The factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public static long factorialRecursive(int n) {
        // Base case: factorial of 0 or 1 is 1
        if (n == 0 || n == 1) {
            return 1;
        }
        
        // Input validation: factorial is not defined for negative numbers
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        
        // Recursive step: n! = n × (n-1)!
        return n * factorialRecursive(n - 1);
    }
    
    /**
     * Calculates factorial using iteration (for comparison)
     * 
     * @param n The non-negative integer to calculate factorial for
     * @return The factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public static long factorialIterative(int n) {
        // Input validation
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        
        // Base case: factorial of 0 or 1 is 1
        if (n == 0 || n == 1) {
            return 1;
        }
        
        // Iterative calculation
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        
        return result;
    }
    
    /**
     * Calculates factorial with detailed step-by-step output
     * 
     * @param n The non-negative integer to calculate factorial for
     * @param depth The current recursion depth (for indentation)
     * @return The factorial of n
     */
    public static long factorialWithSteps(int n, int depth) {
        // Create indentation based on recursion depth
        String indent = "  ".repeat(depth);
        
        // Base case
        if (n == 0 || n == 1) {
            System.out.println(indent + "Base case: factorial(" + n + ") = 1");
            return 1;
        }
        
        // Input validation
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        
        // Recursive step with detailed output
        System.out.println(indent + "Calculating factorial(" + n + ") = " + n + " × factorial(" + (n-1) + ")");
        long result = n * factorialWithSteps(n - 1, depth + 1);
        System.out.println(indent + "factorial(" + n + ") = " + n + " × " + (result / n) + " = " + result);
        
        return result;
    }
    
    /**
     * Calculates factorial with step-by-step output (wrapper method)
     * 
     * @param n The non-negative integer to calculate factorial for
     * @return The factorial of n
     */
    public static long factorialWithSteps(int n) {
        System.out.println("Calculating factorial(" + n + ") step by step:");
        return factorialWithSteps(n, 0);
    }
    
    /**
     * Calculates factorial using tail recursion (optimized)
     * 
     * @param n The non-negative integer to calculate factorial for
     * @param accumulator The accumulator for tail recursion
     * @return The factorial of n
     */
    public static long factorialTailRecursive(int n, long accumulator) {
        // Base case
        if (n == 0 || n == 1) {
            return accumulator;
        }
        
        // Input validation
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        
        // Tail recursive call
        return factorialTailRecursive(n - 1, n * accumulator);
    }
    
    /**
     * Wrapper method for tail recursive factorial
     * 
     * @param n The non-negative integer to calculate factorial for
     * @return The factorial of n
     */
    public static long factorialTailRecursive(int n) {
        return factorialTailRecursive(n, 1);
    }
    
    /**
     * Displays factorial results for a range of numbers
     * 
     * @param start The starting number
     * @param end The ending number
     */
    public static void displayFactorialTable(int start, int end) {
        System.out.println("Factorial Table:");
        System.out.println("n\t\tn!");
        System.out.println("-------------------");
        
        for (int i = start; i <= end; i++) {
            try {
                long result = factorialRecursive(i);
                System.out.println(i + "\t\t" + result);
            } catch (IllegalArgumentException e) {
                System.out.println(i + "\t\t" + "Error: " + e.getMessage());
            }
        }
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Factorial Calculator (Recursive)");
        System.out.println("This program calculates the factorial of a non-negative integer using recursion.");
        System.out.println("Factorial of n (n!) = n × (n-1) × (n-2) × ... × 2 × 1");
        System.out.println();
        
        // Get number from user
        System.out.print("Enter a non-negative integer: ");
        int n = scanner.nextInt();
        
        try {
            // Calculate factorial using different methods
            System.out.println();
            System.out.println("=== Factorial Calculation ===");
            
            long resultRecursive = factorialRecursive(n);
            long resultIterative = factorialIterative(n);
            long resultTailRecursive = factorialTailRecursive(n);
            
            System.out.println("Recursive method: " + n + "! = " + resultRecursive);
            System.out.println("Iterative method: " + n + "! = " + resultIterative);
            System.out.println("Tail recursive method: " + n + "! = " + resultTailRecursive);
            System.out.println("All methods agree: " + (resultRecursive == resultIterative && resultIterative == resultTailRecursive));
            
            // Show step-by-step calculation for small numbers
            if (n <= 5) {
                System.out.println();
                System.out.println("=== Step-by-Step Calculation ===");
                factorialWithSteps(n);
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Demonstrate with predefined examples
        System.out.println();
        System.out.println("=== Examples with Predefined Numbers ===");
        
        int[] testNumbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        for (int num : testNumbers) {
            try {
                long result = factorialRecursive(num);
                System.out.println(num + "! = " + result);
            } catch (IllegalArgumentException e) {
                System.out.println(num + "! = Error: " + e.getMessage());
            }
        }
        
        // Display factorial table
        System.out.println();
        displayFactorialTable(0, 10);
        
        // Performance analysis
        System.out.println();
        System.out.println("=== Performance Analysis ===");
        System.out.println("Recursive Factorial Characteristics:");
        System.out.println("- Time Complexity: O(n)");
        System.out.println("- Space Complexity: O(n) due to recursion stack");
        System.out.println("- Base Case: factorial(0) = factorial(1) = 1");
        System.out.println("- Recursive Step: factorial(n) = n × factorial(n-1)");
        System.out.println("- Can cause stack overflow for very large n");
        
        // Comparison with iterative approach
        System.out.println();
        System.out.println("=== Comparison with Iterative Approach ===");
        System.out.println("Recursive:");
        System.out.println("- More intuitive and readable");
        System.out.println("- Higher space complexity due to call stack");
        System.out.println("- Can cause stack overflow for large inputs");
        System.out.println();
        System.out.println("Iterative:");
        System.out.println("- Lower space complexity (O(1))");
        System.out.println("- No risk of stack overflow");
        System.out.println("- Slightly more efficient");
        
        // Warning about large numbers
        System.out.println();
        System.out.println("=== Important Notes ===");
        System.out.println("- Factorial grows very rapidly!");
        System.out.println("- 20! = 2,432,902,008,176,640,000");
        System.out.println("- 21! overflows long data type");
        System.out.println("- Use BigInteger for larger factorials");
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
