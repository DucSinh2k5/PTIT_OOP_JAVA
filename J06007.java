package model2;

import java.util.*;

class MonHoc4{
    public String ma,ten;

    public MonHoc4(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}

class GiangVien4{
    public String ma,ten;

    public GiangVien4(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}

class GioChuan{
    public String magv,mamh,tenggv;
    public double gio;

    public GioChuan(String magv, String mamh, double gio) {
        this.magv = magv;
        this.mamh = mamh;
        this.gio = gio;
    }
    public String toString(){
        return tenggv + " " + String.format("%.2f",gio);
    }
}

public class J06007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<GiangVien4> giangVien4s = new ArrayList<>();
        List<MonHoc4> monHoc4s = new ArrayList<>();
        List<GioChuan> gioChuans = new ArrayList<>();
        for(int i=0;i<n;i++){
            String[] parts = sc.nextLine().split(" ");
            monHoc4s.add(new MonHoc4(parts[0],parts[1]));
        }
        int m = Integer.parseInt(sc.nextLine());
        for(int i=0;i<m;i++){
            String[] parts = sc.nextLine().split(" ");
            StringBuilder  sb =new StringBuilder();
            for(int j=1;j<parts.length;j++){
                sb.append(parts[j]);
                if(j!=parts.length-1) sb.append(" ");
            }
            String tmp = sb.toString().trim();
            giangVien4s.add(new GiangVien4(parts[0],tmp));
        }

        int k =Integer.parseInt(sc.nextLine());
        for(int i=0;i<k;i++){
            String[] parts = sc.nextLine().split(" ");
            gioChuans.add(new GioChuan(parts[0],parts[1],Double.parseDouble(parts[2])));
        }

        Map<String, Double> tongGio = new HashMap<>();
        for (GioChuan g : gioChuans) {
            tongGio.put(g.magv, tongGio.getOrDefault(g.magv, 0.0) + g.gio);
        }


        for (GiangVien4 gv : giangVien4s) {
            double gio = tongGio.getOrDefault(gv.ma, 0.0);
            System.out.println(gv.ten + " " + String.format("%.2f", gio));
        }
    }
}
