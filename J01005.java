package model2;

import java.util.*;
public class J01005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int j=0;j<t;j++) {
            int n = sc.nextInt();
            int h = sc.nextInt();

            for (int i = 1; i <= n - 1; i++) {
                double x = h * Math.sqrt((double) i / (double) n);
                System.out.print(String.format("%.6f",x) + " ");
            }
            System.out.println();
        }
    }
}
