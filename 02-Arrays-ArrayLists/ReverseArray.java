import java.util.Scanner;

/**
 * Reverse Array Lab
 * 
 * This program contains a method that takes an array of integers and reverses it
 * in place without using a second array. Demonstrates array manipulation and swapping logic.
 */
public class ReverseArray {
    
    /**
     * Reverses an integer array in place
     * 
     * @param array The array to reverse (will be modified)
     */
    public static void reverseArray(int[] array) {
        // Calculate the middle point of the array
        int length = array.length;
        
        // Swap elements from both ends moving towards the center
        // We only need to go halfway through the array
        for (int i = 0; i < length / 2; i++) {
            // Calculate the corresponding index from the end
            int endIndex = length - 1 - i;
            
            // Swap elements at positions i and endIndex
            swap(array, i, endIndex);
        }
    }
    
    /**
     * Swaps two elements in an array
     * 
     * @param array The array containing the elements to swap
     * @param index1 The index of the first element
     * @param index2 The index of the second element
     */
    private static void swap(int[] array, int index1, int index2) {
        // Store the value at index1 in a temporary variable
        int temp = array[index1];
        
        // Move the value at index2 to index1
        array[index1] = array[index2];
        
        // Move the stored value to index2
        array[index2] = temp;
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
     * Creates a copy of an array
     * 
     * @param original The original array to copy
     * @return A new array with the same contents as the original
     */
    public static int[] copyArray(int[] original) {
        int[] copy = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }
        return copy;
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Array Reversal Program");
        System.out.println("This program reverses an array in place without using a second array.");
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
        
        // Display original array
        displayArray(numbers, "Original Array");
        
        // Reverse the array
        reverseArray(numbers);
        
        // Display reversed array
        displayArray(numbers, "Reversed Array");
        
        // Demonstrate with predefined arrays
        System.out.println();
        System.out.println("Examples with predefined arrays:");
        
        // Example 1: Even number of elements
        int[] example1 = {1, 2, 3, 4, 5, 6};
        displayArray(example1, "Example 1 - Original");
        reverseArray(example1);
        displayArray(example1, "Example 1 - Reversed");
        
        System.out.println();
        
        // Example 2: Odd number of elements
        int[] example2 = {10, 20, 30, 40, 50};
        displayArray(example2, "Example 2 - Original");
        reverseArray(example2);
        displayArray(example2, "Example 2 - Reversed");
        
        System.out.println();
        
        // Example 3: Single element
        int[] example3 = {42};
        displayArray(example3, "Example 3 - Original");
        reverseArray(example3);
        displayArray(example3, "Example 3 - Reversed");
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
