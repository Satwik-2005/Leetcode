class Solution {

    private long atMost(int[] arr, int k) {
        long total = 0;
        long run = 0;

        for(int x : arr) {
            if(x <= k)
                run++;
            else
                run = 0;

            total += run;
        }

        return total;
    }

    public int countSubarrays(int[] arr, int l, int r) {
        return (int) (atMost(arr, r) - atMost(arr, l - 1));
    }
}