package ZohoProblems;

public class Pattern2 {
    public static void main(String[] args) {
        int n=5;
        pattern2(n);
    }
    public static void pattern2(int n){
        for(int i=1;i<=n;i++){
            int temp=i;
            for(int j=1;j<=i;j++){
                System.out.print(temp+ " ");
                temp+=n-j;
            }
            System.out.println();
        }
    }
}


/*
1
2 6
3 7 10
4 8 11 13
5 9 12 14 15
 */
