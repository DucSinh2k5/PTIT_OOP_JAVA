package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class ThiSinh2{
    public String ma, name,kq;
    public double d1,d2,d3,ut,tong;

    public ThiSinh2(String ma, String name, double d1, double d2, double d3) {
        this.ma = ma;
        this.name = chuanhoaTen(name);
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }

    public String toString(){
        return ma + " " + name +  " " + chuanhoadiem(ut) + " " +chuanhoadiem(tong) + " " + kq;
    }
    public String chuanhoadiem(double x){
        if(x==(int)x){
            return String.format("%.0f",x);
        }
        return String.format("%.1f",x);
    }
    public String chuanhoaTen(String name){
        name = name.trim().toLowerCase();
        String[] parts = name.split("\\s+");

        StringBuilder sb = new StringBuilder();
        for(String w:parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString();
    }
}
public class J07052 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("THISINH.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<ThiSinh2> thiSinh2s = new ArrayList<>();
        while(n-->0){
            thiSinh2s.add(new ThiSinh2(sc.nextLine(),sc.nextLine(),Double.parseDouble(sc.nextLine()),Double.parseDouble(sc.nextLine()),Double.parseDouble(sc.nextLine())));
        }
        int m = Integer.parseInt(sc.nextLine());
        for(ThiSinh2 thiSinh2:thiSinh2s){
            if(thiSinh2.ma.substring(0,3).equals("KV1")){
                thiSinh2.ut=0.5;
            }
            else if(thiSinh2.ma.substring(0,3).equals("KV2")){
                thiSinh2.ut=1.0;
            }
            else if(thiSinh2.ma.substring(0,3).equals("KV3")){
                thiSinh2.ut=2.5;
            }
            thiSinh2.tong = thiSinh2.d1 * 2 + thiSinh2.d2 +thiSinh2.d3 + thiSinh2.ut;
        }

        thiSinh2s.sort(new Comparator<ThiSinh2>() {
            @Override
            public int compare(ThiSinh2 o1, ThiSinh2 o2) {
                if(o2.tong != o1.tong){
                    return Double.compare(o2.tong,o1.tong);
                }
                return o1.ma.compareTo(o2.ma);
            }
        });

        double dchuan = 0.0;
        for(ThiSinh2 thiSinh2:thiSinh2s){
            if(m>0){
                dchuan= thiSinh2.tong;
                m--;
            }
           // System.out.println(thiSinh2);
        }
        System.out.println(String.format("%.1f",dchuan));

        for(ThiSinh2 thiSinh2 :thiSinh2s) {
            if (thiSinh2.tong >= dchuan) {
                thiSinh2.kq = "TRUNG TUYEN";
            } else thiSinh2.kq = "TRUOT";

        }
        for(ThiSinh2 thiSinh2:thiSinh2s){
            System.out.println(thiSinh2);
        }
    }
}
