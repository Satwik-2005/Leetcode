class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();
        
        int[] indegree = new int[V];
        
        for(int i=0;i<V;i++) 
            for(Integer it : adj.get(i))
                indegree[it] += 1;
                
        Queue<Integer> queue = new LinkedList<>();
        
        for(int i=0;i<V;i++)
            if(indegree[i] == 0)
                queue.offer(i);
        
        ArrayList<Integer> temp = new ArrayList<>();
        int index = 0;
                
        while(!queue.isEmpty()) {
            int node = queue.poll();
            temp.add(node);
            
            for(Integer it : adj.get(node)) {
                indegree[it] -= 1;
                
                if(indegree[it] == 0)
                    queue.offer(it);
            }
        }
        
        return temp;
    }
}