import java.util.Scanner;
import java.util.Random;

/**
 * Guessing Game Lab
 * 
 * This program implements a number guessing game where the computer generates
 * a random number between 1 and 100, and the user tries to guess it.
 * The program provides hints ("too high" or "too low") until the user guesses correctly.
 */
public class GuessingGame {
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        // Create Random object to generate random numbers
        Random random = new Random();
        
        // Generate a random number between 1 and 100 (inclusive)
        int secretNumber = random.nextInt(100) + 1;
        
        // Initialize variables for the game
        int userGuess;
        int attempts = 0;
        boolean hasGuessedCorrectly = false;
        
        // Display welcome message
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Can you guess what it is?");
        System.out.println();
        
        // Main game loop - continues until user guesses correctly
        while (!hasGuessedCorrectly) {
            // Prompt user for their guess
            System.out.print("Enter your guess: ");
            userGuess = scanner.nextInt();
            attempts++; // Increment attempt counter
            
            // Check if the guess is correct
            if (userGuess == secretNumber) {
                hasGuessedCorrectly = true;
                System.out.println("Congratulations! You guessed it right!");
                System.out.println("The secret number was: " + secretNumber);
                System.out.println("It took you " + attempts + " attempts.");
            }
            // Check if the guess is too high
            else if (userGuess > secretNumber) {
                System.out.println("Too high! Try again.");
            }
            // The guess must be too low
            else {
                System.out.println("Too low! Try again.");
            }
            
            System.out.println(); // Add blank line for better readability
        }
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
