package Zohoround2;

import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public static void main(String[] args) {
        int[] nums={1,2,3};
        List<List<Integer>> ans=new ArrayList<>();
        boolean[] visited=new boolean[nums.length];
        backtrack(ans,new ArrayList<>(),visited,nums);
        System.out.println(ans.toString());
    }
    public  static void backtrack(List<List<Integer>> ans,List<Integer> temp,boolean[] visited,int[] nums){
        if(temp.size()== nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!visited[i]){
                visited[i]=true;
                temp.add(nums[i]);
                backtrack(ans,temp,visited,nums);
                temp.remove(temp.size()-1);
                visited[i]=false;
            }
        }
    }
}
