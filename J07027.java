package model2;

import java.io.File;
import java.util.*;

class SinhVien9{
    public String ma,ten,sdt;

    public SinhVien9(String ma, String ten, String sdt) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
    }

}

class BaiTap{
    public int id;
    public String ten;

    public BaiTap(int id, String ten) {
        this.id = id;
        this.ten = ten;
    }


}

class Nhom2{
    public String ma,ten,sdt,lop;
    public int id;

    public Nhom2(String ma, int id) {
        this.ma = ma;
        this.id = id;
    }
    public String toString(){
        return ma + " " + ten + " " + sdt + " " + id + " " +lop;
    }
}
public class J07027 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        Scanner sc1 = new Scanner(new File("BAITAP.in"));
        Scanner sc2 = new Scanner(new File("NHOM.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<SinhVien9> sinhVien9List = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            sinhVien9List.add(new SinhVien9(sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
        int m =Integer.parseInt(sc1.nextLine());
        List<BaiTap> baiTaps = new ArrayList<>();
        for(int i=0;i<m;i++){
            baiTaps.add(new BaiTap(i+1,sc1.nextLine()));
        }


        List<Nhom2> nhom2s = new ArrayList<>();
        while(sc2.hasNext()){
            String[] parts = sc2.nextLine().split(" ");
            nhom2s.add(new Nhom2(parts[0],Integer.parseInt(parts[1])));
        }

        for(Nhom2 nhom2 : nhom2s) {
            String tmp = nhom2.ma;
            for (SinhVien9 sinhVien9 : sinhVien9List) {
                if (tmp.equals(sinhVien9.ma)) {
                    nhom2.ten = sinhVien9.ten;
                    nhom2.sdt = sinhVien9.sdt;
                }
            }
            int tmp1 = nhom2.id;
            for (BaiTap baiTap : baiTaps) {
                if (tmp1 == baiTap.id) {
                    nhom2.lop = baiTap.ten;
                }
            }


        }
        nhom2s.sort(new Comparator<Nhom2>() {
            @Override
            public int compare(Nhom2 o1, Nhom2 o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });
        for(Nhom2 nhom2 : nhom2s){
            System.out.println(nhom2);
        }
    }
}
