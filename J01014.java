package model2;

import java.io.*;
import java.util.*;

public class J01014 {
    static final int MAX = 2000000;
    static int[] spf = new int[MAX + 1];

    static long sieve(long n) {
        long kq = (long) -1e9;
        for(int i=2;i<=Math.sqrt(n);i++){
            while(n%i==0){
                kq = Math.max(kq,i);
                n/=i;
            }
        }
        if(n>1) kq = Math.max(kq,n);
        return kq;
    }

    public static void main(String[] args) throws IOException {
      Scanner sc = new Scanner(System.in);
       // sieve();

       int N = sc.nextInt();


        for (int i = 0; i < N; i++) {
           long n = sc.nextLong();
            System.out.println(sieve(n));
        }

    }
}
