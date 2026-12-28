
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        // Phase 1: Difference array
        int[] diff = new int[n];

        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {

                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;

                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        // Phase 2: Prefix sum and greedy
        int sum = 0;
        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            sum += diff[i];

            if (sum == 0) {

                // Position is not illuminated
                count++;

            } else {

                // Calculate bulbs needed for
                // the previous unlit segment
                ans += (count + 2) / 3;

                count = 0;
            }
        }

        // Handle remaining unlit positions
        ans += (count + 2) / 3;

        return ans;
    }
}
