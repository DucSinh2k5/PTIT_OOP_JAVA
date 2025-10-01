package model2;

import java.util.*;
public class J01002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextInt();
        for(int i=0;i<n;i++){
            int x = sc.nextInt();
            System.out.println((long)x * (x+1)/2);
        }

    }
}
