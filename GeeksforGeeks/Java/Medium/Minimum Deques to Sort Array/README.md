# 📝 Minimum Deques to Sort Array (GeeksforGeeks)

🔗 [Problem Link](https://www.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Sorting, Greedy, Deque, Arrays

### 🚀 Performance
- **Runtime:** Successfully Evaluated
- **Memory:** N/A

---

### 📜 Problem Description

Given an array  **arr[]**  of distinct integers, find the minimum number of deques required to arrange the elements in increasing order.

- Process the elements from left to right.
- Each element must be inserted at either the front or the back of any existing deque, or into a new empty deque.
- Once inserted, an element cannot be moved or removed.
- After processing all elements, each deque must contain its elements in increasing order.
- The deques can be arranged in some order such that concatenating them gives the sorted array.

**Examples:**

```
Input: arr[] = [3, 6, 0, 9, 5, 4]
Output: 2
Explanation: After inserting 3, 6, 0, 9, deque holds [0, 3, 6, 9], and 5 cannot be inserted at either end while maintaining the increasing order. Hence, one deque is not enough. The elements can be arranged into two deques: [0, 3] and [4, 5, 6, 9]. Concatenating them forms a sorted array. Hence, the minimum number of deques required is 2.
```

```
Input: arr[] = [50, 45, 55, 60, 65, 40, 70, 35, 30, 75]
Output: 1
Explanation: All elements can be inserted into a single deque to obtain [30, 35, 40, 45, 50, 55, 60, 65, 70, 75]. Hence, only one deque is required.
```