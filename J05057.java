package model2;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class TuyenSinh1{
    public String ma,name,kq;
    public double d1,d2,d3,ut,tong;

    public TuyenSinh1(String ma, String name, double d1, double d2, double d3) {
        this.ma = ma;
        this.name = name;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }

    public String toString(){
        return ma + " " + name + " " + chuanhoa(ut) + " " + chuanhoa(tong) + " " + kq;
    }

    public String chuanhoa(double s){
        if(s == (int)s){
            return String.format("%.0f",s);
        }
        else return String.format("%.1f",s);
    }

}
public class J05057 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        List<TuyenSinh1> tuyenSinh1List = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            double d1 = Double.parseDouble(sc.nextLine());
            double d2 = Double.parseDouble(sc.nextLine());
            double d3 = Double.parseDouble(sc.nextLine());

            tuyenSinh1List.add(new TuyenSinh1(ma,name,d1,d2,d3));

        }
        for(TuyenSinh1 tuyenSinh1 : tuyenSinh1List){
            tuyenSinh1.tong = tuyenSinh1.d1 * 2+ tuyenSinh1.d2 + tuyenSinh1.d3;
            String s = tuyenSinh1.ma.substring(0,3);

            if(s.equals("KV1")){
                tuyenSinh1.ut = 0.5;
            }
            else if(s.equals("KV2")){
                tuyenSinh1.ut =1.0;
            }
            else if(s.equals("KV3")){
                tuyenSinh1.ut = 2.5;
            }
            if(tuyenSinh1.tong + tuyenSinh1.ut < 24){
                tuyenSinh1.kq = "TRUOT";
            }
            else tuyenSinh1.kq = "TRUNG TUYEN";
        }
        for(TuyenSinh1 tuyenSinh1:tuyenSinh1List){
            System.out.println(tuyenSinh1);
        }
    }
}
