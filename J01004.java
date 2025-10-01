package model2;

import java.util.*;



public class J01004 {
    public static boolean check(long n){
        if(n==2)return  true;
        if(n<2)return false;
        if(n%2==0)return false;
        for(int i=3;i<=Math.sqrt(n);i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++) {
            long a = sc.nextLong();
            if(check(a)){
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}


