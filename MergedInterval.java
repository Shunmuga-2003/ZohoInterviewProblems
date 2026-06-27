package Zohoround2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergedInterval {
    public static void main(String[] args) {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        System.out.println(Arrays.deepToString(mergeintervals(intervals)));
    }
    public static int[][] mergeintervals(int[][] intefvals){
        Arrays.sort(intefvals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> temp=new ArrayList<>();
        for(int[] it:intefvals){
            if(temp.isEmpty() || temp.get(temp.size()-1)[1]<it[0]){
                temp.add(it);
            }
            else{
                temp.get(temp.size()-1)[1]=Math.max(temp.get(temp.size()-1)[1],it[1]);
            }
        }
        return  temp.toArray(new int[temp.size()][]);
    }
}
