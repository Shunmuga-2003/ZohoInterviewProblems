package Zohoround2;

public class MaduraiProblem1 {
    public static void main(String[] args) {
        int n = 5;
        solve(n);
    }

    public static void solve(int n) {
        // Top half (including middle)
        for (int i = 0; i <= n / 2; i++) {
            for (int j = 0; j < i; j++) System.out.print(" ");
            for (int j = 1; j <= n - 2 * i; j++) System.out.print(j);
            System.out.println();
        }

        // Bottom half (reverse of top)
        for (int i = n / 2 - 1; i >= 0; i--) {
            for (int j = 0; j < i; j++) System.out.print(" ");
            int end = n - 2 * i;
            for (int j = end; j >= 1; j--) System.out.print(j);
            System.out.println();
        }
    }
}