class Solution {

    private int[] previousSmallerAndEqualElement(int[] nums, int n) {
        int[] pse = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i=0;i<n;i++) {
            while(!stack.isEmpty()  &&  nums[stack.peek()] > nums[i])
                stack.pop();

            pse[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(i);
        }

        return pse;
    }

    private int[] nextSmallerElement(int[] nums, int n) {
        int[] nse = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i=n-1;i>=0;i--) {
            while(!stack.isEmpty()  &&  nums[stack.peek()] >= nums[i])
                stack.pop();

            nse[i] = stack.isEmpty() ? n : stack.peek();

            stack.push(i);
        }

        return nse;
    }

    public int sumSubarrayMins(int[] nums) {
        int n = nums.length;

        int[] nse = nextSmallerElement(nums, n);
        int[] pse = previousSmallerAndEqualElement(nums, n);

        int total = 0;
        int MOD = (int) 1e9 + 7;

        for(int i=0;i<n;i++) {
            int left = i - pse[i];
            int right = nse[i] - i;

            total = (int) (total + (left * right * 1L * nums[i]) % MOD) % MOD;
        }

        return total;
    }
}