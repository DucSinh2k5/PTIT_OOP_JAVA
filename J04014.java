package model2;

import java.util.*;


class PhanSo1{
    public long tu,mau;

    public PhanSo1(long tu, long mau) {
        this.tu = tu;
        this.mau = mau;
    }
    public String toString(){
//        if(mau < 0){
//            mau = mau *-1;
//            return "-" + tu +"/" +mau;
//        }
         return tu+"/" +mau;
    }

    public long gcd(long a,long b){
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    public PhanSo1 rutgon(PhanSo1 x){
        long uoc = gcd(x.tu, x.mau);
        x.tu = x.tu / uoc;
        x.mau = x.mau / uoc;
        return x;
    }

    public PhanSo1 tong(PhanSo1 oth){
        PhanSo1 phanSo1 = new PhanSo1(0,0);
        long msc = oth.mau * this.mau / gcd(oth.mau, this.mau);
        long tu1 = this.tu * msc/this.mau;
        long tu2 = oth.tu * msc/oth.mau;
        phanSo1.tu = tu1 + tu2;
        phanSo1.mau = msc;
        return phanSo1.rutgon(phanSo1);
    }

    public PhanSo1 nhan(PhanSo1 oth){
        PhanSo1 phanSo1 = new PhanSo1(0,0);
        phanSo1.tu = this.tu * oth.tu;
        phanSo1.mau = this.mau * oth.mau;
        return phanSo1.rutgon(phanSo1);
    }
}

public class J04014 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        long n = sc.nextInt();
        for(long i=0;i<n;i++){
            long a= sc.nextInt();
            long b= sc.nextInt();
            long c= sc.nextInt();
            long d= sc.nextInt();
            PhanSo1 phanSo1 = new PhanSo1(a,b);
            PhanSo1 phanSo2 = new PhanSo1(c,d);
            PhanSo1 x = phanSo1.tong(phanSo2);
            PhanSo1 y = phanSo1.nhan(phanSo2);
            PhanSo1 z = x.nhan(x);
            System.out.print(x.nhan(x));
            System.out.print(" ");
            System.out.println(y.nhan(z));

        }
    }
}
