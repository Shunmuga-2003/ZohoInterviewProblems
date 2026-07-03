package Zoho;
import java.util.ArrayList;
import java.util.List;
public class RestoreIpAddress {
    public static void main(String[] args) {
        String s="25525511135";
        System.out.println(restoreIpAddresses(s));
    }
    public static List<String> restoreIpAddresses(String s) {
        List<String> ans=new ArrayList<>();
        int n=s.length();
        backtrack(0,n,s,ans,new ArrayList<>());
        return ans;
    }
    public static void backtrack(int index,int n,String s,List<String> ans,List<String> temp){
        if(temp.size()==4 && index==n){
            ans.add(String.join(".",temp));
            return;
        }
        if(temp.size()==4 && index!=n){
            return;
        }
        for(int i=1;i<=3;i++){
            if(index+i>n) break;
            String part=s.substring(index,index+i);
            if(isValid(part)){
                temp.add(part);
                backtrack(index+i,n,s,ans,temp);
                temp.remove(temp.size()-1);
            }
        }
    }
    public static boolean isValid(String s){
        if(s.length()>1 && s.charAt(0)=='0') return false;
        int val=Integer.parseInt(s);
        return val>=0 && val<=255;
    }
}
