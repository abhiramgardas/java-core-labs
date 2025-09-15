# String Manipulation Labs

This folder contains 3 labs focused on string processing, text analysis, and character manipulation in Java.

## Labs Overview

### 1. Palindrome Checker (`PalindromeChecker.java`)
**Learning Objectives:**
- String processing and cleaning
- Character analysis and filtering
- Two-pointer technique
- Case-insensitive comparison

**Key Concepts:**
- String methods (charAt, length, toLowerCase)
- Character class methods (isLetterOrDigit)
- StringBuilder for string building
- Two-pointer algorithm

**How to Run:**
```bash
javac PalindromeChecker.java
java PalindromeChecker
```

### 2. Word Counter (`WordCounter.java`)
**Learning Objectives:**
- String splitting and tokenization
- Whitespace handling
- Word counting algorithms
- Multiple implementation approaches

**Key Concepts:**
- String split method with regex
- Character-by-character processing
- Whitespace detection
- Array length and iteration

**How to Run:**
```bash
javac WordCounter.java
java WordCounter
```

### 3. Vowel Counter (`VowelCounter.java`)
**Learning Objectives:**
- Character iteration and analysis
- Case-insensitive processing
- String statistics and analysis
- Multiple counting approaches

**Key Concepts:**
- Character comparison and counting
- Switch statements vs if-else
- String analysis and statistics
- Percentage calculations

**How to Run:**
```bash
javac VowelCounter.java
java VowelCounter
```

## Prerequisites

- Completion of Fundamentals and Arrays labs
- Understanding of loops and conditionals
- Basic knowledge of string methods
- Familiarity with character processing

## Learning Path

1. Start with **Palindrome Checker** to learn string cleaning and comparison
2. Move to **Word Counter** to understand string splitting and tokenization
3. Complete with **Vowel Counter** to master character analysis and statistics

## Key Concepts Covered

### String Processing
- **Cleaning**: Removing unwanted characters
- **Normalization**: Converting to consistent format
- **Splitting**: Breaking strings into tokens
- **Analysis**: Extracting meaningful information

### Character Operations
- **Iteration**: Processing each character
- **Classification**: Identifying character types
- **Comparison**: Case-insensitive matching
- **Counting**: Aggregating character statistics

### Algorithm Techniques
- **Two-Pointer**: Efficient string comparison
- **Linear Processing**: Character-by-character analysis
- **Regex Splitting**: Pattern-based tokenization
- **Statistical Analysis**: Calculating percentages and ratios

## Common Challenges

- **Case Sensitivity**: Handling different letter cases
- **Whitespace**: Managing spaces, tabs, and newlines
- **Special Characters**: Dealing with punctuation and symbols
- **Empty Strings**: Handling null and empty inputs

## Tips for Success

- Use helper methods to break down complex logic
- Test with various input types (empty, single character, mixed case)
- Consider edge cases (special characters, multiple spaces)
- Practice with different string methods
- Draw diagrams to visualize string processing

## String Methods Used

### Core String Methods
- `length()`: Get string length
- `charAt(int)`: Get character at index
- `toLowerCase()`: Convert to lowercase
- `toUpperCase()`: Convert to uppercase
- `trim()`: Remove leading/trailing whitespace

### String Manipulation
- `split(String)`: Split string by delimiter
- `substring(int, int)`: Extract substring
- `replace(String, String)`: Replace characters
- `contains(String)`: Check if string contains substring

### Character Methods
- `Character.isLetter(char)`: Check if character is letter
- `Character.isDigit(char)`: Check if character is digit
- `Character.isLetterOrDigit(char)`: Check if alphanumeric
- `Character.isWhitespace(char)`: Check if whitespace

## Performance Considerations

- **String Immutability**: Strings cannot be changed, new objects created
- **StringBuilder**: Use for frequent string modifications
- **Character Access**: O(1) for charAt, O(n) for searching
- **Memory Usage**: Consider string object creation overhead

## Real-World Applications

- **Text Processing**: Document analysis and manipulation
- **Data Validation**: Input sanitization and verification
- **Search Algorithms**: Pattern matching and text search
- **Natural Language Processing**: Text analysis and understanding

## Next Steps

After completing these labs, you'll be ready to move on to:
- **Object-Oriented Programming** - Creating classes and objects
- **Algorithms** - Implementing search and sort algorithms
- **Recursion** - Solving problems with recursive approaches
