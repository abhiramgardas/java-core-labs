import java.util.Scanner;

/**
 * Vowel Counter Lab
 * 
 * This program contains a method that counts the number of vowels (a, e, i, o, u)
 * in a given string. The check is case-insensitive.
 * Demonstrates character analysis and string processing.
 */
public class VowelCounter {
    
    /**
     * Counts the number of vowels in a string (case-insensitive)
     * 
     * @param input The string to count vowels in
     * @return The number of vowels in the string
     */
    public static int countVowels(String input) {
        // Handle null or empty string
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        int vowelCount = 0;
        
        // Convert to lowercase for case-insensitive comparison
        String lowerInput = input.toLowerCase();
        
        // Iterate through each character
        for (int i = 0; i < lowerInput.length(); i++) {
            char c = lowerInput.charAt(i);
            
            // Check if the character is a vowel
            if (isVowel(c)) {
                vowelCount++;
            }
        }
        
        return vowelCount;
    }
    
    /**
     * Checks if a character is a vowel (case-insensitive)
     * 
     * @param c The character to check
     * @return true if the character is a vowel, false otherwise
     */
    private static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
    
    /**
     * Alternative method using switch statement
     * 
     * @param input The string to count vowels in
     * @return The number of vowels in the string
     */
    public static int countVowelsAlternative(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        int vowelCount = 0;
        String lowerInput = input.toLowerCase();
        
        for (int i = 0; i < lowerInput.length(); i++) {
            char c = lowerInput.charAt(i);
            
            switch (c) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    vowelCount++;
                    break;
                default:
                    // Not a vowel, do nothing
                    break;
            }
        }
        
        return vowelCount;
    }
    
    /**
     * Counts vowels and provides detailed analysis
     * 
     * @param input The string to analyze
     * @return A string containing detailed vowel analysis
     */
    public static String analyzeVowels(String input) {
        if (input == null || input.isEmpty()) {
            return "Input is null or empty.";
        }
        
        int totalVowels = countVowels(input);
        int totalCharacters = input.length();
        int consonants = 0;
        int otherChars = 0;
        
        String lowerInput = input.toLowerCase();
        
        // Count consonants and other characters
        for (int i = 0; i < lowerInput.length(); i++) {
            char c = lowerInput.charAt(i);
            
            if (Character.isLetter(c)) {
                if (!isVowel(c)) {
                    consonants++;
                }
            } else {
                otherChars++;
            }
        }
        
        StringBuilder analysis = new StringBuilder();
        analysis.append("--- Vowel Analysis ---\n");
        analysis.append("Original string: \"").append(input).append("\"\n");
        analysis.append("Total characters: ").append(totalCharacters).append("\n");
        analysis.append("Vowels: ").append(totalVowels).append("\n");
        analysis.append("Consonants: ").append(consonants).append("\n");
        analysis.append("Other characters: ").append(otherChars).append("\n");
        
        if (totalCharacters > 0) {
            double vowelPercentage = (double) totalVowels / totalCharacters * 100;
            analysis.append("Vowel percentage: ").append(String.format("%.2f", vowelPercentage)).append("%\n");
        }
        
        return analysis.toString();
    }
    
    /**
     * Finds and displays all vowels in the string
     * 
     * @param input The string to find vowels in
     */
    public static void displayVowels(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("No vowels found in empty string.");
            return;
        }
        
        System.out.print("Vowels found: ");
        String lowerInput = input.toLowerCase();
        boolean foundVowels = false;
        
        for (int i = 0; i < lowerInput.length(); i++) {
            char c = lowerInput.charAt(i);
            if (isVowel(c)) {
                System.out.print(c + " ");
                foundVowels = true;
            }
        }
        
        if (!foundVowels) {
            System.out.print("None");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Vowel Counter Program");
        System.out.println("This program counts vowels (a, e, i, o, u) in a string.");
        System.out.println("The check is case-insensitive.");
        System.out.println();
        
        // Get string from user
        System.out.print("Enter a string: ");
        String userInput = scanner.nextLine();
        
        // Count vowels and display result
        int vowelCount = countVowels(userInput);
        System.out.println();
        System.out.println("Number of vowels: " + vowelCount);
        
        // Display detailed analysis
        System.out.println(analyzeVowels(userInput));
        
        // Display individual vowels found
        displayVowels(userInput);
        
        // Test with predefined examples
        System.out.println();
        System.out.println("Testing with predefined examples:");
        
        String[] testStrings = {
            "Hello World",
            "Programming",
            "AEIOU",
            "aeiou",
            "bcdfg",
            "123456789",
            "Hello! How are you?",
            "Mississippi",
            "Supercalifragilisticexpialidocious",
            "The quick brown fox jumps over the lazy dog"
        };
        
        for (String testString : testStrings) {
            int count = countVowels(testString);
            System.out.println("\"" + testString + "\" -> " + count + " vowels");
        }
        
        // Compare both methods
        System.out.println();
        System.out.println("Comparing both counting methods:");
        String testString = "Hello World!";
        int method1 = countVowels(testString);
        int method2 = countVowelsAlternative(testString);
        System.out.println("Method 1 (if-else): " + method1 + " vowels");
        System.out.println("Method 2 (switch): " + method2 + " vowels");
        System.out.println("Methods agree: " + (method1 == method2));
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
