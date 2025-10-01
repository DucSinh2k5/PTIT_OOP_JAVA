package model2;

import java.util.*;

public class J03030{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int n = s.length();
        int count = 0;

        // Đếm số đoạn liên tiếp 'B'
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'B') {
                count++;
                while (i < n && s.charAt(i) == 'B') {
                    i++;
                }
            }
        }
        System.out.println(count);
    }
}
