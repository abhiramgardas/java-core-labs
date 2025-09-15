import java.util.Scanner;

/**
 * Leap Year Checker Lab
 * 
 * This program contains a method that determines if a given year is a leap year.
 * Leap year rules:
 * - A leap year is divisible by 4
 * - Exception: End-of-century years must be divisible by 400
 * - Therefore, years divisible by 100 are not leap years unless they are also divisible by 400
 */
public class LeapYearChecker {
    
    /**
     * Determines if a given year is a leap year
     * 
     * @param year The year to check
     * @return true if the year is a leap year, false otherwise
     */
    public static boolean isLeapYear(int year) {
        // A year is a leap year if:
        // 1. It is divisible by 4 AND
        // 2. Either it is not divisible by 100 OR it is divisible by 400
        
        if (year % 4 == 0) {
            // If divisible by 4, check the century rule
            if (year % 100 == 0) {
                // If it's a century year, it must be divisible by 400
                return year % 400 == 0;
            } else {
                // If it's not a century year but divisible by 4, it's a leap year
                return true;
            }
        } else {
            // If not divisible by 4, it's not a leap year
            return false;
        }
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Leap Year Checker");
        System.out.println("Enter a year to check if it's a leap year:");
        System.out.println();
        
        // Get year from user
        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        
        // Check if the year is a leap year and display result
        if (isLeapYear(year)) {
            System.out.println(year + " is a leap year!");
        } else {
            System.out.println(year + " is not a leap year.");
        }
        
        // Test with some known examples
        System.out.println();
        System.out.println("Some examples:");
        System.out.println("2000 is a leap year: " + isLeapYear(2000)); // true (divisible by 400)
        System.out.println("1900 is a leap year: " + isLeapYear(1900)); // false (divisible by 100 but not 400)
        System.out.println("2004 is a leap year: " + isLeapYear(2004)); // true (divisible by 4, not century)
        System.out.println("2001 is a leap year: " + isLeapYear(2001)); // false (not divisible by 4)
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
