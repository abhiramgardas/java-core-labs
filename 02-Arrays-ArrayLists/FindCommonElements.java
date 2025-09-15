import java.util.ArrayList;
import java.util.Scanner;

/**
 * Find Common Elements Lab
 * 
 * This program contains a method that takes two integer arrays as input
 * and returns an ArrayList containing the elements that are common to both arrays.
 * Demonstrates working with ArrayLists and array comparison.
 */
public class FindCommonElements {
    
    /**
     * Finds common elements between two integer arrays
     * 
     * @param array1 The first integer array
     * @param array2 The second integer array
     * @return An ArrayList containing common elements (without duplicates)
     */
    public static ArrayList<Integer> findCommonElements(int[] array1, int[] array2) {
        // Create ArrayList to store common elements
        ArrayList<Integer> commonElements = new ArrayList<>();
        
        // Traverse the first array
        for (int i = 0; i < array1.length; i++) {
            int currentElement = array1[i];
            
            // Check if this element exists in the second array
            if (containsElement(array2, currentElement)) {
                // Check if this element is not already in our common elements list
                // to avoid duplicates
                if (!commonElements.contains(currentElement)) {
                    commonElements.add(currentElement);
                }
            }
        }
        
        return commonElements;
    }
    
    /**
     * Helper method to check if an element exists in an array
     * 
     * @param array The array to search in
     * @param element The element to search for
     * @return true if element is found, false otherwise
     */
    private static boolean containsElement(int[] array, int element) {
        // Linear search through the array
        for (int i = 0; i < array.length; i++) {
            if (array[i] == element) {
                return true;
            }
        }
        return false;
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
     * Displays the contents of an ArrayList
     * 
     * @param list The ArrayList to display
     * @param name The name of the list for display purposes
     */
    public static void displayArrayList(ArrayList<Integer> list, String name) {
        System.out.print(name + ": [");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i < list.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Find Common Elements Program");
        System.out.println("This program finds elements that are common to both arrays.");
        System.out.println();
        
        // Get size of first array
        System.out.print("Enter the size of the first array: ");
        int size1 = scanner.nextInt();
        int[] array1 = new int[size1];
        
        // Get elements of first array
        System.out.println("Enter " + size1 + " integers for the first array:");
        for (int i = 0; i < size1; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            array1[i] = scanner.nextInt();
        }
        
        // Get size of second array
        System.out.print("\nEnter the size of the second array: ");
        int size2 = scanner.nextInt();
        int[] array2 = new int[size2];
        
        // Get elements of second array
        System.out.println("Enter " + size2 + " integers for the second array:");
        for (int i = 0; i < size2; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            array2[i] = scanner.nextInt();
        }
        
        System.out.println();
        
        // Display both arrays
        displayArray(array1, "Array 1");
        displayArray(array2, "Array 2");
        
        // Find and display common elements
        ArrayList<Integer> commonElements = findCommonElements(array1, array2);
        
        if (commonElements.isEmpty()) {
            System.out.println("No common elements found between the two arrays.");
        } else {
            displayArrayList(commonElements, "Common Elements");
            System.out.println("Number of common elements: " + commonElements.size());
        }
        
        // Demonstrate with predefined arrays
        System.out.println();
        System.out.println("Example with predefined arrays:");
        int[] exampleArray1 = {1, 2, 3, 4, 5, 6};
        int[] exampleArray2 = {4, 5, 6, 7, 8, 9};
        
        displayArray(exampleArray1, "Example Array 1");
        displayArray(exampleArray2, "Example Array 2");
        
        ArrayList<Integer> exampleCommon = findCommonElements(exampleArray1, exampleArray2);
        displayArrayList(exampleCommon, "Common Elements");
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
