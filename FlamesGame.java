package ZohoProblems;

import java.util.*;

public class FlamesGame {

    public static String getFlamesResult(String name1, String name2) {
        name1 = name1.toLowerCase().replaceAll("\\s", "");
        name2 = name2.toLowerCase().replaceAll("\\s", "");

        // Step 1: Remove common characters
        ArrayList<Character> list1 = new ArrayList<>();
        ArrayList<Character> list2 = new ArrayList<>();

        for (char ch : name1.toCharArray())
            list1.add(ch);
        for (char ch : name2.toCharArray())
            list2.add(ch);

        Iterator<Character> it = list1.iterator();
        while (it.hasNext()) {
            char ch = it.next();
            if (list2.contains(ch)) {
                list2.remove((Character) ch);
                it.remove();
            }
        }

        int count = list1.size() + list2.size();

        // Step 2: FLAMES elimination
        String flames = "FLAMES";
        StringBuilder sb = new StringBuilder(flames);

        int index = 0;
        while (sb.length() > 1) {
            index = (index + count - 1) % sb.length();
            sb.deleteCharAt(index);
        }

        // Step 3: Get result meaning
        char result = sb.charAt(0);
        switch (result) {
            case 'F': return "Friends";
            case 'L': return "Love";
            case 'A': return "Affection";
            case 'M': return "Marriage";
            case 'E': return "Enemy";
            case 'S': return "Siblings";
            default: return "Unknown";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter second name: ");
        String name2 = sc.nextLine();

        String result = getFlamesResult(name1, name2);
        System.out.println("FLAMES result: " + result);
    }
}
