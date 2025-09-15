/**
 * FizzBuzz Lab
 * 
 * This program prints the numbers from 1 to 100 with special rules:
 * - For multiples of three, print 'Fizz' instead of the number
 * - For multiples of five, print 'Buzz' instead of the number
 * - For numbers which are multiples of both three and five, print 'FizzBuzz'
 * Uses a for loop and if-else statements.
 */
public class FizzBuzz {
    
    public static void main(String[] args) {
        // Display header
        System.out.println("FizzBuzz Program - Numbers 1 to 100");
        System.out.println("Rules:");
        System.out.println("- Multiples of 3: Fizz");
        System.out.println("- Multiples of 5: Buzz");
        System.out.println("- Multiples of both 3 and 5: FizzBuzz");
        System.out.println();
        
        // Loop through numbers from 1 to 100
        for (int i = 1; i <= 100; i++) {
            // Check if the number is divisible by both 3 and 5 (15)
            if (i % 15 == 0) {
                // This condition must be checked first because if a number
                // is divisible by 15, it's also divisible by 3 and 5
                System.out.println("FizzBuzz");
            }
            // Check if the number is divisible by 3
            else if (i % 3 == 0) {
                System.out.println("Fizz");
            }
            // Check if the number is divisible by 5
            else if (i % 5 == 0) {
                System.out.println("Buzz");
            }
            // If none of the above conditions are met, print the number
            else {
                System.out.println(i);
            }
        }
    }
}
