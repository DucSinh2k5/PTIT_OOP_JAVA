package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class Vung1{
    public String ma,ten;
    public int gia;

    public Vung1(String ma, String ten, int gia) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
    }
}

class CuocGoi1{
    public String sdt,vao,ra,ten;
    public int phut,tien;
    public long tong;
    public CuocGoi1(String sdt, String vao, String ra) {
        this.sdt = sdt;
        this.vao = vao;
        this.ra = ra;
    }
    public String toString(){
        return sdt + " " + ten + " " + phut + " " + tong;
    }

}
public class J05072 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =Integer.parseInt(sc.nextLine());
        List<Vung1> vungs = new ArrayList<>();
        for(int i=0;i<n;i++){
            vungs.add(new Vung1(sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine())));
        }
        int m = Integer.parseInt(sc.nextLine());
        List<CuocGoi1> cuocGois = new ArrayList<>();
        for(int i=0;i<m;i++){
            String[] parts = sc.nextLine().split(" ");

            cuocGois.add(new CuocGoi1(parts[0],parts[1],parts[2]));
        }
        for(CuocGoi1 cuocGoi:cuocGois){
            String[] s = cuocGoi.vao.split(":");
            int tongvao = Integer.parseInt(s[0]) * 60 + Integer.parseInt(s[1]);
            String[] s1 = cuocGoi.ra.split(":");
            int tongra = Integer.parseInt(s1[0]) * 60 + Integer.parseInt(s1[1]);
            cuocGoi.phut = (tongra - tongvao);
            if(!cuocGoi.sdt.startsWith("0")){
                cuocGoi.ten="Noi mang";
            }
            else {
                String tmp = cuocGoi.sdt.substring(1,3);
                for(Vung1 vung : vungs){
                    if(tmp.equals(vung.ma)){
                        cuocGoi.ten = vung.ten;
                        cuocGoi.tien = vung.gia;
                    }
                }
            }
            if(cuocGoi.ten.equals("Noi mang")){
                cuocGoi.phut = (int)Math.ceil((cuocGoi.phut/3.0));
                cuocGoi.tong = cuocGoi.phut *800;
            }
            else cuocGoi.tong = (long) cuocGoi.phut * cuocGoi.tien;


        }
        cuocGois.sort(new Comparator<CuocGoi1>() {
            @Override
            public int compare(CuocGoi1 o1, CuocGoi1 o2) {
                return Long.compare(o2.tong,o1.tong);
            }
        });
        for(CuocGoi1 cuocGoi : cuocGois) {
            System.out.println(cuocGoi);
        }
    }
}
