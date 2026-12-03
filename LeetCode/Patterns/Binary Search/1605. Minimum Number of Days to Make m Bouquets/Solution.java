class Solution {

    private int maximum(int[] nums) {
        int n = nums.length;
        int maximum = nums[0];

        for(int i=1;i<n;i++) 
            maximum = Math.max(maximum, nums[i]);

        return maximum;
    }

    private int minimum(int[] nums) {
        int n = nums.length;
        int minimum = nums[0];

        for(int i=1;i<n;i++) 
            minimum = Math.min(minimum, nums[i]);

        return minimum;
    }

    private boolean minBouquets(int[] bloomDay, int day, int m, int k) {
        int count = 0;
        int n = bloomDay.length;
        int noOfFlowers = 0;

        for(int i=0;i<n;i++) {
            if(bloomDay[i] <= day)
                count += 1;

            else {
                noOfFlowers += (count / k);
                count = 0;
            }

        }

        noOfFlowers += (count / k);
        return (noOfFlowers >= m);
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int low = minimum(bloomDay);
        int high = maximum(bloomDay);
        int ans = high;

        if(bloomDay.length < (m * 1L * k * 1L))
            return -1;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(minBouquets(bloomDay, mid, m, k)) {
                ans = mid;
                high = mid - 1;
            }

            else
                low = mid + 1;
        }

        return ans;
    }
}