package ZohoProblems;

public class  Pattern {
    public static void main(String[] args) {
        String s="shunmug";
        int n=s.length();
        int mid=s.length()/2;

        for(int i=0;i<mid;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.print(s.charAt(i));
            for(int j=0;j<n-2*i-2;j++){
                System.out.print(" ");
            }
            System.out.println(s.charAt(n-i-1));
        }
        for (int i=0;i<1;i++){
            for (int j=0;j<mid;j++){
                System.out.print(" ");
            }
            System.out.println(s.charAt(mid));
        }
        for(int i=mid-1;i>=0;i--){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.print(s.charAt(i));
            for(int j=0;j<n-2*i-2;j++){
                System.out.print(" ");
            }
            System.out.println(s.charAt(n-i-1));
        }
    }
}
