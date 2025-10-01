package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


class KhachHang3{
    public String ma,ten,gt,ns,dc;
    public int id;

    public KhachHang3(int id, String ten, String gt, String ns, String dc) {
        this.id = id;
        this.ma = "KH" +String.format("%03d",id);
        this.ten = ten;
        this.gt = gt;
        this.ns = ns;
        this.dc = dc;
    }
}
class MatHang3{
    public String ma,ten,dvi;
    public int id, mua,ban;

    public MatHang3(int id, String ten, String dvi, int mua, int ban) {
        this.id = id;
        this.ma = "MH" +String.format("%03d",id);
        this.ten = ten;
        this.dvi = dvi;
        this.mua = mua;
        this.ban = ban;
    }
}

class HoaDon3{
    public String ma,mhd,mkh,tenkh,dc,tensp,dvi;
    public int id,sl;
    public int mua,ban,tong;

    public HoaDon3(int id, String mkh, String mhd, int sl) {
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
public class J06005{
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<KhachHang3> khachHang3s = new ArrayList<>();
        for(int i=0;i<n;i++){
            khachHang3s.add(new KhachHang3(i+1,sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }

        int m = Integer.parseInt(sc.nextLine());
        List<MatHang3> matHang3s = new ArrayList<>();
        for(int i=0;i<m;i++){
            matHang3s.add(new MatHang3(i+1,sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine()),Integer.parseInt(sc.nextLine())));
        }
        int k = Integer.parseInt(sc.nextLine());
        List<HoaDon3> hoaDon3s = new ArrayList<>();
        for(int i=0;i<k;i++){
            String[] parts = sc.nextLine().split(" ");
            hoaDon3s.add(new HoaDon3(i+1,parts[0],parts[1],Integer.parseInt(parts[2])));
        }
        for(HoaDon3 hoaDon3 : hoaDon3s){
            String tmp = hoaDon3.mkh;
            for(KhachHang3 khachHang3 : khachHang3s){
                if(tmp.equals(khachHang3.ma)){
                    hoaDon3.dc = khachHang3.dc;
                    hoaDon3.tenkh = khachHang3.ten;
                }
            }
            String tmp2 = hoaDon3.mhd;
            for(MatHang3 matHang3 : matHang3s){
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
