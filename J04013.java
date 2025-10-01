package model2;

import java.util.*;

class TuyenSinh{
    public String ma,ten,kq;
    public double d1,d2,d3,ut,tong;


    public TuyenSinh(String ma, String ten, double d1, double d2, double d3) {
        this.ma = ma;
        this.ten = ten;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }
    public static String formatScore(double val) {
        if (val == (long) val) {
            return String.valueOf((long) val);
        } else {
            return String.format("%.1f", val);
        }
    }

    public String toString() {
        return ma + " " + ten + " " + formatScore(ut) + " " + formatScore(tong) + " " + kq;
    }

}

public class J04013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String ma = sc.nextLine();
        String name = sc.nextLine();
        double d1 = Double.parseDouble(sc.nextLine());
        double d2 = Double.parseDouble(sc.nextLine());
        double d3 = Double.parseDouble(sc.nextLine());

        TuyenSinh tuyenSinh = new TuyenSinh(ma,name,d1,d2,d3);

        String s = tuyenSinh.ma.substring(0,3);
        //System.out.println(s);
        if(s.equals("KV2")) tuyenSinh.ut = 1.0;
        else if(s.equals("KV1")) tuyenSinh.ut = 0.5;
        else tuyenSinh.ut = 2.5;

        tuyenSinh.tong = tuyenSinh.d1 * 2 + tuyenSinh.d2 + tuyenSinh.d3;
        if(tuyenSinh.tong + tuyenSinh.ut >= 24.0) tuyenSinh.kq = "TRUNG TUYEN";
        else tuyenSinh.kq = "TRUOT";
        System.out.println(tuyenSinh);
    }
}
