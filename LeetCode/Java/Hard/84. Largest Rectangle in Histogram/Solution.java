class Solution {
    public int largestRectangleArea(int[] heights) {
        // Optimal One

        int n = heights.length;
        int maxElement = Integer.MIN_VALUE;
        Stack<Integer> stack = new Stack<>();
        int nse = 0;
        int pse = 0;

        for(int i=0;i<n;i++) {
            while(!stack.isEmpty()  &&  heights[stack.peek()] > heights[i]) {
                int element = stack.pop();
                nse = i;
                pse = stack.isEmpty() ? -1 : stack.peek();

                maxElement = Math.max(maxElement , heights[element] * (nse - pse - 1));
            }

            stack.push(i);
        }

        while(!stack.isEmpty()) {
            nse = n;
            int element = stack.pop();
            pse = stack.isEmpty() ? -1 : stack.peek();

            maxElement = Math.max(maxElement , (nse - pse - 1) * heights[element]);
        }

        return maxElement;
    }
}