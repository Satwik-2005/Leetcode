class Trivial {
    int row;
    int col;
    int time;
    
    public Trivial(int row, int col, int time) {
        this.row = row;
        this.col = col;
        this.time = time;
    }
}


class Solution {
    public int orangesRot(int[][] mat) {
        // code here
        int n = mat.length;
        int m = mat[0].length;
        
        Queue<Trivial> queue = new LinkedList<>();
        int[][] visited = new int[n][m];
        
        int countFresh = 0;
        
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(mat[i][j] == 2) {
                    queue.offer(new Trivial(i, j, 0));
                    visited[i][j] = 2;
                }
                    
                if(mat[i][j] == 1)
                    countFresh += 1;
            }
        }
        
        int time = 0;
        int count = 0;
        
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};
        
        while(!queue.isEmpty()) {
            Trivial temp = queue.poll();
            int row = temp.row;
            int col = temp.col;
            int tm = temp.time;
            
            time = Math.max(time, tm);
            
            for(int i=0;i<4;i++) {
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                
                if(
                    newRow >= 0  &&  newRow < n  &&
                    newCol >= 0  &&  newCol < m  &&
                    mat[newRow][newCol] == 1  && 
                    visited[newRow][newCol] != 2
                ) {
                    count += 1;
                    queue.offer(new Trivial(newRow, newCol, tm + 1));
                    visited[newRow][newCol] = 2;
                }
            }
        }
        
        if(countFresh != count)
            return -1;
            
        return time;
    }
}