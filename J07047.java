package model2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;

class Phong {
    static HashMap<Character, Phong> map = new HashMap<>();
    public char ma;
    public String ten;
    public double dongia, phu;

    public Phong(char ma, String ten, double dongia, double phu) {
        this.ma = ma;
        this.ten = ten;
        this.dongia = dongia;
        this.phu = phu;
    }
}

class KhachHang6 implements Comparable<KhachHang6> {
    private static int ID = 0;
    public String name, ma;
    public long ngay, _ngay;
    public double tien;
    private Phong phong;
    private String code;

    public KhachHang6(String name, String ma, Date vao, Date ra) {
        ID++;
        this.code = String.format("KH%02d", ID);
        this.name = name;
        this.ma = ma;

        long diff = TimeUnit.DAYS.convert(ra.getTime() - vao.getTime(), TimeUnit.MILLISECONDS);
        this.ngay = diff;
        this._ngay = diff;
        if (this.ngay == 0) {
            this.ngay = 1;
            this._ngay = 0;
        }

        this.phong = Phong.map.get(ma.charAt(2));
        this.tien = tinhTien();
    }

    private double tinhTien() {
        double tong = ngay * phong.dongia * (1 + phong.phu);
        if (ngay >= 30) return tong * 0.94;
        else if (ngay >= 20) return tong * 0.96;
        else if (ngay >= 10) return tong * 0.98;
        else return tong;
    }

    @Override
    public int compareTo(KhachHang6 other) {
        return Long.compare(other._ngay, this._ngay);
    }

    @Override
    public String toString() {
        return code + " " + name + " " + ma + " " + _ngay + " " + String.format("%.2f", tien);
    }
}

public class J07047 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            Phong p = new Phong(parts[0].charAt(0), parts[1], Double.parseDouble(parts[2]), Double.parseDouble(parts[3]));
            Phong.map.put(p.ma, p);
        }

        int m = Integer.parseInt(sc.nextLine());
        ArrayList<KhachHang6> ds = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String name = sc.nextLine();
            String ma = sc.nextLine();
            Date vao = sdf.parse(sc.nextLine());
            Date ra = sdf.parse(sc.nextLine());
            ds.add(new KhachHang6(name, ma, vao, ra));
        }

        Collections.sort(ds);
        for (KhachHang6 kh : ds) {
            System.out.println(kh);
        }
    }
}
