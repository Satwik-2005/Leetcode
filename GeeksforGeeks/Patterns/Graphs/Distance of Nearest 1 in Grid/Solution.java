class Trivial {
    int row;
    int col;
    int steps;
    
    public Trivial(int row, int col, int steps) {
        this.row = row;
        this.col = col;
        this.steps = steps;
    }
}


class Solution {
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        // code here
        int n = grid.length;
        int m = grid[0].length;
        
        Queue<Trivial> queue = new LinkedList<>();
        int[][] visited = new int[n][m];
        ArrayList<ArrayList<Integer>> level = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> temp = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                temp.add(0);
            }
            level.add(temp);
        }
        
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(grid[i][j] == 1) {
                    queue.offer(new Trivial(i, j, 0));
                    visited[i][j] = 1;
                }
            }
        }
        
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};
        
        while(!queue.isEmpty()) {
            Trivial node = queue.poll();
            
            int row = node.row;
            int col = node.col;
            int steps = node.steps;
            
            level.get(row).set(col, steps);
            
            for(int i=0;i<4;i++) {
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                
                if(
                    newRow >= 0  &&  newRow < n  &&  
                    newCol >= 0  &&  newCol < m  &&
                    visited[newRow][newCol] == 0  &&
                    grid[newRow][newCol] == 0
                ) {
                    visited[newRow][newCol] = 1;
                    queue.offer(new Trivial(newRow, newCol, steps + 1));
                }
            }
        }
        
        return level;
    }
}