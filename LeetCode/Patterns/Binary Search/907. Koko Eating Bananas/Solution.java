class Solution {

    private long calculateMinimumBananas(int[] piles, int mid) {
        long maxBananas = 0L;
        int n = piles.length;

        for(int i=0;i<n;i++) 
            maxBananas += (piles[i] + mid - 1L) / mid;

        return maxBananas;
    }
    
    private int maximum(int[] piles) {
        int n = piles.length;
        int maximum = piles[0];

        for(int i=1;i<n;i++) 
            maximum = Math.max(maximum, piles[i]);

        return maximum;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int ans = Integer.MAX_VALUE;

        int low = 1;
        int high = maximum(piles);

        while(low <= high) {
            int mid = low + (high - low) / 2;
            long maxHours = calculateMinimumBananas(piles, mid);

            if(maxHours <= h) {
                ans = mid;
                high = mid - 1;
            }

            else
                low = mid + 1;
        }

        return ans;
    }
}