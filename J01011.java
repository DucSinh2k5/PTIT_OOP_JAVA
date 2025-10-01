


package model2;

import java.util.*;

public class J01011 {

    public static long lgcd(long a,long b){
        if(b==0)return a;
        return lgcd(b,a%b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long t = sc.nextInt();

        while (t-- > 0) {
           long a =sc.nextLong();
           long b =sc.nextLong();
            System.out.print((a*b/lgcd(a,b))+ " ");
            System.out.println(lgcd(a,b));
        }
    }
}

