package Zohoround2;

import java.util.Arrays;

public class ProductOfArrayitself {
    public static void main(String[] args) {
        int[] nums={1,2,3,4};
        System.out.println(Arrays.toString(product(nums)));
    }

    private static int[] product(int[] nums) {
        int n= nums.length;
        int prefix=1;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=prefix;
            prefix=prefix*nums[i];
        }
        int suffix=1;
        for(int i=n-1;i>=0;i--){
            ans[i]*=suffix;
            suffix*=nums[i];
        }
        return ans;
    }
}
