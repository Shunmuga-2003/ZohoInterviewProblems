package ZohoProblems;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n=scanner.nextInt();

        int count=0;
        while(count<5){
            int reverse=Reverse(n);
            int sum=n+reverse;
            System.out.println(n+"+"+reverse+"="+sum);
            if(ispalindrome(sum)){
                break;
            }
            n=sum;
            count++;
        }
    }
    public static int Reverse(int n){
        int rev=0;
        while (n>0){
            rev=rev*10+n%10;
            n=n/10;
        }
        return rev;
    }
    public static boolean ispalindrome(int n){
        if(n==Reverse(n)) return true;
        return false;
    }
}
