# Algorithms Labs

This folder contains 4 labs focused on fundamental algorithms for searching and sorting, covering both implementation and performance analysis.

## Labs Overview

### 1. Linear Search (`LinearSearch.java`)
**Learning Objectives:**
- Sequential search algorithm
- Time complexity analysis
- Array traversal techniques
- Multiple occurrence handling

**Key Concepts:**
- O(n) time complexity
- Sequential element checking
- Linear search variations
- Performance characteristics

**How to Run:**
```bash
javac LinearSearch.java
java LinearSearch
```

### 2. Binary Search (`BinarySearch.java`)
**Learning Objectives:**
- Divide and conquer approach
- Sorted array requirements
- Logarithmic time complexity
- Iterative and recursive implementations

**Key Concepts:**
- O(log n) time complexity
- Divide and conquer strategy
- Sorted array prerequisite
- Midpoint calculation

**How to Run:**
```bash
javac BinarySearch.java
java BinarySearch
```

### 3. Bubble Sort (`BubbleSort.java`)
**Learning Objectives:**
- Simple sorting algorithm
- Adjacent element comparison
- Adaptive sorting behavior
- Step-by-step visualization

**Key Concepts:**
- O(n²) time complexity
- Adjacent element swapping
- Adaptive optimization
- Stable sorting algorithm

**How to Run:**
```bash
javac BubbleSort.java
java BubbleSort
```

### 4. Selection Sort (`SelectionSort.java`)
**Learning Objectives:**
- Selection-based sorting
- Minimum element finding
- In-place sorting
- Performance analysis

**Key Concepts:**
- O(n²) time complexity
- Selection strategy
- In-place algorithm
- Unstable sorting

**How to Run:**
```bash
javac SelectionSort.java
java SelectionSort
```

## Prerequisites

- Completion of previous lab categories
- Understanding of arrays and loops
- Basic knowledge of time complexity
- Familiarity with method implementation

## Learning Path

1. Start with **Linear Search** to understand basic searching
2. Move to **Binary Search** to learn efficient searching
3. Practice with **Bubble Sort** to understand simple sorting
4. Complete with **Selection Sort** to master selection-based sorting

## Key Concepts Covered

### Searching Algorithms
- **Linear Search**: Sequential element checking
- **Binary Search**: Divide and conquer approach
- **Time Complexity**: O(n) vs O(log n)
- **Space Complexity**: Constant vs logarithmic

### Sorting Algorithms
- **Bubble Sort**: Adjacent element comparison
- **Selection Sort**: Minimum element selection
- **Time Complexity**: O(n²) for both
- **Stability**: Stable vs unstable sorting

### Algorithm Analysis
- **Time Complexity**: How runtime scales with input size
- **Space Complexity**: How memory usage scales
- **Best/Worst/Average Cases**: Different performance scenarios
- **Optimization**: Improving algorithm efficiency

## Common Challenges

- **Index Management**: Avoiding off-by-one errors
- **Boundary Conditions**: Handling edge cases correctly
- **Performance Understanding**: Grasping complexity concepts
- **Implementation Details**: Getting the algorithm logic right

## Tips for Success

- Trace through algorithms step-by-step
- Use small examples to understand logic
- Compare different approaches
- Analyze time and space complexity
- Test with various input sizes

## Algorithm Characteristics

### Linear Search
- **Time Complexity**: O(n) worst case, O(1) best case
- **Space Complexity**: O(1)
- **Stability**: N/A (not applicable)
- **Use Case**: Unsorted arrays, small datasets

### Binary Search
- **Time Complexity**: O(log n) worst case
- **Space Complexity**: O(1) iterative, O(log n) recursive
- **Stability**: N/A (not applicable)
- **Use Case**: Sorted arrays, large datasets

### Bubble Sort
- **Time Complexity**: O(n²) worst case, O(n) best case
- **Space Complexity**: O(1)
- **Stability**: Stable
- **Use Case**: Small datasets, educational purposes

### Selection Sort
- **Time Complexity**: O(n²) all cases
- **Space Complexity**: O(1)
- **Stability**: Unstable
- **Use Case**: Small datasets, minimum swaps needed

## Performance Comparison

| Algorithm | Best Case | Average Case | Worst Case | Space |
|-----------|-----------|--------------|------------|-------|
| Linear Search | O(1) | O(n) | O(n) | O(1) |
| Binary Search | O(1) | O(log n) | O(log n) | O(1) |
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) |

## Real-World Applications

### Searching
- **Database Queries**: Finding records efficiently
- **File Systems**: Locating files and directories
- **Web Search**: Finding relevant content
- **Data Analysis**: Searching through datasets

### Sorting
- **Data Processing**: Organizing information
- **User Interfaces**: Displaying sorted lists
- **Database Operations**: Ordering query results
- **Algorithm Prerequisites**: Preparing data for other algorithms

## Optimization Techniques

### Search Optimization
- **Binary Search**: Use for sorted data
- **Hash Tables**: O(1) average case
- **Indexing**: Pre-computed search structures
- **Caching**: Store frequently accessed results

### Sort Optimization
- **Merge Sort**: O(n log n) guaranteed
- **Quick Sort**: O(n log n) average case
- **Heap Sort**: O(n log n) guaranteed
- **Radix Sort**: O(dn) for specific data types

## Next Steps

After completing these labs, you'll be ready to move on to:
- **Recursion** - Solving problems with recursive approaches
- **Advanced Algorithms** - More complex sorting and searching
- **Data Structures** - Trees, graphs, and hash tables
- **Algorithm Design** - Creating your own algorithms
