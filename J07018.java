package model2;


import java.util.*;
import java.io.*;

class SinhVien7{
    public int id;
    public String name,lop,ns;
    public double gpa;

    public SinhVien7(int id, String name, String lop, String ns, double gpa) {
        this.id = id;
        this.name = chuanhoaTen(name);
        this.lop = lop;
        this.ns = chuanhoaNs(ns);
        this.gpa = gpa;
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

    public String chuanhoaNs(String ns){
        String[] parts = ns.split("/");
        return String.format("%02d/%02d/%04d", Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
    }
    public String toString(){
        return "B20DCCN" + String.format("%03d",id) + " " + name + " " + lop + " " + ns + " " + String.format("%.2f",gpa);
    }
}
public class J07018 {
    public static void main(String[] args) throws  Exception{
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<SinhVien7> sinhVien7s = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i+1;
            sinhVien7s.add(new SinhVien7(id,sc.nextLine(),sc.nextLine(),sc.nextLine(),Double.parseDouble(sc.nextLine())));
        }
        for (SinhVien7 sinhVien7:sinhVien7s){
            System.out.println(sinhVien7);
        }

    }
}
