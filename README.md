# 20 Core Java Labs

A comprehensive collection of 20 Java programming labs covering fundamental concepts, data structures, algorithms, and object-oriented programming principles.

## 📚 Table of Contents

- [Project Structure](#project-structure)
- [Lab Categories](#lab-categories)
- [Getting Started](#getting-started)
- [Lab Descriptions](#lab-descriptions)
- [Learning Objectives](#learning-objectives)
- [Prerequisites](#prerequisites)
- [How to Use](#how-to-use)

## 🏗️ Project Structure

```
java-core-labs/
├── 01-Fundamentals/
│   ├── GuessingGame.java
│   ├── SimpleCalculator.java
│   ├── FizzBuzz.java
│   └── LeapYearChecker.java
├── 02-Arrays-ArrayLists/
│   ├── ArrayStatistics.java
│   ├── FindCommonElements.java
│   ├── ReverseArray.java
│   └── ToDoListManager.java
├── 03-String-Manipulation/
│   ├── PalindromeChecker.java
│   ├── WordCounter.java
│   └── VowelCounter.java
├── 04-Object-Oriented-Programming/
│   ├── Book.java
│   ├── Rectangle.java
│   └── BankAccount.java
├── 05-Algorithms/
│   ├── LinearSearch.java
│   ├── BinarySearch.java
│   ├── BubbleSort.java
│   └── SelectionSort.java
├── 06-Recursion/
│   ├── FactorialCalculator.java
│   └── FibonacciSequence.java
└── README.md
```

## 🎯 Lab Categories

### 1. Fundamentals (Variables, Conditionals, Loops)
- **Guessing Game**: Random number generation, while loops, user input
- **Simple Calculator**: Switch statements, arithmetic operations
- **FizzBuzz**: For loops, modulo operator, conditional logic
- **Leap Year Checker**: Method creation, complex conditional logic

### 2. Arrays and ArrayLists
- **Array Statistics**: Array traversal, min/max/average calculations
- **Find Common Elements**: Array comparison, ArrayList usage
- **Reverse Array**: In-place array manipulation, swapping logic
- **To-Do List Manager**: ArrayList operations, user interaction

### 3. String Manipulation
- **Palindrome Checker**: String processing, character analysis
- **Word Counter**: String splitting, whitespace handling
- **Vowel Counter**: Character iteration, case-insensitive comparison

### 4. Object-Oriented Programming
- **Book Class**: Encapsulation, constructors, getters/setters
- **Rectangle Class**: Method creation, validation, error handling
- **BankAccount Class**: Encapsulation, business logic, data validation

### 5. Algorithms (Searching & Sorting)
- **Linear Search**: Basic searching algorithm, O(n) complexity
- **Binary Search**: Efficient searching, O(log n) complexity
- **Bubble Sort**: Simple sorting algorithm, O(n²) complexity
- **Selection Sort**: Selection-based sorting, O(n²) complexity

### 6. Recursion
- **Factorial Calculator**: Recursive programming, base cases
- **Fibonacci Sequence**: Recursive algorithms, optimization techniques

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- A Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line
- Basic understanding of Java syntax

### Compilation and Execution
```bash
# Navigate to the lab directory
cd java-core-labs/01-Fundamentals

# Compile the Java file
javac GuessingGame.java

# Run the program
java GuessingGame
```

## 📖 Lab Descriptions

### Fundamentals Labs

#### 1. Guessing Game
**File**: `01-Fundamentals/GuessingGame.java`
- Generates a random number between 1-100
- Uses while loop for game continuation
- Provides "too high" or "too low" hints
- Tracks number of attempts

#### 2. Simple Calculator
**File**: `01-Fundamentals/SimpleCalculator.java`
- Takes two numbers and an operator
- Uses switch statement for operation handling
- Includes division by zero protection
- Supports +, -, *, / operations

#### 3. FizzBuzz
**File**: `01-Fundamentals/FizzBuzz.java`
- Prints numbers 1-100 with special rules
- Multiples of 3: "Fizz"
- Multiples of 5: "Buzz"
- Multiples of both: "FizzBuzz"

#### 4. Leap Year Checker
**File**: `01-Fundamentals/LeapYearChecker.java`
- Determines if a year is a leap year
- Handles century year rules
- Includes comprehensive test cases

### Arrays and ArrayLists Labs

#### 5. Array Statistics
**File**: `02-Arrays-ArrayLists/ArrayStatistics.java`
- Calculates minimum, maximum, and average
- Demonstrates array traversal techniques
- Includes error handling for empty arrays

#### 6. Find Common Elements
**File**: `02-Arrays-ArrayLists/FindCommonElements.java`
- Finds elements common to two arrays
- Uses ArrayList for dynamic storage
- Handles duplicate elements

#### 7. Reverse Array
**File**: `02-Arrays-ArrayLists/ReverseArray.java`
- Reverses array in place
- Uses two-pointer technique
- No additional array required

#### 8. To-Do List Manager
**File**: `02-Arrays-ArrayLists/ToDoListManager.java`
- Interactive to-do list application
- Add, remove, and display tasks
- Menu-driven interface

### String Manipulation Labs

#### 9. Palindrome Checker
**File**: `03-String-Manipulation/PalindromeChecker.java`
- Checks if string is palindrome
- Ignores case and non-alphanumeric characters
- Two-pointer approach

#### 10. Word Counter
**File**: `03-String-Manipulation/WordCounter.java`
- Counts words in a sentence
- Handles multiple spaces and whitespace
- Multiple implementation approaches

#### 11. Vowel Counter
**File**: `03-String-Manipulation/VowelCounter.java`
- Counts vowels in a string
- Case-insensitive comparison
- Detailed analysis output

### Object-Oriented Programming Labs

#### 12. Book Class
**File**: `04-Object-Oriented-Programming/Book.java`
- Encapsulation with private fields
- Constructor and getter/setter methods
- Javadoc documentation
- equals() and toString() methods

#### 13. Rectangle Class
**File**: `04-Object-Oriented-Programming/Rectangle.java`
- Width and height properties
- Area and perimeter calculations
- Input validation and error handling
- Scaling functionality

#### 14. BankAccount Class
**File**: `04-Object-Oriented-Programming/BankAccount.java`
- Balance management
- Deposit and withdrawal operations
- Transfer functionality
- Business rule enforcement

### Algorithms Labs

#### 15. Linear Search
**File**: `05-Algorithms/LinearSearch.java`
- Sequential search algorithm
- O(n) time complexity
- Works on unsorted arrays
- Finds all occurrences

#### 16. Binary Search
**File**: `05-Algorithms/BinarySearch.java`
- Divide and conquer approach
- O(log n) time complexity
- Requires sorted array
- Iterative and recursive implementations

#### 17. Bubble Sort
**File**: `05-Algorithms/BubbleSort.java`
- Simple sorting algorithm
- O(n²) time complexity
- Stable and adaptive
- Step-by-step visualization

#### 18. Selection Sort
**File**: `05-Algorithms/SelectionSort.java`
- Selection-based sorting
- O(n²) time complexity
- In-place sorting
- Minimum swaps required

### Recursion Labs

#### 19. Factorial Calculator
**File**: `06-Recursion/FactorialCalculator.java`
- Recursive factorial calculation
- Base case and recursive step
- Multiple implementation approaches
- Performance analysis

#### 20. Fibonacci Sequence
**File**: `06-Recursion/FibonacciSequence.java`
- Recursive Fibonacci calculation
- Memoization optimization
- Step-by-step visualization
- Performance comparison

## 🎓 Learning Objectives

By completing these labs, you will:

1. **Master Java Fundamentals**
   - Variables, data types, and operators
   - Control structures (if-else, loops, switch)
   - Method creation and parameter passing

2. **Understand Data Structures**
   - Array manipulation and traversal
   - ArrayList operations and methods
   - String processing and manipulation

3. **Learn Object-Oriented Programming**
   - Classes, objects, and encapsulation
   - Constructors, getters, and setters
   - Method overloading and overriding

4. **Implement Algorithms**
   - Searching algorithms (linear, binary)
   - Sorting algorithms (bubble, selection)
   - Time and space complexity analysis

5. **Master Recursion**
   - Recursive thinking and problem solving
   - Base cases and recursive steps
   - Optimization techniques (memoization)

## 🔧 How to Use

1. **Start with Fundamentals**: Begin with the `01-Fundamentals` folder
2. **Follow the Order**: Complete labs in numerical order within each category
3. **Read the Comments**: Each file contains detailed comments explaining the logic
4. **Experiment**: Modify the code to understand how changes affect behavior
5. **Test Edge Cases**: Try different inputs to test your understanding

## 📝 Notes

- All programs include comprehensive error handling
- Extensive comments explain the logic and concepts
- Multiple implementation approaches are provided where applicable
- Performance analysis is included for algorithm labs
- Each lab is self-contained and can be run independently

## 🤝 Contributing

Feel free to:
- Add more test cases
- Implement additional algorithms
- Improve error handling
- Add more detailed comments
- Create additional lab exercises

## 📄 License

This project is open source and available under the MIT License.

---

**Happy Coding! 🚀**

These labs provide a solid foundation in Java programming and will help you build strong problem-solving skills. Take your time with each lab, understand the concepts, and don't hesitate to experiment with the code!
