# Recursion Labs

This folder contains 2 labs focused on recursive programming, covering the fundamental concepts of recursion and its applications.

## Labs Overview

### 1. Factorial Calculator (`FactorialCalculator.java`)
**Learning Objectives:**
- Recursive method implementation
- Base case identification
- Recursive step definition
- Performance analysis and optimization

**Key Concepts:**
- Recursive function calls
- Base case and recursive case
- Stack frame management
- Tail recursion optimization

**How to Run:**
```bash
javac FactorialCalculator.java
java FactorialCalculator
```

### 2. Fibonacci Sequence (`FibonacciSequence.java`)
**Learning Objectives:**
- Recursive problem solving
- Multiple recursive calls
- Memoization optimization
- Performance comparison

**Key Concepts:**
- Recursive tree structure
- Overlapping subproblems
- Memoization technique
- Time complexity analysis

**How to Run:**
```bash
javac FibonacciSequence.java
java FibonacciSequence
```

## Prerequisites

- Completion of previous lab categories
- Understanding of methods and parameters
- Basic knowledge of mathematical concepts
- Familiarity with algorithm analysis

## Learning Path

1. Start with **Factorial Calculator** to learn basic recursion
2. Move to **Fibonacci Sequence** to understand complex recursion
3. Practice with optimization techniques
4. Analyze performance characteristics

## Key Concepts Covered

### Recursion Fundamentals
- **Base Case**: The stopping condition
- **Recursive Case**: The self-referential call
- **Stack Frames**: How recursive calls are managed
- **Call Stack**: The execution order of recursive calls

### Recursive Problem Solving
- **Problem Decomposition**: Breaking problems into smaller parts
- **Inductive Thinking**: Assuming the solution works for smaller cases
- **Mathematical Induction**: Proving recursive solutions
- **Tree Structure**: Visualizing recursive calls

### Optimization Techniques
- **Memoization**: Storing computed results
- **Tail Recursion**: Optimizing recursive calls
- **Iterative Conversion**: Converting recursion to iteration
- **Dynamic Programming**: Solving overlapping subproblems

## Common Challenges

- **Base Case Identification**: Finding the right stopping condition
- **Stack Overflow**: Understanding recursion limits
- **Performance**: Avoiding exponential time complexity
- **Debugging**: Tracing through recursive calls

## Tips for Success

- Start with simple examples
- Draw the recursive tree structure
- Identify the base case first
- Consider the recursive relationship
- Test with small inputs

## Recursion Characteristics

### Factorial
- **Base Case**: n = 0 or n = 1
- **Recursive Case**: n! = n × (n-1)!
- **Time Complexity**: O(n)
- **Space Complexity**: O(n) due to call stack

### Fibonacci
- **Base Cases**: F(0) = 0, F(1) = 1
- **Recursive Case**: F(n) = F(n-1) + F(n-2)
- **Time Complexity**: O(2^n) naive, O(n) memoized
- **Space Complexity**: O(n) due to call stack

## Performance Analysis

### Time Complexity
- **Naive Recursion**: Often exponential (O(2^n))
- **Memoized Recursion**: Often linear (O(n))
- **Tail Recursion**: Same as iteration (O(n))
- **Iterative Approach**: Usually linear (O(n))

### Space Complexity
- **Call Stack**: O(n) for recursion depth
- **Memoization**: O(n) for stored results
- **Iteration**: O(1) for constant space
- **Tail Recursion**: O(1) with optimization

## Optimization Strategies

### Memoization
- **Purpose**: Avoid recalculating the same subproblems
- **Implementation**: Store results in a data structure
- **Trade-off**: Space for time
- **Example**: Fibonacci with memoization

### Tail Recursion
- **Purpose**: Optimize recursive calls
- **Requirement**: Recursive call must be the last operation
- **Benefit**: Can be converted to iteration
- **Example**: Tail recursive factorial

### Iterative Conversion
- **Purpose**: Avoid call stack overhead
- **Method**: Use loops instead of recursion
- **Benefit**: Better space complexity
- **Example**: Iterative factorial and Fibonacci

## Real-World Applications

### Mathematical Problems
- **Factorial**: Permutations and combinations
- **Fibonacci**: Natural growth patterns
- **Powers**: Exponentiation algorithms
- **GCD**: Greatest common divisor

### Data Structures
- **Tree Traversal**: Inorder, preorder, postorder
- **Graph Algorithms**: Depth-first search
- **Divide and Conquer**: Merge sort, quick sort
- **Backtracking**: Puzzle solving

### Problem Solving
- **Tower of Hanoi**: Classic recursive puzzle
- **Binary Search**: Recursive implementation
- **Tree Operations**: Insert, delete, search
- **Dynamic Programming**: Optimal substructure

## Common Recursion Patterns

### Linear Recursion
- **Pattern**: One recursive call per step
- **Example**: Factorial, linear search
- **Time**: O(n)
- **Space**: O(n)

### Binary Recursion
- **Pattern**: Two recursive calls per step
- **Example**: Fibonacci, binary tree traversal
- **Time**: O(2^n) naive, O(n) optimized
- **Space**: O(n)

### Tail Recursion
- **Pattern**: Recursive call is the last operation
- **Example**: Tail recursive factorial
- **Time**: O(n)
- **Space**: O(1) with optimization

## Debugging Recursion

### Common Issues
- **Missing Base Case**: Infinite recursion
- **Incorrect Base Case**: Wrong stopping condition
- **Wrong Recursive Call**: Incorrect parameters
- **Stack Overflow**: Too deep recursion

### Debugging Techniques
- **Print Statements**: Trace recursive calls
- **Call Tree**: Draw the recursion structure
- **Step-by-Step**: Trace through small examples
- **Test Cases**: Use known inputs and outputs

## Next Steps

After completing these labs, you'll be ready to move on to:
- **Advanced Recursion** - More complex recursive problems
- **Dynamic Programming** - Optimizing recursive solutions
- **Tree Algorithms** - Recursive tree operations
- **Graph Algorithms** - Recursive graph traversal
