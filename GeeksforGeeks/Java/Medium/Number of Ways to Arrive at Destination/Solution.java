class Pair {
    int cost;
    int node;
    
    public Pair(int cost, int node) {
        this.cost = cost;
        this.node = node;
    }
}


class Solution {
    
    private static final int MOD = 1_000_000_007;
    
    public int countPaths(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n = adj.size();
        
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (x, y) -> Integer.compare(x.cost, y.cost)
        );
        int[] distance = new int[n];
        int[] ways = new int[n];
        
        Arrays.fill(distance, (int) (1e9));
        Arrays.fill(ways, 0);
        pq.offer(new Pair(0, 0));
        
        distance[0] = 0;
        ways[0] = 1;
        
        while(!pq.isEmpty()) {
            Pair temp = pq.poll();
            
            int cost = temp.cost;
            int node = temp.node;
            
            for(ArrayList<Integer> it : adj.get(node)) {
                int edgeWeight = it.get(1);
                int adjNode = it.get(0);
                
                if(cost + edgeWeight < distance[adjNode]) {
                    distance[adjNode] = cost + edgeWeight;
                    pq.offer(new Pair(cost + edgeWeight, adjNode));
                    ways[adjNode] = ways[node];
                }
                
                else if(distance[adjNode] == edgeWeight + cost)
                    ways[adjNode] = (ways[adjNode] + ways[node]) % MOD;
            }
        }
        
        return ways[n - 1] % MOD;
    }
}
