package ZohoProblems;
import java.util.HashMap;
import java.util.*;
import static java.util.Collections.*;
public class DiagonalSort {
    public static void main(String[] args) {
        int[][] matrix = {{3, 3, 1, 1}, {2, 2, 1, 2}, {1, 1, 1, 2}};
        int n = matrix.length;
        int m = matrix[0].length;
        System.out.println(Arrays.deepToString(diagonalmatrix(matrix, n, m)));
    }
    public static int[][] diagonalmatrix(int[][] matrix, int n, int m) {
        HashMap<Integer, List<Integer>> mat = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int val = i - j;
                mat.computeIfAbsent(val, k ->  new ArrayList<>()).add(matrix[i][j]);
            }
        }
        for (List<Integer> list : mat.values()) {
            list.sort(reverseOrder());
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int val = i - j;
                matrix[i][j] = mat.get(val).remove(mat.get(val).size() - 1);
            }
        }
        return matrix;
    }
}
