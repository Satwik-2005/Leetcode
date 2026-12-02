class Solution {

    int canDeal(int[] weights, int mid, int days, int n) {
        int sum = 0;
        int count = 1;

        for(int i=0;i<n;i++) {
            if(sum + weights[i] > mid) {
                count += 1;
                sum = weights[i];
            }

            else
                sum += weights[i];
        }

        return count;
    }

    int sum(int[] weights, int n) {
        int sum = 0;

        for(int i=0;i<n;i++)
            sum += weights[i];

        return sum;
    }

    int max(int[] weights, int n) {
        int max = weights[0];

        for(int i=1;i<n;i++)
            max = Math.max(max, weights[i]);

        return max;
    }

    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        
        int low = max(weights, n);
        int high = sum(weights, n);
        int ans = -1;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(canDeal(weights, mid, days, n) <= days) {
                ans = mid;
                high = mid - 1;
            }

            else
                low = mid + 1;
        }

        return ans;
    }
}