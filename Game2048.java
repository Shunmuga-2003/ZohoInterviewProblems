package ZohoProblems;

import java.util.*;

public class Game2048 {
    private static final int SIZE = 4;
    private static final int TARGET = 2048;
    private static int[][] board = new int[SIZE][SIZE];
    private static Random rand = new Random();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        addTile();
        addTile();
        printBoard();
        while (true) {
            System.out.print("Move (W/A/S/D): ");
            String move = sc.next().toUpperCase();
            boolean moved = switch (move) {
                case "W" -> moveUp();
                case "A" -> moveLeft();
                case "S" -> moveDown();
                case "D" -> moveRight();
                default -> false;
            };

            if (moved) {
                addTile();
                printBoard();
                if (isWin()) {
                    System.out.println("You reached 2048! Game over (you win).");
                    break;
                }
                if (isGameOver()) {
                    System.out.println("No more moves left. Game over!");
                    break;
                }
            } else {
                System.out.println("Invalid or no move. Try again.");
            }
        }
        sc.close();
    }

    private static void addTile() {
        List<int[]> empty = new ArrayList<>();
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (board[i][j] == 0)
                    empty.add(new int[]{i, j});

        if (!empty.isEmpty()) {
            int[] pos = empty.get(rand.nextInt(empty.size()));
            board[pos[0]][pos[1]] = rand.nextDouble() < 0.9 ? 2 : 4;
        }
    }

    private static void printBoard() {
        System.out.println("\n+----+----+----+----+");
        for (int[] row : board) {
            for (int val : row)
                System.out.printf("|%4s", val == 0 ? "" : val);
            System.out.println("|\n+----+----+----+----+");
        }
    }

    private static boolean moveLeft() {
        boolean moved = false;
        for (int i = 0; i < SIZE; i++) {
            int[] line = board[i];
            int[] merged = mergeLine(moveLine(line));
            if (!Arrays.equals(line, merged)) {
                board[i] = merged;
                moved = true;
            }
        }
        return moved;
    }

    private static boolean moveRight() {
        rotate180();
        boolean moved = moveLeft();
        rotate180();
        return moved;
    }

    private static boolean moveUp() {
        rotateLeft();
        boolean moved = moveLeft();
        rotateRight();
        return moved;
    }

    private static boolean moveDown() {
        rotateRight();
        boolean moved = moveLeft();
        rotateLeft();
        return moved;
    }
    private static int[] moveLine(int[] oldLine) {
        LinkedList<Integer> l = new LinkedList<>();
        for (int i : oldLine)
            if (i != 0)
                l.add(i);
        while (l.size() < SIZE)
            l.add(0);
        return l.stream().mapToInt(i -> i).toArray();
    }
    private static int[] mergeLine(int[] oldLine) {
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < SIZE; i++) {
            if (i < SIZE - 1 && oldLine[i] != 0 && oldLine[i] == oldLine[i + 1]) {
                list.add(oldLine[i] * 2);
                oldLine[i + 1] = 0;
            } else if (oldLine[i] != 0) {
                list.add(oldLine[i]);
            }
        }
        while (list.size() < SIZE)
            list.add(0);
        return list.stream().mapToInt(i -> i).toArray();
    }

    private static void rotateLeft() {
        int[][] temp = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                temp[i][j] = board[j][SIZE - i - 1];
        board = temp;
    }

    private static void rotateRight() {
        int[][] temp = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                temp[i][j] = board[SIZE - j - 1][i];
        board = temp;
    }

    private static void rotate180() {
        rotateLeft();
        rotateLeft();
    }

    private static boolean isWin() {
        for (int[] row : board)
            for (int val : row)
                if (val == TARGET)
                    return true;
        return false;
    }
    private static boolean isGameOver() {
        for (int[] row : board)
            for (int val : row)
                if (val == 0)
                    return false;

        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE - 1; j++)
                if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i])
                    return false;

        return true;
    }
}
