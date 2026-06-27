package Zohoround2;
import java.util.*;
import java.util.stream.Collectors;

public class SpiralMatrix {
    public static void main(String[] args) {
       int[][] matrix= {{1,2,3},{4,5,6},{7,8,9}};
       int n=matrix.length;
       int m=matrix[0].length;
        System.out.println(spiral(matrix,n,m).toString());
    }
    public static List<Integer> spiral(int[][] matrix,int n,int m){
        int top=0;
        int left=0;
        int right=m-1;
        int bottom=n-1;
        List<Integer> ans=new ArrayList<>();
        while(top<=bottom && left<=right) {
            for (int i = left; i <= right; i++) {
                ans.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                ans.add(matrix[i][right]);
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    ans.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    ans.add(matrix[i][left]);
                }
                left++;
            }
        }
        Collections.reverse(ans);
        return ans;
    }
}
