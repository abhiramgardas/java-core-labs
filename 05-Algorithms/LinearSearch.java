import java.util.Scanner;

/**
 * Linear Search Lab
 * 
 * This program implements a linear search algorithm that searches for a target value
 * in an integer array and returns the index of the target if found, or -1 if not found.
 * Demonstrates basic searching algorithm with O(n) time complexity.
 */
public class LinearSearch {
    
    /**
     * Performs linear search on an integer array
     * 
     * @param array The array to search in
     * @param target The value to search for
     * @return The index of the target if found, -1 if not found
     */
    public static int linearSearch(int[] array, int target) {
        // Handle null or empty array
        if (array == null || array.length == 0) {
            return -1;
        }
        
        // Iterate through each element in the array
        for (int i = 0; i < array.length; i++) {
            // If current element matches the target, return its index
            if (array[i] == target) {
                return i;
            }
        }
        
        // Target not found, return -1
        return -1;
    }
    
    /**
     * Performs linear search and returns all occurrences of the target
     * 
     * @param array The array to search in
     * @param target The value to search for
     * @return An array of indices where the target was found
     */
    public static int[] linearSearchAll(int[] array, int target) {
        if (array == null || array.length == 0) {
            return new int[0];
        }
        
        // First pass: count occurrences
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                count++;
            }
        }
        
        // Second pass: collect indices
        int[] indices = new int[count];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                indices[index++] = i;
            }
        }
        
        return indices;
    }
    
    /**
     * Displays the contents of an array
     * 
     * @param array The array to display
     * @param name The name of the array for display purposes
     */
    public static void displayArray(int[] array, String name) {
        System.out.print(name + ": [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    /**
     * Displays search results
     * 
     * @param target The target value that was searched for
     * @param result The result of the search (index or -1)
     */
    public static void displaySearchResult(int target, int result) {
        if (result == -1) {
            System.out.println("Target " + target + " not found in the array.");
        } else {
            System.out.println("Target " + target + " found at index " + result + ".");
        }
    }
    
    /**
     * Displays all occurrences of a target value
     * 
     * @param target The target value that was searched for
     * @param indices The array of indices where the target was found
     */
    public static void displayAllOccurrences(int target, int[] indices) {
        if (indices.length == 0) {
            System.out.println("Target " + target + " not found in the array.");
        } else {
            System.out.print("Target " + target + " found at indices: ");
            for (int i = 0; i < indices.length; i++) {
                System.out.print(indices[i]);
                if (i < indices.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println(" (Total occurrences: " + indices.length + ")");
        }
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Linear Search Algorithm");
        System.out.println("This program searches for a target value in an array using linear search.");
        System.out.println("Time Complexity: O(n), Space Complexity: O(1)");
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
        
        // Get target value from user
        System.out.print("Enter the target value to search for: ");
        int target = scanner.nextInt();
        
        System.out.println();
        
        // Display the array
        displayArray(numbers, "Array");
        
        // Perform linear search
        int result = linearSearch(numbers, target);
        displaySearchResult(target, result);
        
        // Find all occurrences
        int[] allOccurrences = linearSearchAll(numbers, target);
        displayAllOccurrences(target, allOccurrences);
        
        // Demonstrate with predefined arrays
        System.out.println();
        System.out.println("=== Examples with Predefined Arrays ===");
        
        // Example 1: Target found
        int[] example1 = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        int target1 = 8;
        displayArray(example1, "Example 1 Array");
        int result1 = linearSearch(example1, target1);
        displaySearchResult(target1, result1);
        
        // Example 2: Target not found
        int[] example2 = {1, 3, 5, 7, 9, 11, 13};
        int target2 = 6;
        displayArray(example2, "Example 2 Array");
        int result2 = linearSearch(example2, target2);
        displaySearchResult(target2, result2);
        
        // Example 3: Multiple occurrences
        int[] example3 = {2, 4, 6, 8, 2, 10, 12, 2, 14};
        int target3 = 2;
        displayArray(example3, "Example 3 Array");
        int[] occurrences3 = linearSearchAll(example3, target3);
        displayAllOccurrences(target3, occurrences3);
        
        // Example 4: Empty array
        int[] example4 = {};
        int target4 = 5;
        displayArray(example4, "Example 4 Array (Empty)");
        int result4 = linearSearch(example4, target4);
        displaySearchResult(target4, result4);
        
        // Performance demonstration
        System.out.println();
        System.out.println("=== Performance Analysis ===");
        System.out.println("Linear Search Characteristics:");
        System.out.println("- Time Complexity: O(n) - worst case");
        System.out.println("- Space Complexity: O(1) - constant space");
        System.out.println("- Works on both sorted and unsorted arrays");
        System.out.println("- Simple to implement and understand");
        System.out.println("- Inefficient for large datasets");
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
