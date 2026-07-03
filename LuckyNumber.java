package Zoho;

import java.util.HashMap;
import java.util.Map;
public class LuckyNumber {
    public static void main(String[] args) {
        int[] arr={5,5,5,5,5,1,1,2,2};
        int i=0;
        int max=Integer.MIN_VALUE;
        int count=0;
        while(i+1< arr.length-1){
            if(arr[i]==arr[i+1]){
                count++;
            }
            else{
                if(count==arr[i-1]){
                    max=Math.max(arr[i],max);
                    count=1;
                }
            }
        }
        System.out.println(max);
        //System.out.println(luckyNumber(arr));
    }
    public static int luckyNumber(int[] arr){
        int ans=-1;
        int n=arr.length;
        Map<Integer,Integer> mapCount=new HashMap<>();
        for(int num:arr){
            mapCount.put(num,mapCount.getOrDefault(num,0)+1);
        }
        for(int nums: mapCount.keySet()){
            int val= mapCount.get(nums);
            if(val==nums){
                ans=Math.max(ans,nums);
            }
        }
        return ans;
    }
}
