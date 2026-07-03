package Zoho;

public class Lockproblem {
    public static void main(String[] args) {
        int[] current = {1, 2, 3,4};
        int[] target = {4, 5, 6,7};
        System.out.println(circularLock(current, target));
    }

    private static int circularLock(int[] current, int[] target) {
        if (current.length != target.length) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < current.length; i++) {
            sum += Math.min(Math.min(current[i], target[i]), Math.abs(current[i] - target[i]));
        }
        return sum;
    }
}
