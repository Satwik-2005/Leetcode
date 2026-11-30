class Solution {

    public int lHist(int[] heights) {
        int n = heights.length;
        int maxElement = Integer.MIN_VALUE;
        Stack<Integer> stack = new Stack<>();
        int nse, pse;

        for(int i = 0; i < n; i++) {
            while(!stack.isEmpty() && heights[stack.peek()] > heights[i]) {
                int element = stack.pop();
                nse = i;
                pse = stack.isEmpty() ? -1 : stack.peek();

                maxElement = Math.max(
                    maxElement,
                    heights[element] * (nse - pse - 1)
                );
            }
            stack.push(i);
        }

        while(!stack.isEmpty()) {
            nse = n;
            int element = stack.pop();
            pse = stack.isEmpty() ? -1 : stack.peek();

            maxElement = Math.max(
                maxElement,
                heights[element] * (nse - pse - 1)
            );
        }

        return maxElement;
    }

    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int maxElement = 0;

        int prefix[][] = new int[n][m];

        for(int j = 0; j < m; j++) {
            int sum = 0;

            for(int i = 0; i < n; i++) {
                if(matrix[i][j] == '1') {
                    sum += 1;
                } else {
                    sum = 0;
                }
                prefix[i][j] = sum;
            }
        }

        for(int i = 0; i < n; i++) {
            maxElement = Math.max(maxElement, lHist(prefix[i]));
        }

        return maxElement;
    }
}