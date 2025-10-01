package model2;
import java.text.ParseException;
import java.util.*;
import java.io.*;

class SinhVienFile{
    public int ma;
    public String name,ns,lop;
    public double gpa;

    public SinhVienFile(int ma, String name, String ns, String lop, double gpa){
        this.ma = ma;
        this.name = name;
        this.ns = chuanhoans(ns);
        this.lop = lop;
        this.gpa = gpa;
    }

    public String chuanhoans(String ns){
        String[] parts = ns.split("/");
        int ngay = Integer.parseInt(parts[0]);
        int thang = Integer.parseInt(parts[1]);
        int nam = Integer.parseInt(parts[2]);
        return String.format("%02d/%02d/%04d", ngay,thang,nam);

    }
    public String toString(){
        return "B20DCCN0" + String.format("%02d",ma) + " " + name + " " + lop + " " + ns + " " + String.format("%.2f",gpa);
    }
}
public class J07010 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SV.in"));

        int t = Integer.parseInt(sc.nextLine());
        List<SinhVienFile> sinhVienFiles = new ArrayList<>();
        for(int i=0;i<t;i++){
            int id = i+1;
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String ns = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());

            sinhVienFiles.add(new SinhVienFile(id,name,ns,lop,gpa));

        }
        for(SinhVienFile sinhVienFile : sinhVienFiles){
            System.out.println(sinhVienFile);
        }
    }
}
