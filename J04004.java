package model2;

import java.util.*;

public class J04004 {

    static long gcd(long tu, long mau){
        if(mau == 0) return tu;
        return gcd(mau, tu % mau);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long tu1 = sc.nextLong();
        long mau1 = sc.nextLong();

        long tu2 = sc.nextLong();
        long mau2 = sc.nextLong();

        long msc = mau1 * mau2 / gcd(mau1,mau2);
        long tu = tu1 * (msc/mau1) + tu2 * (msc/mau2);

        long x = gcd(msc,tu);
        msc/=x;
        tu/=x;
        System.out.println(tu + "/" + msc);




    }
}
