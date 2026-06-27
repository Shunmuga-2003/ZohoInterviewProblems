package Zohoround2;

import java.util.*;

public class WordPattern {
    public static void main(String[] args) {
        String s="abba";
        String t="dog ca cat dog";
        List<Integer> list=new ArrayList<>(Arrays.asList(1,1,2,3,5));
        System.out.println(wordPattern(s,t));
        Collections.rotate(list,2);
        System.out.println(list);
    }
    public static boolean wordPattern(String s,String t){
        String[] arr=t.split(" ");
        HashMap<Character,String> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i)) && !(map.get(s.charAt(i)).equals(arr[i]))){
                return false;
            }
            else{
                map.put(s.charAt(i),arr[i]);
            }
        }
        return true;
    }
}
