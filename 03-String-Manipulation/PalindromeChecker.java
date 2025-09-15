import java.util.Scanner;

/**
 * Palindrome Checker Lab
 * 
 * This program contains a method that determines if a given string is a palindrome.
 * A palindrome reads the same forwards and backwards.
 * The check ignores case and non-alphanumeric characters.
 */
public class PalindromeChecker {
    
    /**
     * Checks if a string is a palindrome
     * 
     * @param input The string to check
     * @return true if the string is a palindrome, false otherwise
     */
    public static boolean isPalindrome(String input) {
        // Handle null or empty string
        if (input == null || input.isEmpty()) {
            return false;
        }
        
        // Clean the string: remove non-alphanumeric characters and convert to lowercase
        String cleaned = cleanString(input);
        
        // If the cleaned string is empty, it's not a palindrome
        if (cleaned.isEmpty()) {
            return false;
        }
        
        // Use two pointers approach: one from start, one from end
        int left = 0;
        int right = cleaned.length() - 1;
        
        // Compare characters from both ends moving towards center
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false; // Characters don't match
            }
            left++;
            right--;
        }
        
        return true; // All characters matched
    }
    
    /**
     * Cleans a string by removing non-alphanumeric characters and converting to lowercase
     * 
     * @param input The input string to clean
     * @return The cleaned string containing only alphanumeric characters in lowercase
     */
    private static String cleanString(String input) {
        StringBuilder cleaned = new StringBuilder();
        
        // Iterate through each character in the input string
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            
            // Check if the character is alphanumeric
            if (Character.isLetterOrDigit(c)) {
                // Add the lowercase version to the cleaned string
                cleaned.append(Character.toLowerCase(c));
            }
        }
        
        return cleaned.toString();
    }
    
    /**
     * Alternative method using StringBuilder reverse (for comparison)
     * 
     * @param input The string to check
     * @return true if the string is a palindrome, false otherwise
     */
    public static boolean isPalindromeAlternative(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        
        String cleaned = cleanString(input);
        
        if (cleaned.isEmpty()) {
            return false;
        }
        
        // Create a reversed version of the cleaned string
        String reversed = new StringBuilder(cleaned).reverse().toString();
        
        // Compare the original cleaned string with its reverse
        return cleaned.equals(reversed);
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Palindrome Checker");
        System.out.println("This program checks if a string is a palindrome.");
        System.out.println("(Ignores case and non-alphanumeric characters)");
        System.out.println();
        
        // Get string from user
        System.out.print("Enter a string to check: ");
        String userInput = scanner.nextLine();
        
        // Check if the string is a palindrome
        boolean isPal = isPalindrome(userInput);
        
        // Display result
        System.out.println();
        if (isPal) {
            System.out.println("Result: \"" + userInput + "\" IS a palindrome!");
        } else {
            System.out.println("Result: \"" + userInput + "\" is NOT a palindrome.");
        }
        
        // Show the cleaned version for reference
        String cleaned = cleanString(userInput);
        System.out.println("Cleaned version: \"" + cleaned + "\"");
        
        // Test with predefined examples
        System.out.println();
        System.out.println("Testing with predefined examples:");
        
        String[] testCases = {
            "racecar",
            "A man a plan a canal Panama",
            "race a car",
            "Was it a car or a cat I saw?",
            "hello",
            "Madam",
            "12321",
            "No 'x' in Nixon",
            "A Santa at NASA"
        };
        
        for (String testCase : testCases) {
            boolean result = isPalindrome(testCase);
            System.out.println("\"" + testCase + "\" -> " + 
                             (result ? "PALINDROME" : "Not a palindrome"));
        }
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
