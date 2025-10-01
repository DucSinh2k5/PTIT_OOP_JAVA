package model2;

import java.util.*;

class GiaoVien{
    public String ma,ten;
    public int luong,hso,pc,tong;

    public GiaoVien(String ma, String ten, int luong) {
        this.ma = ma;
        this.ten = ten;
        this.luong = luong;
    }
    public String toString(){
        return ma +" " + ten + " " + hso + " " + pc + " " + tong;
    }
}
public class J04015 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ma = sc.nextLine();
        String ten = sc.nextLine();
        int luong =Integer.parseInt(sc.nextLine());

        GiaoVien giaoVien = new GiaoVien(ma,ten,luong);
        String[] s = ma.split("");

        giaoVien.hso = Integer.parseInt(s[2] + s[3]);
        if((s[0] + s[1]).equals("HT")){
            giaoVien.pc = 2000000;
        }
        else if((s[0] + s[1]).equals("HP")){
            giaoVien.pc = 900000;
        }
        else giaoVien.pc = 500000;

        giaoVien.tong = giaoVien.luong * giaoVien.hso + giaoVien.pc;
        System.out.println(giaoVien);

    }
}
