package Zohoround2;

//Tc O(N)
//SC O(1);
import java.util.Arrays;

public class NextPermutation {
    public static void main(String[] args) {
        int[] nums={1,2,3};
        permutation(nums);
        System.out.println(Arrays.toString(nums));
    }
    public static void permutation(int[] nums){
        int n=nums.length;
        int ind1=-1;
        int ind2=-1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                ind1=i;
                break;
            }
        }
        if(ind1==-1){
            reverse(nums,0);
        }
        for(int i=n-1;i>=0;i--){
            if(nums[i]>nums[ind1]){
                ind2=i;
                break;
            }
        }
        swap(nums,ind1,ind2);
        reverse(nums,ind1+1);

    }
    public static void reverse(int[] nums,int start){
        int j= nums.length-1;
        int i=start;
        while (i<j){
            swap(nums,i,j);
            i++;
            j--;
        }
    }
    public  static void swap(int[] nums,int i,int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}
