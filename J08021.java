package model2;

import java.util.*;

public class J08021 {
    static void solve(Scanner sc) {
        String s = sc.next();
        int n = s.length();
        int[] F = new int[n];
        Stack<int[]> st = new Stack<>();

        int ans = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == ')' && !st.isEmpty() && s.charAt(st.peek()[1]) == '(') {
                F[i] = (i > 0 ? F[i - 1] : 0);
                int idx = st.peek()[1];
                if (idx != 0) {
                    F[i] += F[idx - 1];
                }
                F[i] += 2;
                st.pop();
            } else {
                st.push(new int[]{c, i});
            }
            ans = Math.max(ans, F[i]);
        }
        System.out.println(ans);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
}
