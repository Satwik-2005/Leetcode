class Solution {
    public int findCenter(int[][] edges) {
        int totalNodes = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= totalNodes; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        for (int i = 1; i <= totalNodes; i++) {
            if (adj.get(i).size() == edges.length) {
                return i;
            }
        }

        return -1;
    }
}
