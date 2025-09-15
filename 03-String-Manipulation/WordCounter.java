import java.util.Scanner;

/**
 * Word Counter Lab
 * 
 * This program contains a method that counts the number of words in a sentence.
 * Assumes words are separated by spaces.
 * Demonstrates string manipulation and word counting techniques.
 */
public class WordCounter {
    
    /**
     * Counts the number of words in a sentence
     * 
     * @param sentence The sentence to count words in
     * @return The number of words in the sentence
     */
    public static int countWords(String sentence) {
        // Handle null or empty string
        if (sentence == null || sentence.trim().isEmpty()) {
            return 0;
        }
        
        // Trim leading and trailing whitespace
        String trimmedSentence = sentence.trim();
        
        // Split the sentence by one or more whitespace characters
        // This handles multiple spaces, tabs, and other whitespace characters
        String[] words = trimmedSentence.split("\\s+");
        
        // Count non-empty words
        int wordCount = 0;
        for (String word : words) {
            if (!word.trim().isEmpty()) {
                wordCount++;
            }
        }
        
        return wordCount;
    }
    
    /**
     * Alternative method using character-by-character approach
     * 
     * @param sentence The sentence to count words in
     * @return The number of words in the sentence
     */
    public static int countWordsAlternative(String sentence) {
        // Handle null or empty string
        if (sentence == null || sentence.trim().isEmpty()) {
            return 0;
        }
        
        int wordCount = 0;
        boolean inWord = false;
        
        // Iterate through each character
        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);
            
            // Check if current character is not a whitespace
            if (!Character.isWhitespace(c)) {
                // If we weren't in a word before, this is the start of a new word
                if (!inWord) {
                    wordCount++;
                    inWord = true;
                }
            } else {
                // Current character is whitespace, so we're not in a word
                inWord = false;
            }
        }
        
        return wordCount;
    }
    
    /**
     * Displays detailed word analysis
     * 
     * @param sentence The sentence to analyze
     */
    public static void displayWordAnalysis(String sentence) {
        System.out.println("--- Word Analysis ---");
        System.out.println("Original sentence: \"" + sentence + "\"");
        System.out.println("Trimmed sentence: \"" + sentence.trim() + "\"");
        
        int wordCount = countWords(sentence);
        System.out.println("Number of words: " + wordCount);
        
        if (wordCount > 0) {
            String[] words = sentence.trim().split("\\s+");
            System.out.println("Words found:");
            for (int i = 0; i < words.length; i++) {
                System.out.println("  " + (i + 1) + ". \"" + words[i] + "\"");
            }
        }
        
        System.out.println();
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Word Counter Program");
        System.out.println("This program counts the number of words in a sentence.");
        System.out.println();
        
        // Get sentence from user
        System.out.print("Enter a sentence: ");
        String userSentence = scanner.nextLine();
        
        // Count words and display result
        int wordCount = countWords(userSentence);
        System.out.println();
        System.out.println("Number of words: " + wordCount);
        
        // Display detailed analysis
        displayWordAnalysis(userSentence);
        
        // Test with predefined examples
        System.out.println("Testing with predefined examples:");
        
        String[] testSentences = {
            "Hello world",
            "This is a test sentence",
            "   Multiple    spaces   between   words   ",
            "SingleWord",
            "",
            "   ",
            "One two three four five",
            "The quick brown fox jumps over the lazy dog",
            "Numbers 123 and symbols !@# are not words",
            "Multiple\nlines\nand\ttabs"
        };
        
        for (String testSentence : testSentences) {
            int count = countWords(testSentence);
            System.out.println("\"" + testSentence + "\" -> " + count + " words");
        }
        
        // Compare both methods
        System.out.println();
        System.out.println("Comparing both counting methods:");
        String testString = "  This   is   a   test   with   multiple   spaces  ";
        int method1 = countWords(testString);
        int method2 = countWordsAlternative(testString);
        System.out.println("Method 1 (split): " + method1 + " words");
        System.out.println("Method 2 (character): " + method2 + " words");
        System.out.println("Methods agree: " + (method1 == method2));
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
