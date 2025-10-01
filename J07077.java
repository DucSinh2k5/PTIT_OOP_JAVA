package model2;

import java.util.*;

public class J07077 {
    static int priority(char c) {
        if (c == '*' || c == '/') return 3;
        if (c == '+' || c == '-') return 2;
        return 1;
    }

    static boolean isOperator(String s) {
        return s.equals("*") || s.equals("/") || s.equals("+") || s.equals("-");
    }

    static long calculate(long x, long y, String o) {
        switch (o) {
            case "*": return x * y;
            case "/": return x / y;
            case "+": return x + y;
            case "-": return x - y;
        }
        return 0;
    }

    static long toNum(String s) {
        long num = 0;
        for (char c : s.toCharArray()) {
            num = num * 10 + (c - '0');
        }
        return num;
    }

    static void solve(String s) {
        List<String> ve = new ArrayList<>();
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                StringBuilder num = new StringBuilder();
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    num.append(s.charAt(i));
                    i++;
                }
                i--;
                ve.add(num.toString());
            }
            else if (s.charAt(i) == '(') {
                st.push(s.charAt(i));
            }
            else if (s.charAt(i) == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    ve.add(String.valueOf(st.pop()));
                }
                st.pop();
            }
            else {
                while (!st.isEmpty() && priority(st.peek()) >= priority(s.charAt(i))) {
                    ve.add(String.valueOf(st.pop()));
                }
                st.push(s.charAt(i));
            }
        }
        while (!st.isEmpty()) {
            ve.add(String.valueOf(st.pop()));
        }


        Stack<Long> stk = new Stack<>();
        for (String token : ve) {
            if (isOperator(token)) {
                long y = stk.pop();
                long x = stk.pop();
                stk.push(calculate(x, y, token));
            } else {
                stk.push(toNum(token));
            }
        }
        System.out.println(stk.peek());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            String s = sc.next();
            solve(s);
        }
    }
}
