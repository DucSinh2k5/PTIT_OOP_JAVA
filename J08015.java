package model2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class J08015 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            long k = sc.nextLong();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i]=sc.nextLong();
            }
            Map<Long, Integer> mp = new HashMap<>();
            for (int i = 0; i < n; i++) {
                mp.put(a[i], mp.getOrDefault(a[i], 0) + 1);
            }

            long c = 0;
            for (int i = 0; i < n; i++) {
                long x = k - a[i];
                if (mp.containsKey(x)) {
                    c+=mp.get(x);
                    if (x == a[i]) c--;
                }
            }
            System.out.println(c / 2);

        }
    }
}
