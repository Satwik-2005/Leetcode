class Solution {

    private int thresholdValue(int[] nums, int mid, int threshold) {
        int n = nums.length;
        int sum = 0;

        for(int i=0;i<n;i++) 
            sum += (int)Math.ceil(nums[i] / (double)mid);

        if(sum <= threshold)
            return sum;

        return Integer.MAX_VALUE;
    }

    private int maximum(int[] nums) {
        int maximum = nums[0];
        int n = nums.length;

        for(int i=1;i<n;i++) 
            maximum = Math.max(maximum, nums[i]);

        return maximum;
    }
    
    private int minimum(int[] nums) {
        int minimum = nums[0];
        int n = nums.length;

        for(int i=1;i<n;i++) 
            minimum = Math.min(minimum, nums[i]);

        return minimum;
    }

    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length;

        int low = 1;
        int high = maximum(nums);
        int ans = high;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(thresholdValue(nums, mid, threshold) <= threshold) {
                ans = mid;
                high = mid - 1;
            }

            else
                low = mid + 1;
        }

        return ans;
    }
}