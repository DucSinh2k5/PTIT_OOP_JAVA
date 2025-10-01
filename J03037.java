package model2;

import java.util.*;

public class J03037 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int n = s.length();
        int[][] pos = new int[26][2];
        int[] count = new int[26];

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'A';
            pos[c][count[c]++] = i;
        }

        int ans = 0;
        for (int i = 0; i < 26; i++) {
            for (int j = i + 1; j < 26; j++) {
                int a1 = pos[i][0], a2 = pos[i][1];
                int b1 = pos[j][0], b2 = pos[j][1];

                boolean in1 = (a1 < b1 && b1 < a2);
                boolean in2 = (a1 < b2 && b2 < a2);
                if (in1 ^ in2) ans++;
            }
        }

        System.out.println(ans);
    }
}
