package Zohoround2;

import java.util.Arrays;

public class SortColors {
    public static void main(String[] args) {
        int[]  nums= {2,0,2,1,1,0};
        int n=nums.length;
        System.out.println(Arrays.toString(dutchNationalFlag(nums,n)));
    }
    public static int[] dutchNationalFlag(int[] nums,int n){
        int l=0;
        int r=n-1;
        int m=0;

        while(m<=r){
            if(nums[m]==0){
                int temp=nums[l];
                nums[l]=nums[m];
                nums[m]=temp;
                l++;
                m++;
            } else if (nums[m]==1) {
                m++;
            }
            else{
                int temp=nums[m];
                nums[m]=nums[r];
                nums[r]=temp;
                r--;
            }
        }
        return nums;
    }
}
