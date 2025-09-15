import java.util.Arrays;
import java.util.Scanner;

/**
 * Selection Sort Lab
 * 
 * This program implements the Selection Sort algorithm to sort an integer array
 * in ascending order. Selection Sort repeatedly finds the minimum element from
 * the unsorted portion and moves it to the beginning.
 */
public class SelectionSort {
    
    /**
     * Sorts an integer array using Selection Sort algorithm
     * 
     * @param array The array to sort (will be modified)
     */
    public static void selectionSort(int[] array) {
        // Handle null or empty array
        if (array == null || array.length <= 1) {
            return;
        }
        
        int n = array.length;
        
        // Outer loop: number of passes through the array
        for (int i = 0; i < n - 1; i++) {
            // Find the minimum element in the unsorted portion
            int minIndex = findMinIndex(array, i, n - 1);
            
            // Swap the minimum element with the first element of unsorted portion
            if (minIndex != i) {
                swap(array, i, minIndex);
            }
        }
    }
    
    /**
     * Finds the index of the minimum element in a given range
     * 
     * @param array The array to search in
     * @param start The starting index of the range
     * @param end The ending index of the range
     * @return The index of the minimum element
     */
    private static int findMinIndex(int[] array, int start, int end) {
        int minIndex = start;
        
        // Iterate through the range to find the minimum element
        for (int i = start + 1; i <= end; i++) {
            if (array[i] < array[minIndex]) {
                minIndex = i;
            }
        }
        
        return minIndex;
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
     * Selection Sort with detailed step-by-step output
     * 
     * @param array The array to sort (will be modified)
     */
    public static void selectionSortWithSteps(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }
        
        int n = array.length;
        System.out.println("Selection Sort Steps:");
        
        for (int i = 0; i < n - 1; i++) {
            System.out.println("\nPass " + (i + 1) + ":");
            displayArray(array, "Array before pass", i);
            
            int minIndex = findMinIndex(array, i, n - 1);
            System.out.println("Minimum element in unsorted portion: " + array[minIndex] + " at index " + minIndex);
            
            if (minIndex != i) {
                System.out.println("Swapping " + array[i] + " and " + array[minIndex]);
                swap(array, i, minIndex);
            } else {
                System.out.println("No swap needed - element is already in correct position");
            }
            
            displayArray(array, "Array after pass", i + 1);
        }
    }
    
    /**
     * Displays the contents of an array with highlighting
     * 
     * @param array The array to display
     * @param name The name of the array for display purposes
     * @param sortedUpTo The index up to which the array is sorted (for highlighting)
     */
    public static void displayArray(int[] array, String name, int sortedUpTo) {
        System.out.print(name + ": [");
        for (int i = 0; i < array.length; i++) {
            if (i < sortedUpTo) {
                System.out.print("(" + array[i] + ")"); // Sorted portion in parentheses
            } else {
                System.out.print(array[i]);
            }
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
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
        System.out.println("Selection Sort Algorithm");
        System.out.println("This program sorts an integer array using the Selection Sort algorithm.");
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
            selectionSort(numbers);
            displayArray(numbers, "Sorted Array");
            
            // Verify the array is sorted
            System.out.println("Array is sorted: " + isSorted(numbers));
        }
        
        // Demonstrate with predefined arrays
        System.out.println();
        System.out.println("=== Examples with Predefined Arrays ===");
        
        // Example 1: Random array
        int[] example1 = {64, 25, 12, 22, 11};
        int[] example1Copy = copyArray(example1);
        
        displayArray(example1, "Example 1 - Original");
        selectionSort(example1Copy);
        displayArray(example1Copy, "Example 1 - Sorted");
        
        // Example 2: Already sorted array
        int[] example2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] example2Copy = copyArray(example2);
        
        displayArray(example2, "Example 2 - Original (Already Sorted)");
        selectionSort(example2Copy);
        displayArray(example2Copy, "Example 2 - Sorted");
        
        // Example 3: Reverse sorted array
        int[] example3 = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] example3Copy = copyArray(example3);
        
        displayArray(example3, "Example 3 - Original (Reverse Sorted)");
        selectionSort(example3Copy);
        displayArray(example3Copy, "Example 3 - Sorted");
        
        // Example 4: Array with duplicates
        int[] example4 = {5, 2, 8, 2, 9, 1, 5, 2};
        int[] example4Copy = copyArray(example4);
        
        displayArray(example4, "Example 4 - Original (With Duplicates)");
        selectionSort(example4Copy);
        displayArray(example4Copy, "Example 4 - Sorted");
        
        // Example 5: Step-by-step demonstration
        System.out.println();
        System.out.println("=== Step-by-Step Demonstration ===");
        int[] example5 = {64, 25, 12, 22, 11};
        int[] example5Copy = copyArray(example5);
        selectionSortWithSteps(example5Copy);
        
        // Performance analysis
        System.out.println();
        System.out.println("=== Performance Analysis ===");
        System.out.println("Selection Sort Characteristics:");
        System.out.println("- Time Complexity: O(n²) in all cases (worst, average, best)");
        System.out.println("- Space Complexity: O(1) - in-place sorting");
        System.out.println("- Unstable: Equal elements may change their relative order");
        System.out.println("- Not adaptive: Performance is the same regardless of input");
        System.out.println("- Simple to understand and implement");
        System.out.println("- Makes minimum number of swaps (O(n))");
        System.out.println("- Inefficient for large datasets");
        
        // Comparison with other sorting algorithms
        System.out.println();
        System.out.println("=== Comparison with Other Sorting Algorithms ===");
        System.out.println("For an array of size 1000:");
        System.out.println("- Selection Sort: ~500,000 comparisons (always)");
        System.out.println("- Bubble Sort: ~500,000 comparisons (worst case)");
        System.out.println("- Quick Sort: ~10,000 comparisons (average case)");
        System.out.println("- Merge Sort: ~10,000 comparisons (worst case)");
        System.out.println("- Selection Sort is ~50 times slower than efficient algorithms!");
        
        // Advantages and disadvantages
        System.out.println();
        System.out.println("=== Advantages and Disadvantages ===");
        System.out.println("Advantages:");
        System.out.println("- Simple to implement and understand");
        System.out.println("- Makes minimum number of swaps");
        System.out.println("- In-place sorting (O(1) space complexity)");
        System.out.println("- Performance is consistent (O(n²) in all cases)");
        System.out.println();
        System.out.println("Disadvantages:");
        System.out.println("- Inefficient for large datasets");
        System.out.println("- Not stable (equal elements may change order)");
        System.out.println("- Not adaptive (performance doesn't improve with sorted input)");
        System.out.println("- Always makes O(n²) comparisons");
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
