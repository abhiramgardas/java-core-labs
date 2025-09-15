/**
 * Rectangle Class Lab
 * 
 * This class represents a Rectangle with private fields for width and height.
 * Includes methods to calculate area and perimeter.
 * Demonstrates encapsulation, constructors, and Javadoc comments.
 */
public class Rectangle {
    
    // Private fields - encapsulation principle
    private double width;
    private double height;
    
    /**
     * Default constructor - creates a rectangle with width and height of 1.0
     */
    public Rectangle() {
        this.width = 1.0;
        this.height = 1.0;
    }
    
    /**
     * Constructor to create a new Rectangle object with specified dimensions
     * 
     * @param width The width of the rectangle (must be positive)
     * @param height The height of the rectangle (must be positive)
     * @throws IllegalArgumentException if width or height is not positive
     */
    public Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive values");
        }
        this.width = width;
        this.height = height;
    }
    
    /**
     * Gets the width of the rectangle
     * 
     * @return The width of the rectangle
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the rectangle
     * 
     * @return The height of the rectangle
     */
    public double getHeight() {
        return height;
    }
    
    /**
     * Sets the width of the rectangle
     * 
     * @param width The new width of the rectangle (must be positive)
     * @throws IllegalArgumentException if width is not positive
     */
    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive");
        }
        this.width = width;
    }
    
    /**
     * Sets the height of the rectangle
     * 
     * @param height The new height of the rectangle (must be positive)
     * @throws IllegalArgumentException if height is not positive
     */
    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        this.height = height;
    }
    
    /**
     * Calculates the area of the rectangle
     * 
     * @return The area of the rectangle (width * height)
     */
    public double getArea() {
        return width * height;
    }
    
    /**
     * Calculates the perimeter of the rectangle
     * 
     * @return The perimeter of the rectangle (2 * (width + height))
     */
    public double getPerimeter() {
        return 2 * (width + height);
    }
    
    /**
     * Checks if this rectangle is a square
     * 
     * @return true if width equals height, false otherwise
     */
    public boolean isSquare() {
        return width == height;
    }
    
    /**
     * Scales the rectangle by a given factor
     * 
     * @param factor The scaling factor (must be positive)
     * @throws IllegalArgumentException if factor is not positive
     */
    public void scale(double factor) {
        if (factor <= 0) {
            throw new IllegalArgumentException("Scaling factor must be positive");
        }
        this.width *= factor;
        this.height *= factor;
    }
    
    /**
     * Returns a string representation of the rectangle
     * 
     * @return A string representation of the rectangle
     */
    @Override
    public String toString() {
        return "Rectangle{" +
               "width=" + width +
               ", height=" + height +
               ", area=" + getArea() +
               ", perimeter=" + getPerimeter() +
               '}';
    }
    
    /**
     * Main method to demonstrate the Rectangle class
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create rectangles using different constructors
        Rectangle rect1 = new Rectangle(); // Default constructor
        Rectangle rect2 = new Rectangle(5.0, 3.0); // Parameterized constructor
        Rectangle rect3 = new Rectangle(4.0, 4.0); // Square
        
        // Display information about each rectangle
        System.out.println("=== Rectangle 1 (Default) ===");
        System.out.println("Width: " + rect1.getWidth());
        System.out.println("Height: " + rect1.getHeight());
        System.out.println("Area: " + rect1.getArea());
        System.out.println("Perimeter: " + rect1.getPerimeter());
        System.out.println("Is Square: " + rect1.isSquare());
        System.out.println();
        
        System.out.println("=== Rectangle 2 (5.0 x 3.0) ===");
        System.out.println("Width: " + rect2.getWidth());
        System.out.println("Height: " + rect2.getHeight());
        System.out.println("Area: " + rect2.getArea());
        System.out.println("Perimeter: " + rect2.getPerimeter());
        System.out.println("Is Square: " + rect2.isSquare());
        System.out.println();
        
        System.out.println("=== Rectangle 3 (4.0 x 4.0) ===");
        System.out.println("Width: " + rect3.getWidth());
        System.out.println("Height: " + rect3.getHeight());
        System.out.println("Area: " + rect3.getArea());
        System.out.println("Perimeter: " + rect3.getPerimeter());
        System.out.println("Is Square: " + rect3.isSquare());
        System.out.println();
        
        // Demonstrate setter methods
        System.out.println("=== Modifying Rectangle 1 ===");
        System.out.println("Original dimensions: " + rect1.getWidth() + " x " + rect1.getHeight());
        rect1.setWidth(2.5);
        rect1.setHeight(4.0);
        System.out.println("New dimensions: " + rect1.getWidth() + " x " + rect1.getHeight());
        System.out.println("New area: " + rect1.getArea());
        System.out.println("New perimeter: " + rect1.getPerimeter());
        System.out.println();
        
        // Demonstrate scaling
        System.out.println("=== Scaling Rectangle 2 ===");
        System.out.println("Original: " + rect2.toString());
        rect2.scale(2.0);
        System.out.println("After scaling by 2: " + rect2.toString());
        System.out.println();
        
        // Demonstrate error handling
        System.out.println("=== Error Handling ===");
        try {
            Rectangle invalidRect = new Rectangle(-5.0, 3.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating rectangle with negative width: " + e.getMessage());
        }
        
        try {
            rect1.setWidth(-1.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error setting negative width: " + e.getMessage());
        }
        
        try {
            rect1.scale(-2.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error scaling with negative factor: " + e.getMessage());
        }
    }
}
