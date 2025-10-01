package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class SanPham4{
    public String ma;
    public int nhap,xuat,dongia,tien,thue;

    public SanPham4(String ma, int nhap) {
        this.ma = ma;
        this.nhap = nhap;
    }

    public String toString(){
        return ma + " " + nhap + " " + xuat + " " + dongia + " " + tien + " " + thue;
    }
}


public class J05049 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<SanPham4> sanPham3s = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            int nhap = Integer.parseInt(sc.nextLine());

            sanPham3s.add(new SanPham4(ma,nhap));
        }

        String s =sc.nextLine();
        for(SanPham4 sanPham3 : sanPham3s){
            if(sanPham3.ma.charAt(0)=='A'){
                sanPham3.xuat = (int) Math.round(sanPham3.nhap * 0.6);
            }
            else sanPham3.xuat =  (int) Math.round(sanPham3.nhap * 0.7);
            if(sanPham3.ma.charAt(sanPham3.ma.length()-1)=='Y'){
                sanPham3.dongia = 110000;
            }
            else sanPham3.dongia = 135000;
            sanPham3.tien = sanPham3.xuat * sanPham3.dongia;

            if(sanPham3.ma.charAt(0) == 'A' && sanPham3.ma.charAt(sanPham3.ma.length()-1)=='Y'){
                sanPham3.thue = (int) Math.round(sanPham3.tien * 0.08);
            }
            else if(sanPham3.ma.charAt(0) == 'A' && sanPham3.ma.charAt(sanPham3.ma.length()-1)=='N'){
                sanPham3.thue = (int) Math.round(sanPham3.tien * 0.11);
            }
            else if(sanPham3.ma.charAt(0) == 'B' && sanPham3.ma.charAt(sanPham3.ma.length()-1)=='Y'){
                sanPham3.thue = (int) Math.round(sanPham3.tien * 0.17);
            }
            else if(sanPham3.ma.charAt(0) == 'B' && sanPham3.ma.charAt(sanPham3.ma.length()-1)=='N'){
                sanPham3.thue = (int) Math.round(sanPham3.tien * 0.22);
            }


        }
        char x = '0';
        for(int i=0;i<s.length();i++){
            x=s.charAt(0);
        }
        sanPham3s.sort(new Comparator<SanPham4>() {
            @Override
            public int compare(SanPham4 o1, SanPham4 o2) {
                return Integer.compare(o2.thue,o1.thue);
            }
        });
        for (SanPham4 sanPham3 : sanPham3s){
            if(sanPham3.ma.charAt(0) == x)
                 System.out.println(sanPham3);
        }

    }
}
