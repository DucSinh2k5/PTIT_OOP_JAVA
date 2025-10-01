package model2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;

class KhachHang1{
    public int id;
    public String name,gt,ns,dc;
    public long days;

    public KhachHang1(int id, String name, String gt, String ns, String dc) {
        this.id = id;
        this.name = chuanhoaTen(name);
        this.gt = gt;
        this.ns = chuanhoaNs(ns);
        this.dc = dc;
    }
    public String chuanhoaTen(String name){
        name = name.toLowerCase().trim();
        StringBuilder sb = new StringBuilder();
        String[] parts = name.split("\\s+");
        for(String w : parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    public String chuanhoaNs(String ns){
        String[] parts = ns.split("/");
        return String.format("%02d/%02d/%04d", Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
    }
    public String toString(){
        return "KH" + String.format("%03d",id) + " " + name + " " + gt +  " " + dc + " " + ns;

    }
}
public class J07025 {
    public static void main(String[] args)throws Exception {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<KhachHang1> khachHang1s =new ArrayList<>();
        for(int i=0;i<n;i++){
            khachHang1s.add(new KhachHang1(i+1,sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
        for(KhachHang1 khachHang1:khachHang1s){
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date d1 = sdf.parse(khachHang1.ns);
            Date d2 = sdf.parse("01/01/2025");

            long days = Math.abs(d1.getTime()-d2.getTime());
            khachHang1.days = TimeUnit.DAYS.convert(days, TimeUnit.MILLISECONDS);

        }
        khachHang1s.sort(new Comparator<KhachHang1>() {
            @Override
            public int compare(KhachHang1 o1, KhachHang1 o2) {
                return Long.compare(o2.days,o1.days);
            }
        });
        for(KhachHang1 khachHang1 : khachHang1s){
            System.out.println(khachHang1);
        }
    }
}
