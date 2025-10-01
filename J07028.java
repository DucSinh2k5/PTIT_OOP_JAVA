package model2;

import java.io.File;
import java.util.*;

class MonHoc5{
    public String ma,ten;

    public MonHoc5(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}

class GiangVien5{
    public String ma,ten;

    public GiangVien5(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}

class GioChuan1{
    public String magv,mamh,tenggv;
    public double gio;

    public GioChuan1(String magv, String mamh, double gio) {
        this.magv = magv;
        this.mamh = mamh;
        this.gio = gio;
    }
    public String toString(){
        return tenggv + " " + String.format("%.2f",gio);
    }
}

public class J07028 {
    public static void main(String[] args)throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        Scanner sc1 = new Scanner(new File("GIANGVIEN.in"));
        Scanner sc2 = new Scanner(new File("GIOCHUAN.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<GiangVien5> giangVien4s = new ArrayList<>();
        List<MonHoc5> monHoc4s = new ArrayList<>();
        List<GioChuan1> gioChuans = new ArrayList<>();
        for(int i=0;i<n;i++){
            String[] parts = sc.nextLine().split(" ");
            monHoc4s.add(new MonHoc5(parts[0],parts[1]));
        }

        int m = Integer.parseInt(sc1.nextLine());
        for(int i=0;i<m;i++){
            String[] parts = sc1.nextLine().split(" ");
            StringBuilder  sb =new StringBuilder();
            for(int j=1;j<parts.length;j++){
                sb.append(parts[j]);
                if(j!=parts.length-1) sb.append(" ");
            }
            String tmp = sb.toString().trim();
            giangVien4s.add(new GiangVien5(parts[0],tmp));
        }

        int k =Integer.parseInt(sc2.nextLine());
        for(int i=0;i<k;i++){
            String[] parts = sc2.nextLine().split(" ");
            gioChuans.add(new GioChuan1(parts[0],parts[1],Double.parseDouble(parts[2])));
        }

        Map<String, Double> tongGio = new HashMap<>();
        for (GioChuan1 g : gioChuans) {
            tongGio.put(g.magv, tongGio.getOrDefault(g.magv, 0.0) + g.gio);
        }


        for (GiangVien5 gv : giangVien4s) {
            double gio = tongGio.getOrDefault(gv.ma, 0.0);
            System.out.println(gv.ten + " " + String.format("%.2f", gio));
        }
    }
}
