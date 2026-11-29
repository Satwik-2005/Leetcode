class Solution {

    static int[] findPSE(int []heights) {
        int n = heights.length;
        int []pse = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i=0;i<n;i++) {
            while(!stack.isEmpty()  &&  heights[stack.peek()] >= heights[i])
                stack.pop();

            pse[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(i);
        }

        return pse;
    }
    
    static int[] findNSE(int []heights) {
        int n = heights.length;
        int []nse = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i=n-1;i>=0;i--) {
            while(!stack.isEmpty()  &&  heights[stack.peek()] >= heights[i])
                stack.pop();

            nse[i] = stack.isEmpty() ? n : stack.peek();

            stack.push(i);
        }

        return nse;
    }

    public int largestRectangleArea(int[] heights) {
        // Brute Force

        int []nse = findNSE(heights);
        int []pse = findPSE(heights);
        int maxElement= 0;

        for(int i=0;i<heights.length;i++) 
            maxElement = Math.max(maxElement , heights[i] * (nse[i] - pse[i] - 1));

        return maxElement;
    }
}