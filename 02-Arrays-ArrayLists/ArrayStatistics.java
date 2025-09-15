import java.util.Scanner;

/**
 * Array Statistics Lab
 * 
 * This program contains methods that calculate and return the minimum, maximum,
 * and average values of an integer array. Demonstrates array traversal techniques.
 */
public class ArrayStatistics {
    
    /**
     * Finds the minimum value in an integer array
     * 
     * @param array The input integer array
     * @return The minimum value in the array
     */
    public static int findMinimum(int[] array) {
        // Handle empty array case
        if (array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        // Initialize minimum with the first element
        int minimum = array[0];
        
        // Traverse the array starting from the second element
        for (int i = 1; i < array.length; i++) {
            // If current element is smaller than current minimum, update minimum
            if (array[i] < minimum) {
                minimum = array[i];
            }
        }
        
        return minimum;
    }
    
    /**
     * Finds the maximum value in an integer array
     * 
     * @param array The input integer array
     * @return The maximum value in the array
     */
    public static int findMaximum(int[] array) {
        // Handle empty array case
        if (array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        // Initialize maximum with the first element
        int maximum = array[0];
        
        // Traverse the array starting from the second element
        for (int i = 1; i < array.length; i++) {
            // If current element is larger than current maximum, update maximum
            if (array[i] > maximum) {
                maximum = array[i];
            }
        }
        
        return maximum;
    }
    
    /**
     * Calculates the average value of an integer array
     * 
     * @param array The input integer array
     * @return The average value as a double
     */
    public static double calculateAverage(int[] array) {
        // Handle empty array case
        if (array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        // Initialize sum to 0
        int sum = 0;
        
        // Traverse the array and add each element to sum
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        
        // Calculate and return the average
        return (double) sum / array.length;
    }
    
    /**
     * Displays the contents of an array
     * 
     * @param array The array to display
     */
    public static void displayArray(int[] array) {
        System.out.print("Array: [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            // Add comma and space for all elements except the last one
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Array Statistics Calculator");
        System.out.println("This program calculates minimum, maximum, and average of an integer array.");
        System.out.println();
        
        // Get array size from user
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        
        // Create array with the specified size
        int[] numbers = new int[size];
        
        // Get array elements from user
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        System.out.println();
        
        // Display the array
        displayArray(numbers);
        
        // Calculate and display statistics
        try {
            System.out.println("Statistics:");
            System.out.println("Minimum: " + findMinimum(numbers));
            System.out.println("Maximum: " + findMaximum(numbers));
            System.out.println("Average: " + String.format("%.2f", calculateAverage(numbers)));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Demonstrate with a predefined array
        System.out.println();
        System.out.println("Example with predefined array:");
        int[] exampleArray = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        displayArray(exampleArray);
        
        try {
            System.out.println("Statistics:");
            System.out.println("Minimum: " + findMinimum(exampleArray));
            System.out.println("Maximum: " + findMaximum(exampleArray));
            System.out.println("Average: " + String.format("%.2f", calculateAverage(exampleArray)));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
