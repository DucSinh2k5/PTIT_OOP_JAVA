package model2;

import java.util.*;
public class J01006 {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int j=0;j<t;j++) {
            int n = sc.nextInt();

            long[] fibo = new long[93];
            fibo[0] = 0;
            fibo[1] = 1;

            for(int i=2;i<=92;i++){
                fibo[i] = fibo[i-1]+fibo[i-2];
            }


            System.out.println(fibo[n]);
        }
    }
}
