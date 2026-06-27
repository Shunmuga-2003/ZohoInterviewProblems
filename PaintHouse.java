package Zohoround2;

public class PaintHouse {
    public static int minCost(int[][] costs) {
        int n = costs.length;
        Integer[][] dp = new Integer[n][4];
        return memoization(n - 1, 3, costs, dp);
    }
    public static int memoization(int row, int lastIndex, int[][] costs, Integer[][] dp) {
        if (row == 0) {
            int min =(int)1e9;
            for (int i = 0; i < 3; i++) {
                if (i != lastIndex) {
                    min = Math.min(min, costs[0][i]);
                }
            }
            return min;
        }
        if (dp[row][lastIndex] != null) return dp[row][lastIndex];
        int min = (int) 1e9;
        for (int i = 0; i < 3; i++) {
            if (i != lastIndex) {
                int paintCurrentHouse = costs[row][i] + memoization(row - 1, i, costs, dp);
                min = Math.min(min, paintCurrentHouse);
            }
        }
        return dp[row][lastIndex] = min;
    }
    public static void main(String[] args) {
        int[][] costs = {{17, 2, 17}, {16, 16, 5}, {14, 3, 19}};
        int result = minCost(costs);
        System.out.println(result);
    }
}