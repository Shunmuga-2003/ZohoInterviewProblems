package ZohoProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Findchar {
    public static void main(String[] args) {
        char[][] grid={{'a','b','a','b'},{'a','b','e'},{'g','h','i'}};
        String word="abc";
        System.out.println(Arrays.deepToString(findchar(grid,word)));
    }
    public static int[][] findchar(char[][] grid,String word){
        List<int[]> list=new ArrayList<>();
        int n=grid.length;
        int m=grid[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==word.charAt(0) && wordfound(grid,word,i,j)){
                    list.add(new int[]{i,j});
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }
    public static boolean wordfound(char[][] grid,String word,int row,int col){
        int[] delRow={-1,-1,-1,0,1,1,1,0};
        int[] delCol={-1,0,1,1,1,0,-1,-1};
        int len=word.length();
        int n=grid.length;
        int m=grid[0].length;
        int k=0;
        for(int i=0;i<8;i++){
            int nrow=row+delRow[i];
            int ncol=col+delCol[i];
            for( k=1;k<len;k++){
                if(nrow>=n || nrow<0 || ncol>=m || ncol<0){
                    break;
                }
                if(word.charAt(k)!=grid[nrow][ncol]){
                    break;
                }
                nrow+=delRow[i];
                ncol+=delCol[i];
            }
            if(k==len) return true;
        }
        return false;
    }
}
