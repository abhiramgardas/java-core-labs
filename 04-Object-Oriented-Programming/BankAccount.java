/**
 * BankAccount Class Lab
 * 
 * This class represents a Bank Account with a private balance field.
 * Demonstrates encapsulation with public methods for deposit, withdraw, and getBalance.
 * The withdraw method prevents the balance from going below zero.
 */
public class BankAccount {
    
    // Private field - encapsulation principle
    private double balance;
    
    /**
     * Default constructor - creates a bank account with zero balance
     */
    public BankAccount() {
        this.balance = 0.0;
    }
    
    /**
     * Constructor to create a new BankAccount with an initial balance
     * 
     * @param initialBalance The initial balance for the account (must be non-negative)
     * @throws IllegalArgumentException if initialBalance is negative
     */
    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = initialBalance;
    }
    
    /**
     * Deposits money into the account
     * 
     * @param amount The amount to deposit (must be positive)
     * @throws IllegalArgumentException if amount is not positive
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
        System.out.println("Deposited $" + String.format("%.2f", amount) + 
                          ". New balance: $" + String.format("%.2f", this.balance));
    }
    
    /**
     * Withdraws money from the account
     * 
     * @param amount The amount to withdraw (must be positive)
     * @return true if withdrawal was successful, false if insufficient funds
     * @throws IllegalArgumentException if amount is not positive
     */
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        
        if (amount > this.balance) {
            System.out.println("Insufficient funds! Cannot withdraw $" + 
                             String.format("%.2f", amount) + 
                             ". Current balance: $" + String.format("%.2f", this.balance));
            return false;
        }
        
        this.balance -= amount;
        System.out.println("Withdrew $" + String.format("%.2f", amount) + 
                          ". New balance: $" + String.format("%.2f", this.balance));
        return true;
    }
    
    /**
     * Gets the current balance of the account
     * 
     * @return The current balance
     */
    public double getBalance() {
        return this.balance;
    }
    
    /**
     * Transfers money from this account to another account
     * 
     * @param otherAccount The account to transfer money to
     * @param amount The amount to transfer (must be positive)
     * @return true if transfer was successful, false if insufficient funds
     * @throws IllegalArgumentException if amount is not positive or otherAccount is null
     */
    public boolean transfer(BankAccount otherAccount, double amount) {
        if (otherAccount == null) {
            throw new IllegalArgumentException("Other account cannot be null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        
        if (amount > this.balance) {
            System.out.println("Insufficient funds for transfer! Cannot transfer $" + 
                             String.format("%.2f", amount) + 
                             ". Current balance: $" + String.format("%.2f", this.balance));
            return false;
        }
        
        // Perform the transfer
        this.balance -= amount;
        otherAccount.balance += amount;
        
        System.out.println("Transferred $" + String.format("%.2f", amount) + 
                          " to other account. New balance: $" + String.format("%.2f", this.balance));
        return true;
    }
    
    /**
     * Checks if the account has sufficient funds for a given amount
     * 
     * @param amount The amount to check
     * @return true if the account has sufficient funds, false otherwise
     */
    public boolean hasSufficientFunds(double amount) {
        return this.balance >= amount;
    }
    
    /**
     * Returns a string representation of the bank account
     * 
     * @return A string representation of the bank account
     */
    @Override
    public String toString() {
        return "BankAccount{" +
               "balance=$" + String.format("%.2f", balance) +
               '}';
    }
    
    /**
     * Main method to demonstrate the BankAccount class
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create bank accounts
        BankAccount account1 = new BankAccount(); // Default constructor
        BankAccount account2 = new BankAccount(1000.0); // With initial balance
        
        System.out.println("=== Bank Account Demonstration ===");
        System.out.println();
        
        // Display initial balances
        System.out.println("Account 1 initial balance: $" + String.format("%.2f", account1.getBalance()));
        System.out.println("Account 2 initial balance: $" + String.format("%.2f", account2.getBalance()));
        System.out.println();
        
        // Demonstrate deposits
        System.out.println("=== Deposits ===");
        account1.deposit(500.0);
        account2.deposit(250.0);
        System.out.println();
        
        // Demonstrate withdrawals
        System.out.println("=== Withdrawals ===");
        account1.withdraw(200.0);
        account2.withdraw(150.0);
        System.out.println();
        
        // Demonstrate insufficient funds
        System.out.println("=== Insufficient Funds Test ===");
        account1.withdraw(1000.0); // This should fail
        System.out.println();
        
        // Demonstrate transfers
        System.out.println("=== Transfers ===");
        System.out.println("Before transfer:");
        System.out.println("Account 1: $" + String.format("%.2f", account1.getBalance()));
        System.out.println("Account 2: $" + String.format("%.2f", account2.getBalance()));
        
        account1.transfer(account2, 100.0);
        
        System.out.println("After transfer:");
        System.out.println("Account 1: $" + String.format("%.2f", account1.getBalance()));
        System.out.println("Account 2: $" + String.format("%.2f", account2.getBalance()));
        System.out.println();
        
        // Demonstrate error handling
        System.out.println("=== Error Handling ===");
        try {
            account1.deposit(-100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error depositing negative amount: " + e.getMessage());
        }
        
        try {
            account1.withdraw(-50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error withdrawing negative amount: " + e.getMessage());
        }
        
        try {
            BankAccount invalidAccount = new BankAccount(-100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating account with negative balance: " + e.getMessage());
        }
        
        // Demonstrate hasSufficientFunds method
        System.out.println();
        System.out.println("=== Sufficient Funds Check ===");
        double checkAmount = 200.0;
        System.out.println("Account 1 has sufficient funds for $" + checkAmount + ": " + 
                          account1.hasSufficientFunds(checkAmount));
        
        // Display final account information
        System.out.println();
        System.out.println("=== Final Account Information ===");
        System.out.println("Account 1: " + account1.toString());
        System.out.println("Account 2: " + account2.toString());
    }
}
