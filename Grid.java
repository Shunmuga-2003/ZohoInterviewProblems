package Zoho;

public class Grid {
    static int minSteps = Integer.MAX_VALUE;
    public static void main(String[] args) {
        int[][] grid={{0,0,0},{1,1,0},{0,0,0}};
        int n=grid.length;
        int m=grid[0].length;
        boolean[][] visited=new boolean[n][m];
        gridsum(grid,n-1,m-1,visited,n,m,0);
        System.out.println(minSteps);
    }

    private static void gridsum(int[][] grid, int row, int col,boolean[][] visited,int n,int m,int count) {
        int[] delrow={-1,0,1,0};
        int[] delcol={0,1,0,-1};
        visited[row][col]=true;
        if(row==0 && col==0){
            minSteps=Math.min(minSteps,count);
            return;
        }
        for(int i=0;i<4;i++){
            int nrow=row+delrow[i];
            int ncol=col+delcol[i];

            if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && !visited[nrow][ncol] && grid[nrow][ncol]!=1) {

                gridsum(grid, nrow, ncol, visited, n, m, count + 1);
            }
        }
        visited[row][col]=false;
       return ;
    }
}
