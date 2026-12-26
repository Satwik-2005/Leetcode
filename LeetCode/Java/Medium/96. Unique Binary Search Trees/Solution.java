class Solution {
    public int numTrees(int n) {
        int[] dp = new int[n + 1];
        
        // Base cases: empty tree and 1-node tree each have 1 unique structure
        dp[0] = 1;
        dp[1] = 1;

        // Calculate number of unique BSTs for each total node count 'nodes'
        for (int nodes = 2; nodes <= n; nodes++) {
            // Try every value 'root' from 1 to 'nodes' as the root
            for (int root = 1; root <= nodes; root++) {
                int leftSubtrees = dp[root - 1];
                int rightSubtrees = dp[nodes - root];
                dp[nodes] += leftSubtrees * rightSubtrees;
            }
        }

        return dp[n];
    }
}
