package ZohoProblems;

public class ReversetheString {
    public static void main(String[] args) {
        String s= "Hello, World!";;
        String reverse=reverseString(s);
        System.out.println(reverse);

    }
    public static String reverseString(String s){
        char[] arr=s.toCharArray();
        int l=0;
        int r=arr.length-1;
        while (l<r){
            if(!Character.isLetterOrDigit(arr[l])){
                l++;
            }
            if(!Character.isLetterOrDigit(arr[r])){
                r--;
            }
            else {
                char temp=arr[l];
                arr[l]=arr[r];
                arr[r]=temp;
                l++;
                r--;

            }

        }
return new String(arr);
    }
}
