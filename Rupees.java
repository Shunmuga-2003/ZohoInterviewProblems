package ZohoProblems;

import java.util.*;

public class Rupees {
    public static void main(String[] args) {
        int rupees=858;
       int[] ans=findnotes(rupees);

    }

    private static int[] findnotes(int rupees) {
        int[] notes={2000,500,200,100,50,20,10,5,1};
        int n=notes.length;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            if(rupees>notes[i]){
                ans[i]=rupees/notes[i];
                rupees=rupees%notes[i];
            }
        }
        //System.out.println(858%500);
        for(int i=0;i<n;i++){
            if(ans[i]!=0){
                System.out.println("The note: "+ notes[i] +":" + ans[i]);
            }
        }
        return ans;

    }

}
