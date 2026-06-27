package Zohoround2;

import java.util.Arrays;

public class SpiralReverse {
    public static void main(String[] args) {
        int n=3;
        int num=n*n;
        int[][] nums=new int[n][n];
        spiralReverse(nums,num,n);
    }
    public static void spiralReverse(int[][] nums,int num,int n){
        int top=0;
        int left=0;
        int right=n-1;
        int bottom=n-1;
        while(left<=right && top<=bottom){
            for(int i=right;i>=left;i--){
                nums[top][i]=num--;
            }
            top++;
            for(int i=top;i<=bottom;i++){
                nums[i][left]=num--;
            }
            left++;
            for(int i=left;i<=right;i++){
                nums[bottom][i]=num--;
            }
            bottom--;
            for(int i=bottom;i>=top;i--){
                nums[i][right]=num--;
            }
            right--;
        }

        System.out.println( Arrays.deepToString(nums));
    }
}
