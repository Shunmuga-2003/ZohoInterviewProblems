package ZohoProblems;

class Test {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6};
        int i = 0;
        try {
            arr[i++] /= arr[++i]; // arr[0] / arr[2] → 2/6
        } catch (ArithmeticException e) {
            arr[0] = -1;
        } finally {
            arr[i] = ++arr[0];
        }
        for (int x : arr) System.out.print(x + " ");
    }
}
