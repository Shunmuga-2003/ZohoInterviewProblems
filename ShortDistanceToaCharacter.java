package Zohoround2;

import java.util.Arrays;

public class ShortDistanceToaCharacter {
    public static void main(String[] args) {
        String s="loveleetcode";
        char c='e';
        System.out.println(Arrays.toString(distanceChar(s,c)));
    }
    public static int[] distanceChar(String s,char c){
        int[] distance=new int[s.length()];
        int prev=Integer.MIN_VALUE/2;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c){
                prev=i;
            }
            distance[i]=i-prev;
        }
        prev=Integer.MAX_VALUE;
        for(int i=s.length()-1;i>=0;i--) {
            if (s.charAt(i) == c) {
                prev = i;
            }
            distance[i]=Math.min(distance[i],prev-i);
        }
        return distance;
    }
}
