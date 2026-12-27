class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        if(n < 3 || l == r || n > 2 * (r - l) + 1)
            return new int[]{-1};

        int[] A = new int[n];

        int peak = Math.max(1, n - 1 - (r - l));

        A[peak] = r;

        for(int i = peak - 1; i >= 0; i--)
            A[i] = A[i + 1] - 1;

        for(int i = peak + 1; i < n; i++)
            A[i] = A[i - 1] - 1;

        return A;
    }
}