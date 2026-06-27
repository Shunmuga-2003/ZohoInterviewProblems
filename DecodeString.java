package Zohoround2;
//TIME COMPLEXITY O(N)
//SPACE COMPLEXITY O(N)
import java.util.Stack;
public class DecodeString {
    public static void main(String[] args) {
        String s="3[a2[c]]";
        System.out.println(decode(s));
    }
    public static String decode(String s){
        String temps="";
        int n=s.length();
        Stack<Character> characterStack=new Stack<>();
        Stack<Integer> numstack=new Stack<>();
        StringBuilder res = new StringBuilder();
        for(int i=0;i<n;i++){
            int temp=0;
            if(Character.isDigit(s.charAt(i))) {
                while (Character.isDigit(s.charAt(i))) {
                    temp = temp * 10 + s.charAt(i)- '0';
                    i++;
                }
                i--;
                numstack.push(temp);
            } else if (s.charAt(i)==']') {
                temps = "";
                int num = numstack.pop();
                while (characterStack.peek() != '[') {
                    temps = characterStack.pop() + temps;
                }
                characterStack.pop();
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < num; j++) {
                    sb.append(temps);
                }
                for (int j=0;j<sb.length();j++){
                    characterStack.push(sb.charAt(j));
                }
            }else{
                    characterStack.push(s.charAt(i));
                }
        }
        while (!characterStack.isEmpty()){
            res.append(characterStack.pop());
        }
        return res.reverse().toString();
    }
}
