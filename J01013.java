package model2;

import java.io.*;
import java.util.*;

public class J01013 {
    static final int MAX = 2000000;
    static int[] spf = new int[MAX + 1];

    static void sieve() {
        for (int i = 2; i <= MAX; i++) spf[i] = i;
        for (int i = 2; i * i <= MAX; i++) {
            if (spf[i] == i) {
                for (int j = i * i; j <= MAX; j += i) {
                    if (spf[j] == j) spf[j] = i;
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        sieve();

        int N = Integer.parseInt(br.readLine());
        long sum = 0;

        for (int i = 0; i < N; i++) {
            int n = Integer.parseInt(br.readLine());
            while (n > 1) {
                sum += spf[n];
                n /= spf[n];
            }
        }
        System.out.println(sum);
    }
}
