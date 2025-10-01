package model2;

import java.util.*;

public class J02006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[m];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();

        }

        for(int i=0;i<m;i++){
            b[i]=sc.nextInt();
        }
        Set<Integer> se = new HashSet<>();
        TreeSet<Integer> res = new TreeSet<>();
        for (int x : a) {
            res.add(x);
        }


        for (int x : b) {
          //  if (se.contains(x)) {
               res.add(x);
            }
//        }
        for (int x : res) {
            System.out.print(x + " ");
        }

    }
}
