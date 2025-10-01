package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


class KhachHang5{
    public String ma,ten,gt,ns,dc;
    public int id;

    public KhachHang5(int id, String ten, String gt, String ns, String dc) {
        this.id = id;
        this.ma = "KH" +String.format("%03d",id);
        this.ten = ten;
        this.gt = gt;
        this.ns = ns;
        this.dc = dc;
    }
}
class MatHang5{
    public String ma,ten,dvi;
    public int id, mua,ban;

    public MatHang5(int id, String ten, String dvi, int mua, int ban) {
        this.id = id;
        this.ma = "MH" +String.format("%03d",id);
        this.ten = ten;
        this.dvi = dvi;
        this.mua = mua;
        this.ban = ban;
    }
}

class HoaDon5{
    public String ma,mhd,mkh,tenkh,dc,tensp,dvi;
    public int id,sl;
    public int mua,ban,tong;

    public HoaDon5(int id, String mkh, String mhd, int sl) {
        this.id = id;
        this.ma = "HD" +String.format("%03d",id);
        this.mhd = mhd;
        this.mkh = mkh;
        this.sl = sl;
    }
    public String toString(){
        return ma + " " +  tenkh + " " + dc + " " + tensp +" " + dvi + " " + mua +" " + ban + " " + sl + " " + tong;
    }
}
public class J07020{
    public static void main(String[] args)throws Exception {
        Scanner sc =  new Scanner(new File("KH.in"));
        Scanner sc2 =  new Scanner(new File("MH.in"));
        Scanner sc3 =  new Scanner(new File("HD.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<KhachHang5> khachHang3s = new ArrayList<>();
        for(int i=0;i<n;i++){
            khachHang3s.add(new KhachHang5(i+1,sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }

        int m = Integer.parseInt(sc2.nextLine());
        List<MatHang5> matHang3s = new ArrayList<>();
        for(int i=0;i<m;i++){
            matHang3s.add(new MatHang5(i+1,sc2.nextLine(),sc2.nextLine(),Integer.parseInt(sc2.nextLine()),Integer.parseInt(sc2.nextLine())));
        }
        int k = Integer.parseInt(sc3.nextLine());
        List<HoaDon5> hoaDon3s = new ArrayList<>();
        for(int i=0;i<k;i++){
            String[] parts = sc3.nextLine().split(" ");
            hoaDon3s.add(new HoaDon5(i+1,parts[0],parts[1],Integer.parseInt(parts[2])));
        }
        for(HoaDon5 hoaDon3 : hoaDon3s){
            String tmp = hoaDon3.mkh;
            for(KhachHang5 khachHang3 : khachHang3s){
                if(tmp.equals(khachHang3.ma)){
                    hoaDon3.dc = khachHang3.dc;
                    hoaDon3.tenkh = khachHang3.ten;
                }
            }
            String tmp2 = hoaDon3.mhd;
            for(MatHang5 matHang3 : matHang3s){
                if(tmp2.equals(matHang3.ma)){
                    hoaDon3.tensp = matHang3.ten;
                    hoaDon3.dvi = matHang3.dvi;
                    hoaDon3.mua = matHang3.mua;
                    hoaDon3.ban = matHang3.ban;

                }
            }
            hoaDon3.tong = hoaDon3.sl * hoaDon3.ban;
            System.out.println(hoaDon3);
        }
    }
}
