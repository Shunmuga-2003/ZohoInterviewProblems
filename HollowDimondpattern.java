package ZohoProblems;

public class HollowDimondpattern {
    public static void main(String[] args) {
        int n=5;
        printpattern(5);
    }
    public static void printpattern(int n){
        int iniSpace=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
            for(int j=0;j<iniSpace;j++){
                System.out.print(" ");
            }
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
            iniSpace+=2;
            System.out.println();
        }
        iniSpace=8;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=0;j<iniSpace;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            iniSpace-=2;
            System.out.println();
        }
    }
}
