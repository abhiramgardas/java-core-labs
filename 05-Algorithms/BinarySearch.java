import java.util.Arrays;
import java.util.Scanner;

/**
 * Binary Search Lab
 * 
 * This program implements a binary search algorithm on a sorted integer array.
 * Binary search is much more efficient than linear search with O(log n) time complexity.
 * The array must be sorted for binary search to work correctly.
 */
public class BinarySearch {
    
    /**
     * Performs binary search on a sorted integer array
     * 
     * @param array The sorted array to search in
     * @param target The value to search for
     * @return The index of the target if found, -1 if not found
     */
    public static int binarySearch(int[] array, int target) {
        // Handle null or empty array
        if (array == null || array.length == 0) {
            return -1;
        }
        
        // Initialize left and right pointers
        int left = 0;
        int right = array.length - 1;
        
        // Binary search loop
        while (left <= right) {
            // Calculate middle index to avoid integer overflow
            int mid = left + (right - left) / 2;
            
            // If target is found at middle index
            if (array[mid] == target) {
                return mid;
            }
            // If target is greater than middle element, search right half
            else if (array[mid] < target) {
                left = mid + 1;
            }
            // If target is smaller than middle element, search left half
            else {
                right = mid - 1;
            }
        }
        
        // Target not found
        return -1;
    }
    
    /**
     * Performs recursive binary search
     * 
     * @param array The sorted array to search in
     * @param target The value to search for
     * @param left The left boundary of the search range
     * @param right The right boundary of the search range
     * @return The index of the target if found, -1 if not found
     */
    public static int binarySearchRecursive(int[] array, int target, int left, int right) {
        // Base case: search range is invalid
        if (left > right) {
            return -1;
        }
        
        // Calculate middle index
        int mid = left + (right - left) / 2;
        
        // If target is found at middle index
        if (array[mid] == target) {
            return mid;
        }
        // If target is greater than middle element, search right half
        else if (array[mid] < target) {
            return binarySearchRecursive(array, target, mid + 1, right);
        }
        // If target is smaller than middle element, search left half
        else {
            return binarySearchRecursive(array, target, left, mid - 1);
        }
    }
    
    /**
     * Wrapper method for recursive binary search
     * 
     * @param array The sorted array to search in
     * @param target The value to search for
     * @return The index of the target if found, -1 if not found
     */
    public static int binarySearchRecursive(int[] array, int target) {
        if (array == null || array.length == 0) {
            return -1;
        }
        return binarySearchRecursive(array, target, 0, array.length - 1);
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
     * @param method The method used for searching
     */
    public static void displaySearchResult(int target, int result, String method) {
        if (result == -1) {
            System.out.println(method + " - Target " + target + " not found in the array.");
        } else {
            System.out.println(method + " - Target " + target + " found at index " + result + ".");
        }
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Binary Search Algorithm");
        System.out.println("This program searches for a target value in a SORTED array using binary search.");
        System.out.println("Time Complexity: O(log n), Space Complexity: O(1) for iterative, O(log n) for recursive");
        System.out.println();
        
        // Get array size from user
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        
        // Create array with the specified size
        int[] numbers = new int[size];
        
        // Get array elements from user
        System.out.println("Enter " + size + " integers (in ascending order for binary search to work):");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        // Check if array is sorted
        if (!isSorted(numbers)) {
            System.out.println("Warning: The array is not sorted! Binary search may not work correctly.");
            System.out.println("Sorting the array...");
            Arrays.sort(numbers);
            System.out.println("Array sorted successfully.");
        }
        
        // Get target value from user
        System.out.print("Enter the target value to search for: ");
        int target = scanner.nextInt();
        
        System.out.println();
        
        // Display the array
        displayArray(numbers, "Sorted Array");
        
        // Perform binary search using both methods
        int resultIterative = binarySearch(numbers, target);
        int resultRecursive = binarySearchRecursive(numbers, target);
        
        displaySearchResult(target, resultIterative, "Iterative Binary Search");
        displaySearchResult(target, resultRecursive, "Recursive Binary Search");
        
        // Verify both methods give the same result
        System.out.println("Both methods agree: " + (resultIterative == resultRecursive));
        
        // Demonstrate with predefined arrays
        System.out.println();
        System.out.println("=== Examples with Predefined Arrays ===");
        
        // Example 1: Target found
        int[] example1 = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        int target1 = 11;
        displayArray(example1, "Example 1 Array");
        int result1 = binarySearch(example1, target1);
        displaySearchResult(target1, result1, "Binary Search");
        
        // Example 2: Target not found
        int[] example2 = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};
        int target2 = 15;
        displayArray(example2, "Example 2 Array");
        int result2 = binarySearch(example2, target2);
        displaySearchResult(target2, result2, "Binary Search");
        
        // Example 3: Single element array
        int[] example3 = {42};
        int target3 = 42;
        displayArray(example3, "Example 3 Array (Single Element)");
        int result3 = binarySearch(example3, target3);
        displaySearchResult(target3, result3, "Binary Search");
        
        // Example 4: Empty array
        int[] example4 = {};
        int target4 = 5;
        displayArray(example4, "Example 4 Array (Empty)");
        int result4 = binarySearch(example4, target4);
        displaySearchResult(target4, result4, "Binary Search");
        
        // Performance demonstration
        System.out.println();
        System.out.println("=== Performance Analysis ===");
        System.out.println("Binary Search Characteristics:");
        System.out.println("- Time Complexity: O(log n) - very efficient");
        System.out.println("- Space Complexity: O(1) for iterative, O(log n) for recursive");
        System.out.println("- Requires the array to be sorted");
        System.out.println("- Much more efficient than linear search for large datasets");
        System.out.println("- Divide and conquer approach");
        
        // Comparison with linear search
        System.out.println();
        System.out.println("=== Comparison with Linear Search ===");
        System.out.println("For an array of size 1,000,000:");
        System.out.println("- Linear Search: up to 1,000,000 comparisons (worst case)");
        System.out.println("- Binary Search: up to 20 comparisons (worst case)");
        System.out.println("- Binary Search is ~50,000 times faster!");
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
