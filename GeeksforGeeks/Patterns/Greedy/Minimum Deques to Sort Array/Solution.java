class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        boolean[] seen = new boolean[n + 2];   // rank r is stored at index r + 1
        int count = 0;

        for(int x : arr) {
            int r = Arrays.binarySearch(sorted, x) + 1;

            if(!seen[r - 1] && !seen[r + 1])
                count++;                        // no neighbour yet, so a new deque

            seen[r] = true;
        }

        return count;
    }
}