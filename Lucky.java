package Zoho;

public class Lucky {
    public static void main(String[] args) {
        int[] arr={2,2,3,4};
        int n=arr.length;
        System.out.println(luckyNumber(arr,n));
    }
    public static int luckyNumber(int[] arr,int n){
        int max=-1;
        int prev=arr[0];
        int count=1;
        for(int i=1;i<n;i++){
            if(arr[i]==prev){
                count++;
                prev=arr[i];
            }
            else{
                if(count==arr[i-1]){
                    max=Math.max(arr[i-1],max);
                    break;
                }
                count=1;
            }
        }
        return max;
    }
}
