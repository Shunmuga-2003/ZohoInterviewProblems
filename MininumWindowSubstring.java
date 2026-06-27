package Zohoround2;

import java.util.HashMap;

public class MininumWindowSubstring {
    public static void main(String[] args) {
      String  s = "timetopractice", p = "toc";
        System.out.println(minimumWindow(s,p));
    }
    public static String minimumWindow(String s,String p){
        if(p.length()>s.length()){
            return " ";
        }
        int maxlen=Integer.MAX_VALUE;
        int left=0;
        int right=0;
        int start=-1;
        HashMap<Character,Integer> pmap=new HashMap<>();
        for(int i=0;i<p.length();i++){
            char c=p.charAt(i);
            pmap.put(c,pmap.getOrDefault(c,0)+1);
        }
        int psize=pmap.size();
        int have=0;
        int n=s.length();
        HashMap<Character,Integer> window= new HashMap<Character, Integer>();
        while(right<n){
            char c=s.charAt(right);
            window.put(c,window.getOrDefault(c,0)+1);
            if(pmap.containsKey(c)){
                if(pmap.get(c).equals(window.get(c))){
                    have++;
                }
            }
            while(have==pmap.size()){
                if(right-left+1<maxlen){
                    maxlen=right-left+1;
                    start=left;
                }
                char ch=s.charAt(left);
                window.put(ch,window.get(ch)-1);
                if(pmap.containsKey(ch) && window.get(ch)<pmap.get(ch)){
                    have--;
                }
                left++;
            }
            right++;
        }
        return (maxlen==Integer.MAX_VALUE)?"":s.substring(start,start+maxlen);
    }

}
