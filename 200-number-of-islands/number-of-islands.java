class Solution {
    public void solve(char[][] grid,int[][] visited,int i,int j ){
        Queue<int[]> q = new LinkedList<>();
        int[] temp = new int[]{i,j};
        q.offer(temp);
        int[][] dir = {
            {1,0},{0,1},{-1,0},{0,-1}
        };
        while(!q.isEmpty()){
            int[] location = q.poll();
            
            for(int k =0;k<4;k++){
                int newI = location[0]+dir[k][0];
                int newJ = location[1]+ dir[k][1];
               
                if(newI>=0 && newI < grid.length && newJ>=0 && newJ<grid[0].length && grid[newI][newJ] == '1' && visited[newI][newJ] == 0){
                    visited[newI][newJ] = 1;
                    q.offer(new int[]{newI,newJ});
                    
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int island =0;
        int[][] visited = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                visited[i][j] = 0;
            }
        }
        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if( grid[i][j] == '1' && visited[i][j] == 0){
                    solve(grid,visited,i,j);
                    System.out.println("island is " + i +" " + j);
                    island++;
                }
            }
        }
        return island;
    }
}