package Zoho;

import java.util.*;

public class WordZohoSearch {
    public static int[] delRow = {-1, 0, 1, 0};
    public static int[] delCol = {0, 1, 0, -1};

    public static void main(String[] args) {
        char[][] charArray = {
                {'A', 'Z', 'T', 'E', 'C'},
                {'O', 'Z', 'O', 'N', 'E'},
                {'H', 'O', 'M', 'E', 'S'},
                {'S', 'O', 'L', 'I', 'D'}
        };
        String s = "ZOHO";
        List<List<Integer>> result = findShortestPath(charArray, s);
        if (result != null) {
            // print 1-indexed as per question
            List<List<Integer>> oneIndexed = new ArrayList<>();
            for (List<Integer> coord : result) {
                oneIndexed.add(List.of(coord.get(0) + 1, coord.get(1) + 1));
            }
            System.out.println(oneIndexed);
        } else {
            System.out.println("Not found");
        }
    }

    public static List<List<Integer>> findShortestPath(char[][] arr, String s) {
        int n = arr.length;
        int m = arr[0].length;

        // BFS
        // Queue holds: [row, col, index in string, path so far]
        Queue<int[]> queue = new LinkedList<>();
        Map<String, List<List<Integer>>> pathMap = new HashMap<>();

        // Find all starting positions of s.charAt(0)
        // top-most first — row by row scan
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == s.charAt(0)) {
                    queue.offer(new int[]{i, j, 1}); // index=1 means next char to match
                    List<List<Integer>> initPath = new ArrayList<>();
                    initPath.add(List.of(i, j));
                    pathMap.put(i + "," + j + ",1", initPath);
                }
            }
        }

        List<List<Integer>> shortestPath = null;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int row = curr[0], col = curr[1], index = curr[2];
            List<List<Integer>> currPath = pathMap.get(row + "," + col + "," + index);

            // Base case — full word matched
            if (index == s.length()) {
                if (shortestPath == null || currPath.size() < shortestPath.size()) {
                    shortestPath = currPath;
                }
                continue;
            }

            // Explore 4 directions
            for (int i = 0; i < 4; i++) {
                int nRow = row + delRow[i];
                int nCol = col + delCol[i];

                if (nRow >= 0 && nRow < n
                        && nCol >= 0 && nCol < m
                        && arr[nRow][nCol] == s.charAt(index)) {

                    // Check not already in current path
                    List<Integer> next = List.of(nRow, nCol);
                    if (!currPath.contains(next)) {
                        List<List<Integer>> newPath = new ArrayList<>(currPath);
                        newPath.add(next);
                        String key = nRow + "," + nCol + "," + (index + 1);
                        if (!pathMap.containsKey(key)) {
                            pathMap.put(key, newPath);
                            queue.offer(new int[]{nRow, nCol, index + 1});
                        }
                    }
                }
            }
        }

        return shortestPath;
    }
}