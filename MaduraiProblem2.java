package Zohoround2;

import java.util.Arrays;

public class MaduraiProblem2 {
    public static void main(String[] args) {
        int[] arr={-12,11,-13,-5,6,-7,5,-3,-6};
        System.out.println(Arrays.toString(solveOddEven(arr)));
    }
    public static int[] solveOddEven(int[] arr){
        int left=0;
        for(int right=0;right<arr.length;right++){
            if(arr[right]<0){
                int temp=arr[right];
                arr[right]=arr[left];
                arr[left]=temp;
                left++;
            }
        }
        return arr;
    }
}
