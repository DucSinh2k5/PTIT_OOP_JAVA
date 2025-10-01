package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class SinhVien11{
    public String ma,name,lop,email;

    public SinhVien11(String ma, String name, String lop, String email) {
        this.ma = ma;
        this.name = chuanhoaTen(name);
        this.lop = lop;
        this.email = email;
    }
    public String chuanhoaTen(String name){
        name = name.trim().toLowerCase();
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String w : parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

}

class MonHoc6{
    public String ma,ten;
    public int tc;

    public MonHoc6(String ma, String ten, int tc) {
        this.ma = ma;
        this.ten = ten;
        this.tc = tc;
    }
}


class BangDiem4{
    public String msv,mmh,name,ten,lop,tenlop;
    public double diem;

    public BangDiem4(String msv, String mmh, double diem) {
        this.msv = msv;
        this.mmh = mmh;
        this.diem = diem;
    }
    public String chuanhoaDiem(double diem){
        if((int)diem==diem){
            return String.format("%.0f",diem);
        }
        return String.format("%.1f",diem);
    }
    public String toString(){
        return msv + " " + name + " " + mmh + " " + tenlop + " " +  chuanhoaDiem(diem);
    }
}
public class J07036 {
    public static void main(String[] args)throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        Scanner sc1 = new Scanner(new File("MONHOC.in"));
        Scanner sc2 = new Scanner(new File("BANGDIEM.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<SinhVien11> sinhVien10s = new ArrayList<>();
        for(int i=0;i<n;i++){
            sinhVien10s.add(new SinhVien11(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }
        int m = Integer.parseInt(sc1.nextLine());
        List<MonHoc6> monHoc3s = new ArrayList<>();
        for(int i=0;i<m;i++){
            monHoc3s.add(new MonHoc6(sc1.nextLine(),sc1.nextLine(),Integer.parseInt(sc1.nextLine())));
        }
        int k = Integer.parseInt(sc2.nextLine());
        List<BangDiem4> bangDiem3s = new ArrayList<>();
        for(int i=0;i<k;i++){
            String[] parts = sc2.nextLine().split(" ");
            bangDiem3s.add(new BangDiem4(parts[0],parts[1],Double.parseDouble(parts[2])));
        }
        int q= Integer.parseInt(sc2.nextLine());
        while (q-->0){
            String s = sc2.nextLine();


            for(BangDiem4 bangDiem3:bangDiem3s){
                for(SinhVien11 sinhVien10:sinhVien10s){
                    if(bangDiem3.msv.equals(sinhVien10.ma))
                    {
                        bangDiem3.name = sinhVien10.name;
                        bangDiem3.lop = sinhVien10.lop;
                    }
                }
                for(MonHoc6 monHoc6 : monHoc3s) {
                    if (bangDiem3.mmh.equals(monHoc6.ma)){
                        bangDiem3.tenlop = monHoc6.ten;
                    }
                }
            }

            System.out.println("BANG DIEM lop " + s  +":");
            bangDiem3s.sort(new Comparator<BangDiem4>() {
                @Override
                public int compare(BangDiem4 o1, BangDiem4 o2) {
                    if(!o1.mmh.equals(o2.mmh)){
                        return o1.mmh.compareTo(o2.mmh);
                    }
                    return o1.msv.compareTo(o2.msv);
                }
            });

            for (BangDiem4 bangDiem3:bangDiem3s){
                if(s.equals(bangDiem3.lop)){
                    System.out.println(bangDiem3);
                }
            }
        }
    }
}
