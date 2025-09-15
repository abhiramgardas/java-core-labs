import java.util.Scanner;

/**
 * Fibonacci Sequence Lab (Recursive)
 * 
 * This program finds the Nth term in the Fibonacci sequence using recursion.
 * The Fibonacci sequence is: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, ...
 * Each term is the sum of the two preceding terms.
 */
public class FibonacciSequence {
    
    /**
     * Calculates the Nth Fibonacci number using recursion
     * 
     * @param n The position in the Fibonacci sequence (0-based)
     * @return The Nth Fibonacci number
     * @throws IllegalArgumentException if n is negative
     */
    public static long fibonacciRecursive(int n) {
        // Input validation
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci sequence is not defined for negative numbers");
        }
        
        // Base cases: F(0) = 0, F(1) = 1
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        // Recursive step: F(n) = F(n-1) + F(n-2)
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }
    
    /**
     * Calculates the Nth Fibonacci number using iteration (for comparison)
     * 
     * @param n The position in the Fibonacci sequence (0-based)
     * @return The Nth Fibonacci number
     * @throws IllegalArgumentException if n is negative
     */
    public static long fibonacciIterative(int n) {
        // Input validation
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci sequence is not defined for negative numbers");
        }
        
        // Base cases
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        // Iterative calculation
        long prev2 = 0; // F(n-2)
        long prev1 = 1; // F(n-1)
        long current = 0;
        
        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        
        return current;
    }
    
    /**
     * Calculates Fibonacci with detailed step-by-step output
     * 
     * @param n The position in the Fibonacci sequence
     * @param depth The current recursion depth (for indentation)
     * @return The Nth Fibonacci number
     */
    public static long fibonacciWithSteps(int n, int depth) {
        // Create indentation based on recursion depth
        String indent = "  ".repeat(depth);
        
        // Input validation
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci sequence is not defined for negative numbers");
        }
        
        // Base cases
        if (n == 0) {
            System.out.println(indent + "Base case: F(0) = 0");
            return 0;
        }
        if (n == 1) {
            System.out.println(indent + "Base case: F(1) = 1");
            return 1;
        }
        
        // Recursive step with detailed output
        System.out.println(indent + "Calculating F(" + n + ") = F(" + (n-1) + ") + F(" + (n-2) + ")");
        long result1 = fibonacciWithSteps(n - 1, depth + 1);
        long result2 = fibonacciWithSteps(n - 2, depth + 1);
        long result = result1 + result2;
        System.out.println(indent + "F(" + n + ") = " + result1 + " + " + result2 + " = " + result);
        
        return result;
    }
    
    /**
     * Calculates Fibonacci with step-by-step output (wrapper method)
     * 
     * @param n The position in the Fibonacci sequence
     * @return The Nth Fibonacci number
     */
    public static long fibonacciWithSteps(int n) {
        System.out.println("Calculating F(" + n + ") step by step:");
        return fibonacciWithSteps(n, 0);
    }
    
    /**
     * Generates the first N Fibonacci numbers
     * 
     * @param n The number of Fibonacci numbers to generate
     * @return An array containing the first N Fibonacci numbers
     */
    public static long[] generateFibonacciSequence(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Cannot generate negative number of Fibonacci numbers");
        }
        
        if (n == 0) {
            return new long[0];
        }
        
        long[] sequence = new long[n];
        
        if (n >= 1) {
            sequence[0] = 0;
        }
        if (n >= 2) {
            sequence[1] = 1;
        }
        
        for (int i = 2; i < n; i++) {
            sequence[i] = sequence[i - 1] + sequence[i - 2];
        }
        
        return sequence;
    }
    
    /**
     * Displays the Fibonacci sequence
     * 
     * @param n The number of Fibonacci numbers to display
     */
    public static void displayFibonacciSequence(int n) {
        System.out.println("First " + n + " Fibonacci numbers:");
        
        for (int i = 0; i < n; i++) {
            try {
                long fib = fibonacciIterative(i);
                System.out.print("F(" + i + ") = " + fib);
                if (i < n - 1) {
                    System.out.print(", ");
                }
                // Add line break every 5 numbers for better readability
                if ((i + 1) % 5 == 0) {
                    System.out.println();
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                break;
            }
        }
        System.out.println();
    }
    
    /**
     * Calculates Fibonacci using memoization (optimized recursion)
     * 
     * @param n The position in the Fibonacci sequence
     * @param memo The memoization array
     * @return The Nth Fibonacci number
     */
    public static long fibonacciMemoized(int n, long[] memo) {
        // Input validation
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci sequence is not defined for negative numbers");
        }
        
        // Base cases
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        // Check if already calculated
        if (memo[n] != 0) {
            return memo[n];
        }
        
        // Calculate and store result
        memo[n] = fibonacciMemoized(n - 1, memo) + fibonacciMemoized(n - 2, memo);
        return memo[n];
    }
    
    /**
     * Wrapper method for memoized Fibonacci
     * 
     * @param n The position in the Fibonacci sequence
     * @return The Nth Fibonacci number
     */
    public static long fibonacciMemoized(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci sequence is not defined for negative numbers");
        }
        
        long[] memo = new long[n + 1];
        return fibonacciMemoized(n, memo);
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Fibonacci Sequence Calculator (Recursive)");
        System.out.println("This program finds the Nth term in the Fibonacci sequence using recursion.");
        System.out.println("Fibonacci sequence: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, ...");
        System.out.println();
        
        // Get number from user
        System.out.print("Enter a non-negative integer (position in Fibonacci sequence): ");
        int n = scanner.nextInt();
        
        try {
            // Calculate Fibonacci using different methods
            System.out.println();
            System.out.println("=== Fibonacci Calculation ===");
            
            long resultRecursive = fibonacciRecursive(n);
            long resultIterative = fibonacciIterative(n);
            long resultMemoized = fibonacciMemoized(n);
            
            System.out.println("Recursive method: F(" + n + ") = " + resultRecursive);
            System.out.println("Iterative method: F(" + n + ") = " + resultIterative);
            System.out.println("Memoized method: F(" + n + ") = " + resultMemoized);
            System.out.println("All methods agree: " + (resultRecursive == resultIterative && resultIterative == resultMemoized));
            
            // Show step-by-step calculation for small numbers
            if (n <= 5) {
                System.out.println();
                System.out.println("=== Step-by-Step Calculation ===");
                fibonacciWithSteps(n);
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Demonstrate with predefined examples
        System.out.println();
        System.out.println("=== Examples with Predefined Numbers ===");
        
        int[] testNumbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 15, 20};
        
        for (int num : testNumbers) {
            try {
                long result = fibonacciIterative(num);
                System.out.println("F(" + num + ") = " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("F(" + num + ") = Error: " + e.getMessage());
            }
        }
        
        // Display Fibonacci sequence
        System.out.println();
        displayFibonacciSequence(20);
        
        // Performance analysis
        System.out.println();
        System.out.println("=== Performance Analysis ===");
        System.out.println("Recursive Fibonacci Characteristics:");
        System.out.println("- Time Complexity: O(2^n) - exponential!");
        System.out.println("- Space Complexity: O(n) due to recursion stack");
        System.out.println("- Base Cases: F(0) = 0, F(1) = 1");
        System.out.println("- Recursive Step: F(n) = F(n-1) + F(n-2)");
        System.out.println("- Very inefficient for large n due to repeated calculations");
        
        // Comparison with different approaches
        System.out.println();
        System.out.println("=== Comparison with Different Approaches ===");
        System.out.println("Recursive (naive):");
        System.out.println("- Time: O(2^n) - exponential");
        System.out.println("- Space: O(n)");
        System.out.println("- Simple but very slow");
        System.out.println();
        System.out.println("Iterative:");
        System.out.println("- Time: O(n) - linear");
        System.out.println("- Space: O(1)");
        System.out.println("- Fast and efficient");
        System.out.println();
        System.out.println("Memoized Recursive:");
        System.out.println("- Time: O(n) - linear");
        System.out.println("- Space: O(n)");
        System.out.println("- Combines recursion with efficiency");
        
        // Warning about large numbers
        System.out.println();
        System.out.println("=== Important Notes ===");
        System.out.println("- Fibonacci numbers grow exponentially!");
        System.out.println("- F(47) overflows int data type");
        System.out.println("- F(93) overflows long data type");
        System.out.println("- Use BigInteger for larger Fibonacci numbers");
        System.out.println("- Recursive approach becomes very slow for n > 40");
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
