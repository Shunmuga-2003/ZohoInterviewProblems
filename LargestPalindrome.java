package Zohoround2;
 class LargestPalindrome {
    public static void main(String[] args) {
        String s="444947137";
        System.out.println(largePalindrome(s));
    }
    public static String largePalindrome(String s){
        int n=s.length();
        int max=Integer.MIN_VALUE;
        StringBuilder prefix=new StringBuilder();
        StringBuilder suffix=new StringBuilder();
        int[] freqArray=new int[10];
        for(char c:s.toCharArray()){
            freqArray[c-'0']++;
        }
        for(int i= freqArray.length-1;i>=0;i--) {
            if (freqArray[i] % 2 == 0) {
                for (int j = 0; j < freqArray[i] / 2; j++) {
                    prefix.append(i);
                    suffix.insert(0, i);
                }
            } else {
                max = Math.max(max, i);
            }
        }
        String ans="";
        ans+=prefix.toString();
        ans+=String.valueOf(max);
        ans+=suffix.toString();
        return ans;
    }
}
