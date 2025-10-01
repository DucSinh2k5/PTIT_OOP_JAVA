package model2;

import java.util.*;

//class SinhVien4 {
//    public String ma, name, lop, email;
//
//    public SinhVien4(String ma, String name, String lop, String email) {
//        this.ma = ma;
//        this.name = name;
//        this.lop = lop;
//        this.email = email;
//    }
//
//    @Override
//    public String toString() {
//        return ma + " " + name + " " + lop + " " + email;
//    }
//}

public class J05021 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<SinhVien4> sinhVien4s = new ArrayList<>();


        while (sc.hasNextLine()) {
            String ma = sc.nextLine();
            if (ma.isEmpty()) break;
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();

            sinhVien4s.add(new SinhVien4(ma, name, lop, email));
        }


        sinhVien4s.sort(Comparator.comparing(sv -> sv.ma));


        for (SinhVien4 sv : sinhVien4s) {
            System.out.println(sv);
        }
    }
}