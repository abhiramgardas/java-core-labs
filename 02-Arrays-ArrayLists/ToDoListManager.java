import java.util.ArrayList;
import java.util.Scanner;

/**
 * To-Do List Manager Lab
 * 
 * This program manages a simple to-do list using an ArrayList of strings.
 * Implements methods to add a task, remove a task by index, and display all tasks.
 * Demonstrates ArrayList operations and user interaction.
 */
public class ToDoListManager {
    
    // ArrayList to store the to-do items
    private static ArrayList<String> todoList = new ArrayList<>();
    
    /**
     * Adds a new task to the to-do list
     * 
     * @param task The task to add
     */
    public static void addTask(String task) {
        // Add the task to the end of the list
        todoList.add(task);
        System.out.println("Task added successfully: \"" + task + "\"");
    }
    
    /**
     * Removes a task from the to-do list by index
     * 
     * @param index The index of the task to remove (0-based)
     * @return true if the task was removed successfully, false otherwise
     */
    public static boolean removeTask(int index) {
        // Check if the index is valid
        if (index >= 0 && index < todoList.size()) {
            String removedTask = todoList.remove(index);
            System.out.println("Task removed successfully: \"" + removedTask + "\"");
            return true;
        } else {
            System.out.println("Invalid index! Please enter a valid task number.");
            return false;
        }
    }
    
    /**
     * Displays all tasks in the to-do list
     */
    public static void displayAllTasks() {
        if (todoList.isEmpty()) {
            System.out.println("Your to-do list is empty!");
        } else {
            System.out.println("\n--- Your To-Do List ---");
            for (int i = 0; i < todoList.size(); i++) {
                System.out.println((i + 1) + ". " + todoList.get(i));
            }
            System.out.println("Total tasks: " + todoList.size());
        }
    }
    
    /**
     * Displays the main menu options
     */
    public static void displayMenu() {
        System.out.println("\n--- To-Do List Manager ---");
        System.out.println("1. Add a task");
        System.out.println("2. Remove a task");
        System.out.println("3. Display all tasks");
        System.out.println("4. Exit");
        System.out.print("Choose an option (1-4): ");
    }
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("Welcome to the To-Do List Manager!");
        System.out.println("Manage your tasks efficiently with this simple tool.");
        
        boolean running = true;
        
        // Main program loop
        while (running) {
            displayMenu();
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character
                
                switch (choice) {
                    case 1:
                        // Add a new task
                        System.out.print("Enter the task to add: ");
                        String newTask = scanner.nextLine().trim();
                        
                        if (!newTask.isEmpty()) {
                            addTask(newTask);
                        } else {
                            System.out.println("Task cannot be empty!");
                        }
                        break;
                        
                    case 2:
                        // Remove a task
                        if (todoList.isEmpty()) {
                            System.out.println("No tasks to remove! Your list is empty.");
                        } else {
                            displayAllTasks();
                            System.out.print("Enter the task number to remove: ");
                            int taskIndex = scanner.nextInt() - 1; // Convert to 0-based index
                            removeTask(taskIndex);
                        }
                        break;
                        
                    case 3:
                        // Display all tasks
                        displayAllTasks();
                        break;
                        
                    case 4:
                        // Exit the program
                        System.out.println("Thank you for using the To-Do List Manager!");
                        System.out.println("Goodbye!");
                        running = false;
                        break;
                        
                    default:
                        System.out.println("Invalid option! Please choose 1, 2, 3, or 4.");
                        break;
                }
                
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear the input buffer
            }
        }
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}
