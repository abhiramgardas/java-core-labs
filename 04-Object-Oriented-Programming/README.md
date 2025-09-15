# Object-Oriented Programming Labs

This folder contains 3 labs focused on object-oriented programming principles, including encapsulation, classes, and object design.

## Labs Overview

### 1. Book Class (`Book.java`)
**Learning Objectives:**
- Class creation and structure
- Encapsulation with private fields
- Constructor implementation
- Getter and setter methods

**Key Concepts:**
- Private fields and public methods
- Constructor overloading
- Javadoc documentation
- equals() and toString() methods

**How to Run:**
```bash
javac Book.java
java Book
```

### 2. Rectangle Class (`Rectangle.java`)
**Learning Objectives:**
- Method creation and implementation
- Input validation and error handling
- Business logic implementation
- Method overloading

**Key Concepts:**
- Method definition and parameters
- Input validation with exceptions
- Mathematical calculations
- Method chaining and utility methods

**How to Run:**
```bash
javac Rectangle.java
java Rectangle
```

### 3. BankAccount Class (`BankAccount.java`)
**Learning Objectives:**
- Complex business logic
- State management
- Transaction processing
- Error handling and validation

**Key Concepts:**
- State management with private fields
- Business rule enforcement
- Transaction processing
- Comprehensive error handling

**How to Run:**
```bash
javac BankAccount.java
java BankAccount
```

## Prerequisites

- Completion of previous lab categories
- Understanding of methods and parameters
- Basic knowledge of classes and objects
- Familiarity with error handling

## Learning Path

1. Start with **Book Class** to learn basic OOP concepts
2. Move to **Rectangle Class** to understand method implementation
3. Complete with **BankAccount Class** to master complex business logic

## Key Concepts Covered

### Encapsulation
- **Private Fields**: Data hiding and protection
- **Public Methods**: Controlled access to data
- **Getters/Setters**: Safe data access and modification
- **Validation**: Ensuring data integrity

### Class Design
- **Constructors**: Object initialization
- **Methods**: Behavior implementation
- **Fields**: State representation
- **Documentation**: Code clarity and maintainability

### Object-Oriented Principles
- **Abstraction**: Hiding implementation details
- **Encapsulation**: Bundling data and methods
- **Inheritance**: (Not covered in these labs)
- **Polymorphism**: (Not covered in these labs)

## Common Challenges

- **Access Modifiers**: Understanding when to use private vs public
- **Validation Logic**: Implementing comprehensive input validation
- **State Management**: Maintaining consistent object state
- **Error Handling**: Providing meaningful error messages

## Tips for Success

- Design classes with clear responsibilities
- Use descriptive names for methods and variables
- Implement comprehensive validation
- Write clear documentation
- Test with various scenarios

## OOP Best Practices

### Class Design
- **Single Responsibility**: Each class should have one purpose
- **Clear Naming**: Use descriptive names for classes, methods, and variables
- **Proper Encapsulation**: Hide implementation details
- **Consistent Interface**: Maintain consistent method signatures

### Method Design
- **Clear Purpose**: Each method should do one thing well
- **Appropriate Parameters**: Use the right number and types
- **Return Values**: Return meaningful and consistent types
- **Error Handling**: Handle errors gracefully

### Documentation
- **Javadoc Comments**: Document all public methods
- **Parameter Descriptions**: Explain what each parameter does
- **Return Value Descriptions**: Explain what methods return
- **Exception Documentation**: Document possible exceptions

## Design Patterns Demonstrated

### Data Transfer Object (DTO)
- **Book Class**: Simple data container with getters/setters
- **Purpose**: Transfer data between layers
- **Characteristics**: Simple, focused, minimal logic

### Business Object
- **BankAccount Class**: Contains business logic and rules
- **Purpose**: Encapsulate business operations
- **Characteristics**: Complex logic, state management, validation

### Value Object
- **Rectangle Class**: Represents a mathematical concept
- **Purpose**: Model domain concepts
- **Characteristics**: Immutable-like behavior, calculations

## Real-World Applications

- **Domain Modeling**: Representing real-world concepts
- **API Design**: Creating reusable components
- **Data Validation**: Ensuring data integrity
- **Business Logic**: Implementing complex rules

## Next Steps

After completing these labs, you'll be ready to move on to:
- **Algorithms** - Implementing search and sort algorithms
- **Recursion** - Solving problems with recursive approaches
- **Advanced OOP** - Inheritance, polymorphism, and design patterns
