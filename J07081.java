package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class SinhVien6{
    public String ma,name,sdt,email,ten,ho,dem;

    public SinhVien6(String ma, String name, String sdt, String email) {
        this.ma = ma;
        this.name = name;
        this.sdt = sdt;
        this.email = email;
    }

    public String toString(){
        return ma + " " + name + " " + sdt + " " + email;
    }
}
public class J07081 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));

        int  n = Integer.parseInt(sc.nextLine());
        List<SinhVien6> sinhVien6s = new ArrayList<>();
        while (n-->0){
            sinhVien6s.add(new SinhVien6(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }

        for(SinhVien6 sinhVien6:sinhVien6s){
            String[] parts = sinhVien6.name.split(" ");
            sinhVien6.ten = parts[parts.length-1];
            sinhVien6.ho = parts[0];
            StringBuilder sb = new StringBuilder();
            for(int i =1;i<parts.length-1;i++){
                sb.append(parts[i]);
                if(i!=parts.length-2) sb.append(" ");
            }
            sinhVien6.dem = sb.toString().trim();

        }
        sinhVien6s.sort(new Comparator<SinhVien6>() {
            @Override
            public int compare(SinhVien6 o1, SinhVien6 o2) {
                if(!o1.ten.equals(o2.ten)){
                    return o1.ten.compareTo(o2.ten);
                }
                if(!o1.ho.equals(o2.ho)){
                    return o1.ho.compareTo(o2.ho);
                }
                if(!o1.dem.equals(o2.dem)){
                    return o1.dem.compareTo(o2.dem);
                }
                return o1.ma.compareTo(o2.ma);
            }
        });
        for(SinhVien6 sinhVien6 : sinhVien6s){
            System.out.println(sinhVien6);
        }
    }
}
