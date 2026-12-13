# 📝 Children Sum in a Binary Tree (GeeksforGeeks)

🔗 [Problem Link](https://www.geeksforgeeks.org/problems/children-sum-parent/1)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Tree

### 🚀 Performance
- **Runtime:** Successfully Evaluated
- **Memory:** N/A

---

### 📜 Problem Description

Given a binary tree, find if it satisfies the Children Sum Property which has the following rules

- Each non-leaf node must have a value equal to the sum of its left and right children's values.
- A NULL child is considered to have a value of 0, and all leaf nodes are considered valid by default.

**Examples:**

```
Input: root = [35, 20, 15, 15, 5, 10, 5]

Output: true
Explanation: Here, every node is sum of its left and right child.
```

```
Input: root = [1, 4, 3, 5]
  
Output: false
Explanation: Here, 1 is the root node and 4, 3 are its child nodes. 4 + 3 = 7 which is not equal to the value of root node. Hence, this tree does not satisfy the given condition.
```