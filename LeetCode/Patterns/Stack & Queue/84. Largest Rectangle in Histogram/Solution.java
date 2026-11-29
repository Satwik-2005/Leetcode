class Solution {
    public int largestRectangleArea(int[] heights) {
        int height = 0;
        int n = heights.length;

        Stack<Integer> stack = new Stack<>();

        int pse = 0;
        int nse = 0;

        int max = Integer.MIN_VALUE;

        for(int i=0;i<n;i++) {
            while(!stack.isEmpty()  &&  heights[stack.peek()] > heights[i]) {
                int element = stack.pop();

                nse = i;
                pse = stack.isEmpty() ? -1 : stack.peek();

                max = Math.max(max, heights[element] * (nse - pse - 1));
            }

            stack.push(i);
        }

        while(!stack.isEmpty()) {
            int element = stack.pop();

            nse = n;
            pse = stack.isEmpty() ? -1 : stack.peek();

            max = Math.max(max, heights[element] * (nse - pse - 1));
        }

        return max;
    }
}