package model2;

import java.util.*;

public class J03031 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String s = sc.nextLine();
            int k = Integer.parseInt(sc.nextLine());


            boolean[] seen = new boolean[26];
            int distinct = 0;
            for (int i = 0; i < s.length(); i++) {
                int idx = s.charAt(i) - 'a';
                if (!seen[idx]) {
                    seen[idx] = true;
                    distinct++;
                }
            }

            int missing = 26 - distinct;
            if (s.length() < 26) {
                System.out.println("NO");
            } else if (missing <= k) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
