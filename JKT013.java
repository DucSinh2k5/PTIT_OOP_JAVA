package model2;

import java.util.*;

public class JKT013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            Queue<String> q = new LinkedList<>();
            List<String> list = new ArrayList<>();

            q.add("6");
            q.add("8");

            while (!q.isEmpty()) {
                String x = q.poll();
                if (x.length() > n) break;
                list.add(x);
                q.add(x + "6");
                q.add(x + "8");
            }

            Collections.reverse(list);
            System.out.println(list.size());
            for (String s : list) {
                System.out.print(s + " ");
            }
            System.out.println();
        }
    }
}
