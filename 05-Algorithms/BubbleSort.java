import java.util.Arrays;
import java.util.Scanner;

/**
 * Bubble Sort Lab
 * 
 * This program implements the Bubble Sort algorithm to sort an integer array
 * in ascending order. Bubble Sort is a simple sorting algorithm that repeatedly
 * steps through the list, compares adjacent elements and swaps them if they are
 * in the wrong order.
 */
public class BubbleSort {
    
    /**
     * Sorts an integer array using Bubble Sort algorithm
     * 
     * @param array The array to sort (will be modified)
     */
    public static void bubbleSort(int[] array) {
        // Handle null or empty array
        if (array == null || array.length <= 1) {
            return;
        }
        
        int n = array.length;
        boolean swapped;
        
        // Outer loop: number of passes through the array
        for (int i = 0; i < n - 1; i++) {
            swapped = false; // Flag to check if any swap occurred in this pass
            
            // Inner loop: compare adjacent elements
            // After each pass, the largest element "bubbles up" to its correct position
            for (int j = 0; j < n - 1 - i; j++) {
                // If current element is greater than next element, swap them
                if (array[j] > array[j + 1]) {
                    swap(array, j, j + 1);
                    swapped = true;
                }
            }
            
            // If no swaps occurred in this pass, the array is already sorted
            if (!swapped) {
                break; // Early termination for optimization
            }
        }
    }
    
    /**
     * Swaps two elements in an array
     * 
     * @param array The array containing the elements to swap
     * @param i The index of the first element
     * @param j The index of the second element
     */
    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    /**
     * Optimized version of Bubble Sort with early termination
     * 
     * @param array The array to sort (will be modified)
     */
    public static void bubbleSortOptimized(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }
        
        int n = array.length;
        boolean swapped = true;
        int pass = 0;
        
        // Continue until no swaps occur in a complete pass
        while (swapped) {
            swapped = false;
            pass++;
            
            // Each pass reduces the range by 1 since the largest element
            // is guaranteed to be in its correct position
            for (int i = 0; i < n - pass; i++) {
                if (array[i] > array[i + 1]) {
                    swap(array, i, i + 1);
                    swapped = true;
                }
            }
        }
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
        return Arrays.copyOf(original, original.length);
    }
    
    /**
     * Checks if an array is sorted in ascending order
     * 
     * @param array The array to check
     * @return true if the array is sorted, false otherwise
     */
    public static boolean isSorted(int[] array) {
        if (array == null || array.length <= 1) {
            return true;
        }
        
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Bubble Sort Algorithm");
        System.out.println("This program sorts an integer array using the Bubble Sort algorithm.");
        System.out.println("Time Complexity: O(n²), Space Complexity: O(1)");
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
        
        // Check if already sorted
        if (isSorted(numbers)) {
            System.out.println("The array is already sorted!");
        } else {
            // Sort the array
            bubbleSort(numbers);
            displayArray(numbers, "Sorted Array");
            
            // Verify the array is sorted
            System.out.println("Array is sorted: " + isSorted(numbers));
        }
        
        // Demonstrate with predefined arrays
        System.out.println();
        System.out.println("=== Examples with Predefined Arrays ===");
        
        // Example 1: Random array
        int[] example1 = {64, 34, 25, 12, 22, 11, 90};
        int[] example1Copy = copyArray(example1);
        
        displayArray(example1, "Example 1 - Original");
        bubbleSort(example1Copy);
        displayArray(example1Copy, "Example 1 - Sorted");
        
        // Example 2: Already sorted array
        int[] example2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] example2Copy = copyArray(example2);
        
        displayArray(example2, "Example 2 - Original (Already Sorted)");
        bubbleSort(example2Copy);
        displayArray(example2Copy, "Example 2 - Sorted");
        
        // Example 3: Reverse sorted array
        int[] example3 = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] example3Copy = copyArray(example3);
        
        displayArray(example3, "Example 3 - Original (Reverse Sorted)");
        bubbleSort(example3Copy);
        displayArray(example3Copy, "Example 3 - Sorted");
        
        // Example 4: Array with duplicates
        int[] example4 = {5, 2, 8, 2, 9, 1, 5, 2};
        int[] example4Copy = copyArray(example4);
        
        displayArray(example4, "Example 4 - Original (With Duplicates)");
        bubbleSort(example4Copy);
        displayArray(example4Copy, "Example 4 - Sorted");
        
        // Example 5: Single element
        int[] example5 = {42};
        int[] example5Copy = copyArray(example5);
        
        displayArray(example5, "Example 5 - Original (Single Element)");
        bubbleSort(example5Copy);
        displayArray(example5Copy, "Example 5 - Sorted");
        
        // Performance analysis
        System.out.println();
        System.out.println("=== Performance Analysis ===");
        System.out.println("Bubble Sort Characteristics:");
        System.out.println("- Time Complexity: O(n²) in worst and average cases");
        System.out.println("- Time Complexity: O(n) in best case (already sorted)");
        System.out.println("- Space Complexity: O(1) - in-place sorting");
        System.out.println("- Stable: Equal elements maintain their relative order");
        System.out.println("- Adaptive: Can detect if array is already sorted");
        System.out.println("- Simple to understand and implement");
        System.out.println("- Inefficient for large datasets");
        
        // Comparison with other sorting algorithms
        System.out.println();
        System.out.println("=== Comparison with Other Sorting Algorithms ===");
        System.out.println("For an array of size 1000:");
        System.out.println("- Bubble Sort: ~500,000 comparisons (worst case)");
        System.out.println("- Quick Sort: ~10,000 comparisons (average case)");
        System.out.println("- Merge Sort: ~10,000 comparisons (worst case)");
        System.out.println("- Bubble Sort is ~50 times slower than efficient algorithms!");
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
