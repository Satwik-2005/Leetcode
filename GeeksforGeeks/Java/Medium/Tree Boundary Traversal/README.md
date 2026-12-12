# 📝 Tree Boundary Traversal (GeeksforGeeks)

🔗 [Problem Link](https://www.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Tree

### 🚀 Performance
- **Runtime:** Successfully Evaluated
- **Memory:** N/A

---

### 📜 Problem Description

Given a  **root** of a Binary Tree, return its boundary traversal in the following order:

1. Left Boundary: The root (if it is not a leaf), followed by the non-leaf nodes on the path that starts at the left child of the root and moves down, preferring the left child over the right.
2. Leaf Nodes: All leaf nodes from left to right, covering every leaf in the tree.
3. Reverse Right Boundary: The non-leaf nodes on the path that starts at the right child of the root and moves down, preferring the right child over the left, added in reverse order.

**Note:**  The root is included once, leaves are added separately to avoid repetition, and the right boundary follows traversal preference not the path from the rightmost leaf.

**Examples:**

```
Input: root = [1, 2, 3, 4, 5, 6, 7, N, N, 8, 9]
Output: [1, 2, 4, 8, 9, 6, 7, 3]
Explanation: 
Root: [1]
Left boundary: [2] 
Leaf nodes: [4, 8, 9, 6, 7] 
Right boundary: [3] 
Final traversal: [1, 2, 4, 8, 9, 6, 7, 3].

```

```
Input: root = [1, N, 2, N, 3, N, 4] 
Output: [1, 4, 3, 2]
Explanation:
Root: [1]
Left boundary: [] (as there is no left subtree)
Leaf nodes: [4]
Right boundary: [3, 2] (in reverse order)
Final traversal: [1, 4, 3, 2]

```