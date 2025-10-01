//package model2;
//
//import java.io.File;
//import java.util.*;
//
//class SinhVien8{
//    public String msv,name, lop, email;
//
//    public SinhVien8(String msv, String name, String lop, String email) {
//        this.msv = msv;
//        this.name = chuanhoaTen(name);
//        this.lop = lop;
//        this.email = email;
//    }
//    public String chuanhoaTen(String name){
//        name = name.toLowerCase().trim();
//        StringBuilder sb = new StringBuilder();
//        String[] parts = name.split("\\s+");
//        for(String w : parts){
//            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
//        }
//        return sb.toString().trim();
//    }
//    public String toString(){
//        return msv + " " + name + " " + lop;
//    }
//}
//
//class DoanhNghiep3{
//    public String mdn, ten;
//    public int sl;
//
//    public DoanhNghiep3(String mdn, String ten, int sl) {
//        this.mdn = mdn;
//        this.ten = ten;
//        this.sl = sl;
//    }
//}
//
//class ThucTap1{
//    public String msv,mdn;
//
//
//    public ThucTap1(String msv, String mdn) {
//        this.msv = msv;
//        this.mdn = mdn;
//    }
//
//
//}
//
//
//public class J07038 {
//    public static void main(String[] args) throws Exception{
//        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
//        Scanner sc2 = new Scanner(new File("DN.in"));
//        Scanner sc3 = new Scanner(new File("THUCTAP.in"));
//        List<SinhVien8> sinhVien8s = new ArrayList<>();
//        List<DoanhNghiep3> doanhNghiep3s = new ArrayList<>();
//        List<ThucTap1> thucTap1s = new ArrayList<>();
//
//        int n = Integer.parseInt(sc1.nextLine());
//        for(int i=0;i<n;i++){
//            sinhVien8s.add(new SinhVien8(sc1.nextLine(),sc1.nextLine(),sc1.nextLine(),sc1.nextLine()));
//        }
//        sinhVien8s.sort(new Comparator<SinhVien8>() {
//            @Override
//            public int compare(SinhVien8 o1, SinhVien8 o2) {
//                return o1.msv.compareTo(o2.msv);
//            }
//        });
//        int m = Integer.parseInt(sc2.nextLine());
//        for(int i=0;i<m;i++){
//            doanhNghiep3s.add(new DoanhNghiep3(sc2.nextLine(),sc2.nextLine(),Integer.parseInt(sc2.nextLine())));
//        }
//        int k = Integer.parseInt(sc3.nextLine());
//        for(int i=0;i<k;i++){
//            String[] parts = sc3.nextLine().split(" ");
//
//            thucTap1s.add(new ThucTap1(parts[0],parts[1]));
//        }
//        int q = Integer.parseInt(sc3.nextLine());
////        while(q-->0){
////            String s = sc3.nextLine();
////            String res = "";
////            for(DoanhNghiep3 doanhNghiep3:doanhNghiep3s){
////                if(s.equals(doanhNghiep3.mdn)){
////                    res = doanhNghiep3.ten;
////                }
////            }
////
////            System.out.println("DANH SACH THUC TAP TAI " +res +":");
////            for (ThucTap1 thucTap1 : thucTap1s) {
////                if (thucTap1.mdn.equals(s)) {
////                    int c = 0;
////                    for (DoanhNghiep3 doanhNghiep3 : doanhNghiep3s) {
////                        if (doanhNghiep3.mdn.equals(s)) {
////                            c = doanhNghiep3.sl;
////                            break;
////                        }
////                    }
////                  // System.out.println(c);
////                    int count = 0;
////                    for (SinhVien8 sinhVien8 : sinhVien8s) {
////                        if (sinhVien8.msv.equals(thucTap1.msv) && count < c) {
////                            System.out.println(sinhVien8);
////                            count++;
////                        }
////                    }
////                }
////            }
////
////        }
//        while (q-- > 0) {
//            String s = sc3.nextLine().trim();
//            String res = "";
//            int c = 0;
//            for (DoanhNghiep3 doanhNghiep3 : doanhNghiep3s) {
//                if (s.equals(doanhNghiep3.mdn)) {
//                    res = doanhNghiep3.ten;
//                    c = doanhNghiep3.sl;
//                    break;
//                }
//            }
//
//            System.out.println("DANH SACH THUC TAP TAI " + res + ":");
//
//
//            List<SinhVien8> selected = new ArrayList<>();
//            for (ThucTap1 thucTap1 : thucTap1s) {
//                if (thucTap1.mdn.equals(s)) {
//                    for (SinhVien8 sinhVien8 : sinhVien8s) {
//                        if (sinhVien8.msv.equals(thucTap1.msv)) {
//                            selected.add(sinhVien8);
//                        }
//                    }
//                }
//            }
//
//
//            for (int i = 0; i < Math.min(c, selected.size()); i++) {
//                System.out.println(selected.get(i));
//            }
//        }
//
//    }
//}


