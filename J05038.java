package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.ListResourceBundle;
import java.util.Scanner;


class TienLuong{
    public String name,chuc;
    public int ma,ln,luong,thuong,pc,ngay, tien;

    public TienLuong(int ma,String name, String chuc, int ln, int ngay) {
        this.ma=ma;
        this.name = name;
        this.chuc = chuc;
        this.ln = ln;
        this.ngay = ngay;
    }

    public String toString(){
        return "NV" + String.format("%02d",ma) + " " + name + " " + luong + " " + thuong + " " + pc + " " + tien;
    }
}
public class J05038 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<TienLuong> tienLuongList = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            int id = i + 1;
            String name =sc.nextLine();
            int ln = Integer.parseInt(sc.nextLine());
            int ngay = Integer.parseInt(sc.nextLine());
            String cv = sc.nextLine();


            tienLuongList.add(new TienLuong(id,name,cv,ln,ngay));


        }
        int s=0;
        for(TienLuong tienLuong : tienLuongList){
            tienLuong.luong = tienLuong.ln * tienLuong.ngay;
            if(tienLuong.ngay >= 25){
                tienLuong.thuong = (int) (tienLuong.luong * 0.2);
            }
            else if(tienLuong.ngay >= 22){
                tienLuong.thuong = (int) (tienLuong.luong * 0.1);
            }
            if(tienLuong.chuc.equals("GD")){
                tienLuong.pc = 250000;
            }
            else if(tienLuong.chuc.equals("PGD")){
                tienLuong.pc = 200000;
            }
            else if(tienLuong.chuc.equals("TP")){
                tienLuong.pc = 180000;
            }
            else tienLuong.pc = 150000;
            tienLuong.tien = tienLuong.luong + tienLuong.thuong + tienLuong.pc;
            s+=tienLuong.tien;
        }
    for(TienLuong tienLuong : tienLuongList){
        System.out.println(tienLuong);
    }
        System.out.println("Tong chi phi tien luong: " + s);
    }
}
