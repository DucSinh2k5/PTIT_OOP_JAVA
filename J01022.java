package model2;

import java.util.Scanner;

public class J01022 {
    static long[] len = new long[93];

    static char solve(int n, long k) {
        if (n == 1) return 'A';
        if (n == 2) return 'B';
        if (k <= len[n-2]) return solve(n-2, k);
        else return solve(n-1, k - len[n-2]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        // độ dài của F(1) = 1, F(2) = 1
        len[1] = 1;
        len[2] = 1;
        for (int i = 3; i <= 92; i++) {
            len[i] = len[i-1] + len[i-2];
        }

        while (t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong(); // k là 1-based
            System.out.println(solve(n, k));
        }
    }
}
