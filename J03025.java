package model2;

import java.util.Scanner;

public class J03025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < t; i++) {
            String s = sc.nextLine();
            int n = s.length();
            int l = 0, r = n - 1;
            int c = 0;
            while (l <= r) {
                if (s.charAt(l) != s.charAt(r)) {
                    c++;
                }
                l++;
                r--;
            }
            if (c == 1 || (c == 0 && n % 2 == 1)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}

