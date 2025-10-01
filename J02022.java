package model2;

import java.util.*;

public class J02022{

    static boolean check(List<Integer> a) {
        int n = a.size();
        boolean[] vis = new boolean[n + 1];
        boolean ok = true;

        // đánh dấu phần tử cuối
        vis[a.get(n - 1)] = true;

        for (int i = 0; i < n - 1; i++) {
            if (!vis[a.get(i)]) {
                vis[a.get(i)] = true;
            }
            int x = Math.abs(a.get(i + 1) - a.get(i));
            if (x == 1) {
                ok = false;
                return false;
            }
        }
        for (int i = 1; i <= n; i++) {
            if (!vis[i] && !ok) return false;
        }
        return true;
    }

    // next_permutation giống C++
    static boolean nextPermutation(int[] a) {
        int i = a.length - 2;
        while (i >= 0 && a[i] >= a[i + 1]) i--;
        if (i < 0) return false;

        int j = a.length - 1;
        while (a[j] <= a[i]) j--;

        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;

        for (int l = i + 1, r = a.length - 1; l < r; l++, r--) {
            tmp = a[l];
            a[l] = a[r];
            a[r] = tmp;
        }
        return true;
    }

    static void solve(Scanner sc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i + 1;

        List<List<Integer>> res = new ArrayList<>();

        do {
            List<Integer> tmp = new ArrayList<>();
            for (int x : a) tmp.add(x);
            if (check(tmp)) res.add(tmp);
        } while (nextPermutation(a));

        for (List<Integer> perm : res) {
            for (int x : perm) {
                System.out.print(x);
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
