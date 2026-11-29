class Solution {

    static int[] prevSmallerOrEqual(int[] nums) {
        int n = nums.length;
        int[] psee = new int[n];
        java.util.Stack<Integer> st = new java.util.Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i])
                st.pop();
            psee[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return psee;
    }

    static int[] nextSmaller(int[] nums) {
        int n = nums.length;
        int[] nse = new int[n];
        java.util.Stack<Integer> st = new java.util.Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i])
                st.pop();
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return nse;
    }

    static int[] prevGreaterOrEqual(int[] nums) {
        int n = nums.length;
        int[] pgee = new int[n];
        java.util.Stack<Integer> st = new java.util.Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] < nums[i])
                st.pop();
            pgee[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return pgee;
    }

    static int[] nextGreater(int[] nums) {
        int n = nums.length;
        int[] nge = new int[n];
        java.util.Stack<Integer> st = new java.util.Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i])
                st.pop();
            nge[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return nge;
    }

    public long sumOfSubarraysMinimum(int[] nums) {
        int n = nums.length;
        int[] left = prevSmallerOrEqual(nums);
        int[] right = nextSmaller(nums);
        long total = 0;

        for (int i = 0; i < n; i++) {
            long l = i - left[i];
            long r = right[i] - i;
            total += l * r * nums[i];
        }
        return total;
    }

    public long sumOfSubarraysMaximum(int[] nums) {
        int n = nums.length;
        int[] left = prevGreaterOrEqual(nums);
        int[] right = nextGreater(nums);
        long total = 0;

        for (int i = 0; i < n; i++) {
            long l = i - left[i];
            long r = right[i] - i;
            total += l * r * nums[i];
        }
        return total;
    }

    public long subArrayRanges(int[] nums) {
        return sumOfSubarraysMaximum(nums) - sumOfSubarraysMinimum(nums);
    }
}
