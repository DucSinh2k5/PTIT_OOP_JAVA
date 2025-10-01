package model2;

import java.util.*;

public class J01009 {

    public static long gt(int n){
        if(n==0)return 1;
        if(n==1)return 1;
        return gt(n-1)*n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long s=0;
        for(int i=1;i<=n;i++){
            s+=gt(i);
        }
        System.out.println(s);
    }
}
