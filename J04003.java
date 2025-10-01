package model2;

import java.util.*;

public class J04003 {

    static long gcd(long tu, long mau){
        if(mau == 0) return tu;
        return gcd(mau, (long)tu % mau);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long tu = sc.nextLong();
        long mau = sc.nextLong();

        long msc = gcd(tu,mau);
        tu/=msc;
        mau/=msc;
        System.out.print(tu + "/" + mau);

    }
}
