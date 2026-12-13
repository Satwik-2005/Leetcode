# 📝 Nodes at Distance in Binary Tree (GeeksforGeeks)

🔗 [Problem Link](https://www.geeksforgeeks.org/problems/nodes-at-given-distance-in-binary-tree/1)

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Tree

### 🚀 Performance
- **Runtime:** Successfully Evaluated
- **Memory:** N/A

---

### 📜 Problem Description

Given the  **root**  of a binary tree, the value of a  **target**  node, and an integer  **k** , return all the nodes that are exactly k edges away from the target node. Return the node values in sorted order.

**Note:**

- The tree does not contain parent pointers.

- All node values are unique.

- The target node is guaranteed to be present in the tree.

**Examples:**

```
Input: root = [1, 2, 3, 4, 5], target = 2, k = 2   
 
Output: [3]
Explanation: Nodes at a distance 2 from the given node 2 is 3.

```

```
Input: root = [1, 2, 3, 4, 5, 6, 7], target = 3, k = 1
 
Output: [1, 6, 7]
Explanation: Nodes at a distance 1 from the given target node 3 are 1, 6 & 7.
```