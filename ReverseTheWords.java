package Zohoround2;

import java.util.Arrays;

public class ReverseTheWords {
    public static void main(String[] args) {
        String s="the sky is blue";
        String ans=reverseString(s);
        System.out.println(ans);
    }
    public static String reverseString(String s){
        if(s.length()==0) return s;
        String[] stringarray=s.trim().split("\\s+");
        int l=0;
        int r= stringarray.length-1;
            while(l<r){
            String temp=stringarray[l];
            stringarray[l]=stringarray[r];
            stringarray[r]=temp;
            l++;
            r--;
        }
        String ans=String.join(" ",stringarray);
            return ans;
    }
}
