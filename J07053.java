package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class XetTuyen2{
    public String name,ns,cc;
    public double d1,d2,ut;
    public int id,tong,tuoi;

    public XetTuyen2(int id, String name, String ns, double d1, double d2) {
        this.id = id;
        this.name =chuanhoaTen(name);
        this.ns = chuanhoans(ns);
        this.d1 = d1;
        this.d2 = d2;
    }
    public String toString(){
        return "PH" + String.format("%02d",id) + " "+ name + " " + tuoi+ " " + tong +" " + cc;
    }
    public String chuanhoaTen(String name){
        name = name.trim().toLowerCase();
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String w : parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString();
    }
    public String chuanhoans(String ns){
        String[] parts = ns.split("/");
        int ngay = Integer.parseInt(parts[0]);
        int thang = Integer.parseInt(parts[1]);
        int nam= Integer.parseInt(parts[2]);
        return String.format("%02d/%02d/%04d",ngay,thang,nam);
    }

}
public class J07053  {
    public static void main(String[] args) throws  Exception{
        Scanner sc = new Scanner(new File("XETTUYEN.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<XetTuyen2> xetTuyen2s = new ArrayList<>();
        for(int i=0;i<n;i++){
            xetTuyen2s.add(new XetTuyen2(i+1,sc.nextLine(),sc.nextLine(),Double.parseDouble(sc.nextLine()),Double.parseDouble(sc.nextLine())));
        }
        for(XetTuyen2 xetTuyen2:xetTuyen2s){
            double tinh1 = (xetTuyen2.d1 + xetTuyen2.d2)/2;
            if(xetTuyen2.d1 >= 8.0 && xetTuyen2.d2 >=8.0){
                xetTuyen2.ut = 1.0;
            }
            else  if(xetTuyen2.d1 >= 7.5 && xetTuyen2.d2 >=7.5){
                xetTuyen2.ut = 0.5;
            }
            else xetTuyen2.ut = 0;

            xetTuyen2.tong =(int) Math.round(tinh1 + xetTuyen2.ut);
            if(xetTuyen2.tong > 10){
                xetTuyen2.tong = 10;
            }

            if(xetTuyen2.tong < 5){
                xetTuyen2.cc = "Truot";
            }
            else if(xetTuyen2.tong <= 6){
                xetTuyen2.cc = "Trung binh";
            }
            else if(xetTuyen2.tong == 7){
                xetTuyen2.cc = "Kha";
            }
            else if(xetTuyen2.tong == 8){
                xetTuyen2.cc = "Gioi";
            }
            else xetTuyen2.cc = "Xuat sac";
            String[] parts = xetTuyen2.ns.split("/");
            int nam = Integer.parseInt(parts[2]);
            xetTuyen2.tuoi = 2021-nam;
        }
        for(XetTuyen2 xetTuyen2:xetTuyen2s){
            System.out.println(xetTuyen2);
        }
    }
}



















