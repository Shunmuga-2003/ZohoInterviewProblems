package Zohoround2;

public class RemoveAllOccurances {
    public static void main(String[] args) {
       String s = "daabcbaabcbc", part = "abc";
        System.out.println(removeoccurances(s,part));
    }
    public static String removeoccurances(String s,String part){
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            sb.append(c);
            if(sb.length()>part.length()){
                if(sb.substring(sb.length()-part.length()).equals(part)){
                    sb.delete(sb.length()-part.length(),sb.length());
                }
            }
        }
        return new String(sb);
    }
}
