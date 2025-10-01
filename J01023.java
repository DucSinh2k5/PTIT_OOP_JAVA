
package model2;

import java.util.Scanner;

public class J01023 {
    static StringBuilder str;
    static boolean isOK;
    static char[] sign = {'+', '-'};

    static boolean isCorrect() {
        try {
            int x = Integer.parseInt(str.substring(0, 2));
            int y = Integer.parseInt(str.substring(5, 7));
            int z = Integer.parseInt(str.substring(10, 12));

            if (x < 10 || y < 10 || z < 10) return false;

            if (str.charAt(3) == '+')
                return (x + y == z);
            else
                return (x - y == z);
        } catch (Exception e) {
            return false;
        }
    }

    static void Try(int i) {
        if (isOK) return;
        if (i == str.length()) {
            if (isCorrect()) {
                isOK = true;
                System.out.println(str.toString());
            }
            return;
        }
        if (str.charAt(i) == '?') {
            if (i == 3) { // dấu phép toán
                for (char c : sign) {
                    str.setCharAt(i, c);
                    Try(i + 1);
                }
            } else { // chữ số
                for (char c = '0'; c <= '9'; c++) {
                    str.setCharAt(i, c);
                    Try(i + 1);
                }
            }
            str.setCharAt(i, '?'); // backtrack
        } else {
            Try(i + 1);
        }
    }

    static void testCase(Scanner sc) {
        isOK = false;
        str = new StringBuilder(sc.nextLine());
        // kiểm tra có nhân hoặc chia không
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '*' || str.charAt(i) == '/') {
                System.out.print("WRONG PROBLEM!");
                return;
            }
        }
        Try(0);
        if (!isOK) {
            System.out.print("WRONG PROBLEM!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());
        while (T-- > 0) {
            testCase(sc);
            System.out.println();
        }
    }
}