package model2;

import java.io.File;
import java.util.*;

class SinhVien8{
    public String msv,name, lop, email;

    public SinhVien8(String msv, String name, String lop, String email) {
        this.msv = msv;
        this.name = chuanhoaTen(name);
        this.lop = lop;
        this.email = email;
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
    public String toString(){
        return msv + " " + name + " " + lop;
    }
}

class DoanhNghiep3{
    public String mdn, ten;
    public int sl;

    public DoanhNghiep3(String mdn, String ten, int sl) {
        this.mdn = mdn;
        this.ten = ten;
        this.sl = sl;
    }
}

class ThucTap1{
    public String msv,mdn;
    public ThucTap1(String msv, String mdn) {
        this.msv = msv;
        this.mdn = mdn;
    }
}

public class J07038 {
    public static void main(String[] args) throws Exception{
        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
        Scanner sc2 = new Scanner(new File("DN.in"));
        Scanner sc3 = new Scanner(new File("THUCTAP.in"));

        List<SinhVien8> sinhVien8s = new ArrayList<>();
        List<DoanhNghiep3> doanhNghiep3s = new ArrayList<>();
        List<ThucTap1> thucTap1s = new ArrayList<>();

        int n = Integer.parseInt(sc1.nextLine());
        for(int i=0;i<n;i++){
            sinhVien8s.add(new SinhVien8(
                    sc1.nextLine(), sc1.nextLine(), sc1.nextLine(), sc1.nextLine()
            ));
        }

        Map<String, SinhVien8> svByMsv = new HashMap<>();
        for (SinhVien8 sv : sinhVien8s) svByMsv.put(sv.msv, sv);

        int m = Integer.parseInt(sc2.nextLine());

        Map<String, DoanhNghiep3> dnByMdn = new HashMap<>();
        for(int i=0;i<m;i++){
            DoanhNghiep3 dn = new DoanhNghiep3(
                    sc2.nextLine(), sc2.nextLine(), Integer.parseInt(sc2.nextLine())
            );
            doanhNghiep3s.add(dn);
            dnByMdn.put(dn.mdn, dn);
        }

        int k = Integer.parseInt(sc3.nextLine());
        for(int i=0;i<k;i++){
            String[] parts = sc3.nextLine().trim().split("\\s+");
            thucTap1s.add(new ThucTap1(parts[0],parts[1]));
        }

        int q = Integer.parseInt(sc3.nextLine());
        while(q-- > 0){
            String s = sc3.nextLine().trim();
            DoanhNghiep3 dn = dnByMdn.get(s);
            String tenDn = (dn != null ? dn.ten : "");
            int c = (dn != null ? dn.sl : 0);

            System.out.println("DANH SACH THUC TAP TAI " + tenDn + ":");


            List<SinhVien8> selected = new ArrayList<>();
            Set<String> seen = new HashSet<>();
            for (ThucTap1 tt : thucTap1s) {
                if (tt.mdn.equals(s) && !seen.contains(tt.msv)) {
                    SinhVien8 sv = svByMsv.get(tt.msv);
                    if (sv != null) {
                        selected.add(sv);
                        seen.add(tt.msv);
                    }
                }
            }


            selected.sort(Comparator.comparing(o -> o.msv));


            int limit = Math.min(c, selected.size());
            for (int i = 0; i < limit; i++) {
                System.out.println(selected.get(i));
            }
        }
    }
}
