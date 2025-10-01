package model2;

import java.io.*;
import java.util.*;

public class J08012 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());


        int[] deg = new int[n + 1];


        for (int i = 0; i < n - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            deg[u]++;
            deg[v]++;
        }

        boolean isStar = false;
        if (n == 1) {

            isStar = true;
        } else {
            for (int i = 1; i <= n; i++) {
                if (deg[i] == n - 1) {
                    isStar = true;
                    break;
                }
            }
        }

        System.out.println(isStar ? "Yes" : "No");
    }
}
