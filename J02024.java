package model2;

import java.util.*;

public class J02024 {
    static List<List<Integer>> res;

    static void backtrack(List<Integer> a, List<Integer> tmp, int idx, int sum) {
        if (sum % 2 == 1) {
            res.add(new ArrayList<>(tmp));
        }
        for (int i = idx; i < a.size(); i++) {
            tmp.add(a.get(i));
            backtrack(a, tmp, i + 1, sum + a.get(i));
            tmp.remove(tmp.size() - 1);
        }
    }

    static void solve(Scanner sc) {
        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }
        // sắp xếp giảm dần
        a.sort(Collections.reverseOrder());

        res = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            List<Integer> tmp = new ArrayList<>();
            tmp.add(a.get(i));
            backtrack(a, tmp, i + 1, a.get(i));
        }


        res.sort((l1, l2) -> {
            int m = Math.min(l1.size(), l2.size());
            for (int i = 0; i < m; i++) {
                if (!l1.get(i).equals(l2.get(i))) {
                    return l1.get(i) - l2.get(i);
                }
            }
            return l1.size() - l2.size();
        });

        for (List<Integer> v : res) {
            for (int x : v) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
        sc.close();
    }
}
