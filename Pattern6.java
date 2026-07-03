package ZohoProblems;

public class Pattern6 {
    public static void main(String[] args) {
        int n=5;
        pattern6(n);
    }
    public static  void pattern6(int n){
        int inspaces=8;
        for(int i=1;i<=2*n-1;i++){
            int stars=i;

            if(i>n) {
                stars = (2 * n - i);
            }
            for(int j=0;j<stars;j++){
                System.out.print("*");
            }
            for(int j=1;j<=inspaces;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=stars;j++){
                System.out.print("*");
            }
            System.out.println();
            if(i<n){
                inspaces-=2;
            }
            else inspaces+=2;

        }
    }
}
