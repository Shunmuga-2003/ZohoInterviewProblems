package Zoho;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class maxfrequency {
    public static void main(String[] args) {
        int[] arr = {6, 4, 7, 13, 4, 6, 4, 4, 13, 4, 6};
        int n = arr.length;
        System.out.println(Arrays.toString(maxFrequency(arr,n)));
    }
    public static int[] maxFrequency(int[] arr,int n){
        Map<Integer,Integer> map=new HashMap<>();
        for(int m:arr){
            map.put(m,map.getOrDefault(m,0)+1);
        }
        Integer[] boxed=Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Arrays.sort(boxed,(a,b)->{
            int freqA=map.get(a);
            int freqB=map.get(b);
            if(freqA==freqB){
                return Integer.compare(a,b);
            }
            return Integer.compare(freqB,freqA);
        });
       return Arrays.stream(boxed).mapToInt(Integer::intValue).toArray();
    }
}