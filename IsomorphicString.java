package Zohoround2;

import java.util.HashMap;

public class IsomorphicString {
    public static void main(String[] args) {
        String s="egg";
        String t="adj";
        System.out.println(isomorphic(s,t));
    }

    private static boolean isomorphic(String s, String t) {
        if(s.length()!=t.length()) {
            return false;
        }
        HashMap<Character,Character> st=new HashMap<>();
        HashMap<Character,Character> ts=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(st.containsKey(s.charAt(i))){
                if(st.get(s.charAt(i))!=t.charAt(i)){
                    return false;
                }
            }
            else{
                if(ts.containsKey(t.charAt(i))){
                    return false;
                }
                st.put(s.charAt(i),t.charAt(i));
                ts.put(t.charAt(i),s.charAt(i));
            }
        }
        return true;
    }
}
