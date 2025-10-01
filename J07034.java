package model2;

import java.io.File;
import java.util.*;


class MonHoc{
    public String ma,name;
    public int tc;

    public MonHoc(String ma, String name, int tc) {
        this.ma = ma;
        this.name = name;
        this.tc = tc;
    }

    public String toString(){
        return ma + " " + name + " " + tc;
    }
}

public class J07034 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<MonHoc> sinhVien5s = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine();
            String name = sc.nextLine();
            int tc = Integer.parseInt(sc.nextLine());

            sinhVien5s.add(new MonHoc(ma, name, tc));
        }

        sinhVien5s.sort(new Comparator<MonHoc>() {
            @Override
            public int compare(MonHoc o1, MonHoc o2) {
                return o1.name.compareTo(o2.name);
            }
        });
        for (MonHoc monHoc : sinhVien5s) {
            System.out.println(monHoc);
        }
    }
}
