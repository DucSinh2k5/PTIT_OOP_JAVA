package model2;

import java.util.*;

class Phong1{
    public String ma,ten;

    public Phong1(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}


class TinhLuong2{
    public String ma,ten,full;
    public int luong,ngay,heso;
    public long tien;

    public TinhLuong2(String ma, String ten, int luong, int ngay) {
        this.ma = ma;
        this.ten = ten;
        this.luong = luong;
        this.ngay = ngay;
    }

    public String toString(){
        return ma + " "  + ten+ " " + full+" " + tien;
    }
}
public class TN02012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        List<Phong1> phong1s =new ArrayList<>();

        for(int i=0;i<n;i++){
            String[] parts = sc.nextLine().split(" ");
            StringBuilder sb = new StringBuilder();
            for(int j=1;j<parts.length;j++){
                sb.append(parts[j]).append(" ");
            }
            String ten = sb.toString().trim();
            phong1s.add(new Phong1(parts[0],ten));
        }
        int m = Integer.parseInt(sc.nextLine());

        List<TinhLuong2> tinhLuong2s =new ArrayList<>();
        for(int i=0;i<m;i++){
            tinhLuong2s.add(new TinhLuong2(sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine()),Integer.parseInt(sc.nextLine())));
        }

        for(TinhLuong2 tinhLuong2 : tinhLuong2s){
            String tmp = tinhLuong2.ma.substring(3);
            for(Phong1 phong1 :phong1s){
                if(tmp.equals(phong1.ma)){
                    tinhLuong2.full = phong1.ten;
                }
            }
            if(tinhLuong2.ma.startsWith("A")){
                int tmp2 = Integer.parseInt(tinhLuong2.ma.substring(1,3));
                if(tmp2 >= 16) tinhLuong2.heso=20;
                else if(tmp2 >= 9) tinhLuong2.heso=14;
                else if(tmp2 >= 4) tinhLuong2.heso=12;
                else if(tmp2 >= 1) tinhLuong2.heso=10;
            }
            else if(tinhLuong2.ma.startsWith("B")){
                int tmp2 = Integer.parseInt(tinhLuong2.ma.substring(1,3));
                if(tmp2 >= 16) tinhLuong2.heso=16;
                else if(tmp2 >= 9) tinhLuong2.heso=13;
                else if(tmp2 >= 4) tinhLuong2.heso=11;
                else if(tmp2 >= 1) tinhLuong2.heso=10;
            }
            else  if(tinhLuong2.ma.startsWith("C")){
                int tmp2 = Integer.parseInt(tinhLuong2.ma.substring(1,3));
                if(tmp2 >= 16) tinhLuong2.heso=14;
                else if(tmp2 >= 9) tinhLuong2.heso=12;
                else if(tmp2 >= 4) tinhLuong2.heso=10;
                else if(tmp2 >= 1) tinhLuong2.heso=9;
            }
            else  if(tinhLuong2.ma.startsWith("D")){
                int tmp2 = Integer.parseInt(tinhLuong2.ma.substring(1,3));
                if(tmp2 >= 16) tinhLuong2.heso=13;
                else if(tmp2 >= 9) tinhLuong2.heso=11;
                else if(tmp2 >= 4) tinhLuong2.heso=9;
                else if(tmp2 >= 1) tinhLuong2.heso=8;
            }
            tinhLuong2.tien =(long) tinhLuong2.luong * tinhLuong2.ngay * tinhLuong2.heso * 1000;
            System.out.println(tinhLuong2);
        }


    }
}
