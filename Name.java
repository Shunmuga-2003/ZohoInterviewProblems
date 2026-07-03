package Zoho;

public class Name {
    public static void main(String[] args) {
        String s1="saeed";
        String s2="ssaaedd";
        System.out.println(issame(s1,s2));
    }
    public static boolean issame(String s1,String s2){
        int n=s1.length();
        int m=s2.length();
        int i=0;
        int j=0;
        while(j<m){
            if(s1.charAt(i)==s2.charAt(j)){
                i++;
                j++;
            }
            else {
                j++;
            }
            if(j==m-1 && i!=n-1 ) {
                return false;
            }
        }
        return true;
    }
}
