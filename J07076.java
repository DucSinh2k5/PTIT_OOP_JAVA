package model2;

import java.io.File;
import java.util.*;

public class J07076 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MATRIX.in"));
        int t = sc.nextInt();
        while(t-->0) {

            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            int[][] a = new int[n][m];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    a[i][j] = sc.nextInt();
                }
            }


            Integer[] col = new Integer[n];
            for (int i = 0; i < n; i++) {
                col[i] = a[i][k - 1];
            }

            Arrays.sort(col);

            for (int i = 0; i < n; i++) {
                a[i][k - 1] = col[i];
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.print(a[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
