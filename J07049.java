package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class SanPham5{
    public String ma,name;
    public int gia,thang;

    public SanPham5(String ma, String name, int gia, int thang) {
        this.ma = ma;
        this.name = name;
        this.gia = gia;
        this.thang = thang;
    }
}

class KhachHang7{
    public int id,sl,tien;
    public String name,dc,ma,ngay,han;
    public int day,month,year,bh;

    public KhachHang7(int id, String name, String dc, String ma,int sl, String ngay) {
        this.id = id;
        this.name = name;
        this.dc = dc;
        this.ma = ma;
        this.sl = sl;
        this.ngay = ngay;
    }
    public String toString(){
        return "KH" + String.format("%02d",id)+ " " + name + " " + dc + " " + ma + " " + tien + " " + String.format("%02d/%02d/%04d",day,month,year);
    }

}

public class J07049 {
    public static void main(String[] args)throws Exception {
        Scanner sc =new Scanner(new File("MUAHANG.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<SanPham5> sanPham5s = new ArrayList<>();
        while(n-- > 0){
            sanPham5s.add(new SanPham5(sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine()),Integer.parseInt(sc.nextLine())));
        }
        int m = Integer.parseInt(sc.nextLine());
        List<KhachHang7> khachHang7s = new ArrayList<>();
        for(int i=0;i<m;i++){
            khachHang7s.add(new KhachHang7(i+1,sc.nextLine(),sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine()),sc.nextLine()));
        }
        for(KhachHang7 khachHang7 : khachHang7s){
           String tmp = khachHang7.ma;
           for(SanPham5 sanPham5 : sanPham5s){
               if(tmp.equals(sanPham5.ma)){
                   khachHang7.tien = khachHang7.sl * sanPham5.gia;
                   khachHang7.bh = sanPham5.thang;
               }
           }
           String[] parts = khachHang7.ngay.split("/");
           int ngay = Integer.parseInt(parts[0]);
           int thang = Integer.parseInt(parts[1]);
           int nam = Integer.parseInt(parts[2]);

           nam+=khachHang7.bh /12;
           thang+=(khachHang7.bh%12);
           if(thang>12) {
               nam+=1;
               thang = thang - 12;
           }
           khachHang7.day = ngay;
           khachHang7.month=thang;
           khachHang7.year=nam;

        }
        khachHang7s.sort(new Comparator<KhachHang7>() {
            @Override
            public int compare(KhachHang7 o1, KhachHang7 o2) {
                if(o1.year != o2.year){
                    return Integer.compare(o1.year,o2.year);
                }
                if(o1.month != o2.month){
                    return Integer.compare(o1.month,o2.month);
                }
                if(o1.day != o2.day){
                    return Integer.compare(o1.day,o2.day);
                }
                return Integer.compare(o1.id,o2.id);
            }
        });
        for(KhachHang7 khachHang7:khachHang7s){
            System.out.println(khachHang7);
        }
    }
}
