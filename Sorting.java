package Zohoround2;
//TIME COMPLEXITY O(N^2)
//SPACE COMPLEXITY O(1)
import java.util.Arrays;
public class Sorting {
    public static void main(String[] args) {
        int[] arr={9,4,3,2,7,8,5};
        int n=arr.length;
        int[] ans=sortarray(arr,n);
        System.out.println(Arrays.toString(arr));
    }
    public static int[] sortarray(int[] arr,int n){
        for(int i=0;i<n;i=i+2) {
            for (int j = i + 2; j < n; j = j + 2) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for(int i=1;i<n;i=i+2) {
            for (int j = i + 2; j < n; j = j + 2) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }
}

