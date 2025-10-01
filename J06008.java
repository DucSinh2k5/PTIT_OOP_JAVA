package model2;

import java.util.*;

class MonHoc9 {
    public String ma, ten;

    public MonHoc9(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}

class GiangVien6 {
    public String ma, ten;

    public GiangVien6(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}

class Lich {
    public String magv, mamon, name;
    public double diem;

    public Lich(String magv, String mamon, double diem) {
        this.magv = magv;
        this.mamon = mamon;
        this.diem = diem;
    }

    public String toString() {
        return name + ": " + diem;
    }
}

public class J06008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        List<MonHoc9> monHoc9s = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            StringBuilder sb = new StringBuilder();
            for (int j = 1; j < parts.length; j++) {
                sb.append(parts[j]).append(" ");
            }
            monHoc9s.add(new MonHoc9(parts[0], sb.toString().trim()));
        }

        int m = Integer.parseInt(sc.nextLine());
        List<GiangVien6> giangVien6s = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String[] parts = sc.nextLine().split(" ");
            StringBuilder sb = new StringBuilder();
            for (int j = 1; j < parts.length; j++) {
                sb.append(parts[j]).append(" ");
            }
            giangVien6s.add(new GiangVien6(parts[0], sb.toString().trim()));
        }

        int k = Integer.parseInt(sc.nextLine());
        List<Lich> liches = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            String[] parts = sc.nextLine().split(" ");
            liches.add(new Lich(parts[0], parts[1], Double.parseDouble(parts[2])));
        }

        String s = sc.nextLine();
        String tenGV = "";
        for (GiangVien6 gv : giangVien6s) {
            if (gv.ma.equals(s)) {
                tenGV = gv.ten;
                break;
            }
        }

        System.out.println("Giang vien: " + tenGV);

        double tong = 0.0;
        for (Lich lich : liches) {
            if (lich.magv.equals(s)) {
                for (MonHoc9 mon : monHoc9s) {
                    if (lich.mamon.equals(mon.ma)) {
                        lich.name = mon.ten;
                        break;
                    }
                }
                System.out.println(lich);
                tong += lich.diem;
            }
        }

        System.out.println("Tong: " + String.format("%.2f", tong));
    }
}
