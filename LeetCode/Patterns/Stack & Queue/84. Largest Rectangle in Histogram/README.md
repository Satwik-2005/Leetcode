# 📝 84. Largest Rectangle in Histogram (LeetCode)

🔗 [Problem Link](https://leetcode.com/problems/largest-rectangle-in-histogram/)

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Array, Stack, Monotonic Stack, Range Minimum/Maximum Query

### 🚀 Performance
- **Runtime:** 114 ms
- **Memory:** 76.5 MB

---

### 📜 Problem Description

Given an array of integers  `heights`  representing the histogram's bar height where the width of each bar is  `1` , return  *the area of the largest rectangle in the histogram* .

**Example 1:**

 ![image](https://assets.leetcode.com/uploads/2021/01/04/histogram.jpg) 

```
Input: heights = [2,1,5,6,2,3]
Output: 10
Explanation: The above is a histogram where width of each bar is 1.
The largest rectangle is shown in the red area, which has an area = 10 units.

```

**Example 2:**

 ![image](https://assets.leetcode.com/uploads/2021/01/04/histogram-1.jpg) 

```
Input: heights = [2,4]
Output: 4

```

**Constraints:**

	
- `1 <= heights.length <= 105`
	
- `0 <= heights[i] <= 104`