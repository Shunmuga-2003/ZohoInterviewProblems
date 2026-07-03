package ZohoProblems;

import java.util.ArrayList;
import java.util.List;

public class ZohoTenkasiProblem1{
   static int[] delRow={-1,0,1,0};
   static int[] delCol={0,1,0,-1};
    public static void main(String[] args) {
        char[][] arr={{'A','Z','T','E','C'},{'O','Z','O','N','E'},{'H','O','M','E','S'},{'S','O','L','I','D'}};
        String s="ZOHO";
      List<Pair> temp=  zohoSearch(arr,s);
      for(Pair it:temp){
          System.out.println("["+it.row+","+it.col+"]");
      }
}
public static List<Pair> zohoSearch(char[][] arr,String s){
        int n=arr.length;
        int m=arr[0].length;
        int sLen=s.length();
        int index=0;
        boolean[][] visited=new boolean[n][m];
        List<Pair> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j]==s.charAt(index)){
                    if(backtracking(arr,i,j,s,sLen,0,visited,ans)){
                        return ans;
                    }
                }
            }
        }
        return new ArrayList<>();
    }
    public static boolean backtracking(char[][] arr,int row,int col,String target,int len,int index,boolean[][] visited,List<Pair> list){
        if(index==len-1){
            list.add(new Pair(row+1,col+1));
            visited[row][col]=true;
            return true;
        }
        visited[row][col]=true;
        list.add(new Pair(row+1,col+1));
        for(int i=0;i<4;i++){
            int nRow=row+delRow[i];
            int nCol=col+delCol[i];
            if(nRow>=0 && nRow<arr.length && nCol>=0 && nCol<arr.length && !visited[nRow][nCol] && arr[nRow][nCol]==target.charAt(index+1)){
                if(backtracking(arr,nRow,nCol,target,len,index+1,visited,list)) return true;

            }
        }
        list.remove(list.size()-1);
        visited[row][col]=false;
        return false;
    }
}
class Pair{
    int row;
    int col;
    public Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
