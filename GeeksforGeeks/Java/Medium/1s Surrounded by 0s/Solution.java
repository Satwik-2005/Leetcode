class Pair {
    int row;
    int col;
    
    public Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}


class Solution {
    public int cntOnes(int[][] grid) {
        // code here
        int n = grid.length;
        int m = grid[0].length;
        
        Queue<Pair> queue = new LinkedList<>();
        int[][] visited = new int[n][m];
        
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(i == 0  ||  i == n - 1  ||  j == 0  ||  j == m - 1) {
                    if(grid[i][j] == 1) {
                        queue.offer(new Pair(i, j));
                        visited[i][j] = 1;
                    }
                }
            }
        }
        
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};
        
        while(!queue.isEmpty()) {
            Pair pair = queue.poll();
            int row = pair.row;
            int col = pair.col;
            
            for(int i=0;i<4;i++) {
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                
                if(
                    newRow >= 0  &&  newCol >= 0  &&
                    newRow < n  &&  newCol < m  &&
                    grid[newRow][newCol] == 1  && 
                    visited[newRow][newCol] == 0
                ) {
                    visited[newRow][newCol] = 1;
                    queue.offer(new Pair(newRow, newCol));
                }
            }
        }
        
        int count = 0;
        
        if(n > 1  &&  m > 1) {
            for(int i=1;i<n-1;i++)
                for(int j=1;j<m-1;j++)
                    if(grid[i][j] == 1  &&  visited[i][j] == 0)
                        count += 1;
                
        }
                    
        return count;
    }
};