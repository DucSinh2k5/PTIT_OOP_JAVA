package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

class QuanAo{
    public String ma,ten;
    public int l1,l2;

    public QuanAo(String ma, String ten, int l1, int l2) {
        this.ma = ma;
        this.ten = ten;
        this.l1 = l1;
        this.l2 = l2;
    }

}

class HoaDon{
    public String ma,ten;
    public int sl,gia,id;
    public long giam,tong;

    public HoaDon(int id,String ma, int sl) {
        this.id = id;
        this.ma = ma;
        this.sl = sl;
    }

    public String toString(){
        return ma + "-" + String.format("%03d",id)+" " + ten + " " + giam + " " + tong;
    }
}

public class J06001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<QuanAo> quanAos = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0;i<n;i++){
            quanAos.add(new QuanAo(sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine()),Integer.parseInt(sc.nextLine())));
        }
        int m = Integer.parseInt(sc.nextLine());
        List<HoaDon> hoaDons = new ArrayList<>();
        for(int i=0;i<m;i++){
            String[] parts = sc.nextLine().split(" ");
            hoaDons.add(new HoaDon(i+1,parts[0],Integer.parseInt(parts[1])));
        }
        for(HoaDon hoaDon:hoaDons){
            String tmp = hoaDon.ma.substring(0,2);
            String tmp2 = hoaDon.ma.substring(2);
            for(QuanAo quanAo:quanAos){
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
