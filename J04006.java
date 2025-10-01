//package model2;
//
//
//import java.util.*;
//
//class SinhVien{
//    public String name,lop,ns;
//    public  double gpa;
//
//    public SinhVien(String name, String lop, String ns, double gpa) {
//        this.name = name;
//        this.lop = lop;
//        this.ns = chuanhoans(ns);
//        this.gpa = gpa;
//    }
//
//    public String toString(){
//        return "B20DCCN001" + " " + name + " " + lop + " " + ns +" "+ String.format("%.2f",gpa);
//    }
//
//    public String chuanhoans(String ns){
//        String[] parts = ns.split("/");
//        int h = Integer.parseInt(parts[0]);
//        int p = Integer.parseInt(parts[1]);
//        int s = Integer.parseInt(parts[2]);
//        return String.format("%02d/%02d/%04d",h,p,s);
//    }
//}
//
//public class J04006 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();
//        String lop = sc.nextLine();
//        String ns =sc.nextLine();
//       double gpa = Double.parseDouble(sc.nextLine());
//       // int gpa = Integer.parseInt(sc.nextLine());
//
//        SinhVien sinhVien = new SinhVien(name,lop,ns,gpa);
//        System.out.println(sinhVien);
//    }
//}
