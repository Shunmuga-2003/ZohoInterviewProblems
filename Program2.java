package Zoho;

import java.util.LinkedList;
import java.util.Queue;

public class Program2 {
    public static void main(String[] args) {
        int[][] grid={{0,0,0},{1,1,0},{0,0,0}};
        int n=grid.length;
        int m=grid[0].length;
        System.out.println(bfs(grid,n,m));
    }
    public static int bfs(int[][] grid,int n,int m){
        int[] delrow={-1,0,1,0};
        int[] delcol={0,1,0,-1};
        Queue<Pair> queue=new LinkedList<>();
        boolean[][] visited=new boolean[n][m];
        queue.add(new Pair(0,0,0));
        while(!queue.isEmpty()){
            Pair temp=queue.poll();
            int row= temp.row;
            int col= temp.col;
            int dist= temp.distance;

            if(row==n-1 && col==m-1) return dist;
            for(int i=0;i<4;i++){
                int nrow=row+delrow[i];
                int ncol=col+delcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && !visited[nrow][ncol] && grid[nrow][ncol]!=1){
                    visited[nrow][ncol]=true;
                    queue.add(new Pair(nrow,ncol,dist+1));
                }
            }
        }

        return -1;
        }
}
class Pair{
    int row;
    int col;
    int distance;

    public Pair(int row, int col, int distance) {
        this.row = row;
        this.col = col;
        this.distance = distance;
    }
}
