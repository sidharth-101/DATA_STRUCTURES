# GourmetReserve DSA: Restaurant Reservation & Algorithmic Allocation System

**Course Code:** `26MCC1L211: DATA STRUCTURES AND ALGORITHMS PRACTICAL`  
**Tech Stack:** Pure Java SE Standard Edition & Modern Web Dashboard (Zero External Dependencies)

---

## 🌟 Key Features & Phase Breakdown

- **Phase 1: Linear Data Structures (CLO1)**
  - Generic Doubly Linked List for active reservation records.
  - FIFO Queue for walk-in waiting list.
  - LIFO Stack for cancellation & action undo history.
  - Stack-based Infix-to-Postfix billing formula evaluator.
- **Phase 2: Hierarchical & Graph Structures (CLO2)**
  - Menu Binary Tree with Pre-order, In-order, and Post-order visual traversals.
  - Binary Search Tree (BST) for $O(\log n)$ reservation indexing and range queries.
  - Restaurant Floor Plan Graph with Adjacency Matrix & List.
  - Breadth-First Search (BFS) for shortest path table assignment & Depth-First Search (DFS) for waiter patrol route.
- **Phase 3: Searching & Sorting Operations (CLO2)**
  - Linear Search vs. Binary Search with comparison counters.
  - Interactive Sorting Race: Quick Sort ($O(n \log n)$ in-place), Merge Sort ($O(n \log n)$ stable), and Insertion Sort ($O(n)$ adaptive).
- **Phase 4: Advanced Algorithmic Problem Solving (CLO3)**
  - **Greedy Technique:** Interval Scheduling / Table Slot Optimization (Earliest Deadline First).
  - **Dynamic Programming:** 0/1 Knapsack Combo Meal Optimizer (Budget limit vs Satisfaction score).
  - **Backtracking:** Constraint-Satisfaction Table Seating Arrangement (VIP, party size, distancing).

---

## 🚀 Quickstart Instructions

### 1. Compile Java Code
```powershell
javac -d bin -sourcepath src/main/java src/main/java/com/restaurant/dsa/Main.java
```

### 2. Run Automated DSA Practical Test Suite
```powershell
java -cp bin com.restaurant.dsa.Main --test
```

### 3. Launch Web Application & Server
```powershell
java -cp bin com.restaurant.dsa.Main
```
Visit in your browser:
- **Interactive Presentation Dashboard:** [http://localhost:8080](http://localhost:8080)
- **Academic Lab Report & 1-Click PDF Export:** [http://localhost:8080/docs/documentation.html](http://localhost:8080/docs/documentation.html)
