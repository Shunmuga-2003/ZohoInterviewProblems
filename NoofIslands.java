package ZohoProblems;


public class NoofIslands {
    public static void main(String[] args) {
        char[][] grid = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };

        int n = grid.length;
        int m = grid[0].length;
        System.out.println(findislands(grid, n, m));
    }

    public static int findislands(char[][] grid, int n, int m) {
        boolean[][] visited = new boolean[n][m];
        int count = 0;
        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, 1, 0, -1};
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!visited[i][j] && grid[i][j] == '1') {
                    dfs(i, j, grid, visited, delrow, delcol, n, m);
                    count++;
                }
            }
        }
        return count;
    }

    public static void dfs(int row, int col, char[][] grid, boolean[][] visited, int[] delrow, int[] delcol, int n, int m) {
        visited[row][col] = true;
        for (int i = 0; i < 4; i++) {
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];
            if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && !visited[nrow][ncol] && grid[nrow][ncol] == '1') {
                dfs(nrow, ncol, grid, visited, delrow, delcol, n, m);
            }
        }
        return;
    }
}
