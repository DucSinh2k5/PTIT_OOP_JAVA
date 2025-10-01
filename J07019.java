package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

class QuanAo2{
    public String ma,ten;
    public int l1,l2;

    public QuanAo2(String ma, String ten, int l1, int l2) {
        this.ma = ma;
        this.ten = ten;
        this.l1 = l1;
        this.l2 = l2;
    }

}

class HoaDon2{
    public String ma,ten;
    public int sl,gia,id;
    public long giam,tong;

    public HoaDon2(int id,String ma, int sl) {
        this.id = id;
        this.ma = ma;
        this.sl = sl;
    }

    public String toString(){
        return ma + "-" + String.format("%03d",id)+" " + ten + " " + giam + " " + tong;
    }
}

public class J07019 {
    public static void main(String[] args)throws Exception {

        Scanner sc = new Scanner(new File("DATA1.in"));
        Scanner sc2 = new Scanner(new File("DATA2.in"));
        List<QuanAo2> quanAos = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0;i<n;i++){
            quanAos.add(new QuanAo2(sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine()),Integer.parseInt(sc.nextLine())));
        }
        int m = Integer.parseInt(sc2.nextLine());
        List<HoaDon2> hoaDons = new ArrayList<>();
        for(int i=0;i<m;i++){
            String[] parts = sc2.nextLine().split(" ");
            hoaDons.add(new HoaDon2(i+1,parts[0],Integer.parseInt(parts[1])));
        }
        for(HoaDon2 hoaDon:hoaDons){
            String tmp = hoaDon.ma.substring(0,2);
            String tmp2 = hoaDon.ma.substring(2);
            for(QuanAo2 quanAo:quanAos){
                if(tmp.equals(quanAo.ma)){
                    hoaDon.ten = quanAo.ten;
                    if(tmp2.equals("1")){
                        hoaDon.gia = quanAo.l1;
                    }
                    else {
                        hoaDon.gia = quanAo.l2;
                    }
                }

            }
            long tongTmp = (long) hoaDon.sl * hoaDon.gia;

            if (hoaDon.sl >= 150) {
                hoaDon.giam = tongTmp / 2;
            } else if (hoaDon.sl >= 100) {
                hoaDon.giam = tongTmp * 3 / 10;
            } else if (hoaDon.sl >= 50) {
                hoaDon.giam = tongTmp * 15 / 100;
            } else {
                hoaDon.giam = 0;
            }

            hoaDon.tong = tongTmp - hoaDon.giam;
            System.out.println(hoaDon);
        }

    }
}
