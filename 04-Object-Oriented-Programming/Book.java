/**
 * Book Class Lab
 * 
 * This class represents a simple Book with private fields for title, author, and ISBN.
 * Demonstrates encapsulation, constructors, getter methods, and Javadoc comments.
 */
public class Book {
    
    // Private fields - encapsulation principle
    private String title;
    private String author;
    private String isbn;
    
    /**
     * Constructor to create a new Book object
     * 
     * @param title The title of the book
     * @param author The author of the book
     * @param isbn The ISBN (International Standard Book Number) of the book
     */
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
    
    /**
     * Gets the title of the book
     * 
     * @return The title of the book
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * Gets the author of the book
     * 
     * @return The author of the book
     */
    public String getAuthor() {
        return author;
    }
    
    /**
     * Gets the ISBN of the book
     * 
     * @return The ISBN of the book
     */
    public String getIsbn() {
        return isbn;
    }
    
    /**
     * Sets the title of the book
     * 
     * @param title The new title of the book
     */
    public void setTitle(String title) {
        this.title = title;
    }
    
    /**
     * Sets the author of the book
     * 
     * @param author The new author of the book
     */
    public void setAuthor(String author) {
        this.author = author;
    }
    
    /**
     * Sets the ISBN of the book
     * 
     * @param isbn The new ISBN of the book
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    /**
     * Displays information about the book
     * 
     * @return A formatted string containing book information
     */
    public String displayInfo() {
        return "Book Information:\n" +
               "Title: " + title + "\n" +
               "Author: " + author + "\n" +
               "ISBN: " + isbn;
    }
    
    /**
     * Returns a string representation of the book
     * 
     * @return A string representation of the book
     */
    @Override
    public String toString() {
        return "Book{" +
               "title='" + title + '\'' +
               ", author='" + author + '\'' +
               ", isbn='" + isbn + '\'' +
               '}';
    }
    
    /**
     * Checks if two books are equal based on their ISBN
     * 
     * @param obj The object to compare with
     * @return true if the books have the same ISBN, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Book book = (Book) obj;
        return isbn != null ? isbn.equals(book.isbn) : book.isbn == null;
    }
    
    /**
     * Main method to demonstrate the Book class
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create two Book objects
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4");
        
        // Display information about both books
        System.out.println("=== Book 1 ===");
        System.out.println(book1.displayInfo());
        System.out.println();
        
        System.out.println("=== Book 2 ===");
        System.out.println(book2.displayInfo());
        System.out.println();
        
        // Demonstrate getter methods
        System.out.println("=== Using Getter Methods ===");
        System.out.println("Book 1 Title: " + book1.getTitle());
        System.out.println("Book 1 Author: " + book1.getAuthor());
        System.out.println("Book 1 ISBN: " + book1.getIsbn());
        System.out.println();
        
        // Demonstrate setter methods
        System.out.println("=== Modifying Book 1 ===");
        System.out.println("Original title: " + book1.getTitle());
        book1.setTitle("The Great Gatsby (Revised Edition)");
        System.out.println("New title: " + book1.getTitle());
        System.out.println();
        
        // Demonstrate toString method
        System.out.println("=== String Representation ===");
        System.out.println("Book 1: " + book1.toString());
        System.out.println("Book 2: " + book2.toString());
        System.out.println();
        
        // Demonstrate equals method
        System.out.println("=== Equality Check ===");
        Book book3 = new Book("Different Title", "Different Author", "978-0-7432-7356-5");
        System.out.println("Book 1 equals Book 2: " + book1.equals(book2));
        System.out.println("Book 1 equals Book 3: " + book1.equals(book3));
        System.out.println("(Book 1 and Book 3 have the same ISBN)");
    }
}
