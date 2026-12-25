# 📝 Number of Ways to Arrive at Destination (GeeksforGeeks)

🔗 [Problem Link](https://www.geeksforgeeks.org/problems/number-of-ways-to-arrive-at-destination/1)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Graph, Shortest Path

### 🚀 Performance
- **Runtime:** Successfully Evaluated
- **Memory:** N/A

---

### 📜 Problem Description

Given an undirected weighted graph with V vertices numbered from  **0**  to  **V - 1** , represented by an adjacency list  **adj[][][]** , where each adj[u] contains pairs [v, t] indicating an edge between vertices u and v with travel time t.

Find the number of distinct paths from vertex 0 to vertex V - 1 that have the minimum total travel time. Return 0 if vertex V - 1 is unreachable from vertex 0.

**Examples:**

```
Input: adj[][][] = [[[1, 2], [3, 5]], [[0, 2], [2, 3], [3, 3]], [[1, 3], [3, 4]], [[0, 5], [1, 3], [2, 4]]]
    
Output: 2
Explanation: The minimum time to reach vertex 3 from vertex 0 is 5.
Two paths achieve this minimum time:
0 -> 3
0 -> 1 -> 3
```

```
Input: adj[][][] = [[[2, 3], [4, 2], [5, 7]], [[5, 4], [4, 1]], [[0, 3], [3, 1], [5, 5]], [[2, 1], [5, 3]], [[0, 2], [1, 1], [5, 5]], [[0, 7], [2, 5], [3, 3], [1, 4], [4, 5]]]
    
Output: 4
Explanation: The minimum time to reach vertex 5 from vertex 0 is 7.
Four paths achieve this minimum time:
0 -> 5
0 -> 4 -> 5
0 -> 4 -> 1 -> 5
0 -> 2 -> 3 -> 5
```