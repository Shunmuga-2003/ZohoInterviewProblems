package Zohoround2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
public class GroupAnagrams {
    public static void main(String[] args) {
        String[] strs={"eat","tea","tan","ate","nat","bat"};
        List<List<Integer>> list=new ArrayList<>();
        list.add(new ArrayList<>(Arrays.asList(1,2,3)));
        list.add(new ArrayList<>(Arrays.asList(2,3,4)));
        Integer[][] array = list.stream()
                .map(l -> l.toArray(Integer[]::new))
                .toArray(Integer[][]::new);
        List<List<String>> ans1=groupanagrams(strs);
        System.out.println(Arrays.deepToString(ans1.stream().map(inner-> inner.toArray(String[]::new)).toArray(String[][]::new)));
    }
    private static List<List<String>> groupanagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();
        HashMap<String,List<String>> mapstring=new HashMap<>();
        for(String s:strs){
            char[] st=s.toCharArray();
            Arrays.sort(st);
            String s1=new String(st);
            mapstring.computeIfAbsent(s1,k->new ArrayList<>()).add(s);
        }
        return new ArrayList<>(mapstring.values());
    }
}