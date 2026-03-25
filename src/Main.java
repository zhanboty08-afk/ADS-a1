import java.util.Scanner;

public class Main {

    // 1) Sum of squares: 1^2 + 2^2 + ... + n^2
    // Time Complexity: O(n) – one recursive call per n
    public static int sumOfSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumOfSquares(n - 1);
    }

    // 2) Sum of first n elements of an array
    // Time Complexity: O(n) – processes each element once
    public static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // 3) Sum of powers: b^0 + b^1 + ... + b^n
    // Time Complexity: O(n) – one recursive call per power
    public static int sumPowers(int b, int n) {
        if (n == 0) return 1;
        return power(b, n) + sumPowers(b, n - 1);
    }

    // helper for power
    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }

    // 4) Print sequence in reverse (no arrays, no loops)
    // Time Complexity: O(n) – one call per element
    public static void reversePrint(int n, Scanner sc) {
        if (n == 0) return;
        int x = sc.nextInt();
        reversePrint(n - 1, sc);
        System.out.print(x + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Task 1
        int n1 = sc.nextInt();
        System.out.println(sumOfSquares(n1));

        // Task 2
        int n2 = sc.nextInt();
        int[] arr = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(sumArray(arr, n2));

        // Task 3
        int b = sc.nextInt();
        int n3 = sc.nextInt();
        System.out.println(sumPowers(b, n3));

        // Task 4
        int n4 = sc.nextInt();
        reversePrint(n4, sc);

        sc.close();
    }
}
