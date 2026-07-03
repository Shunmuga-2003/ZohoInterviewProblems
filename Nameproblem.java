package Zoho;

import java.util.Arrays;

public class Nameproblem {
    public static void main(String[] args) {
        String s1="saeed";
        String s2="ssaaedd";
        int[][] dp=new int[s1.length()][s2.length()];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int n=s1.length();
        int m=s2.length();
        if((nameMatching(n-1,m-1,s1,s2,dp))==s1.length()){
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
    private static int nameMatching(int i, int j, String s1, String s2, int[][] dp) {
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s1.charAt(i)==s2.charAt(j)){
            return dp[i][j]= 1+nameMatching(i-1,j-1,s1,s2,dp);
        }
        return dp[i][j]= Math.max(nameMatching(i - 1, j, s1, s2, dp), nameMatching(i, j - 1, s1, s2, dp));
    }
}
