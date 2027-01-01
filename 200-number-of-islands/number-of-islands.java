class Solution {
    public void solve(char[][] grid, int i , int j,boolean[][] visited ){
        int[][] dir = new int[][]{{-1,0},{0,-1},{1,0},{0,1}};
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i,j});
        while(!q.isEmpty()){
            int[] temp = q.poll();
            for(int index=0;index<4;index++){
                int newI = temp[0] + dir[index][0];
                int newJ = temp[1]+ dir[index][1];
                if(newI >=0 && newI < grid.length && newJ >=0 && newJ<grid[0].length && grid[newI][newJ] == '1' && !visited[newI][newJ]){
                    q.offer(new int[]{newI,newJ});
                    visited[newI][newJ]=true;
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count= 0;
        for(int i=0;i<m;i++){
            Arrays.fill(visited[i],false);
        }
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                if(grid[i][j] == '1' && visited[i][j] != true){
                    solve(grid,i,j,visited);
                    count++;
                }
            }
        }
        return count;
    }
}