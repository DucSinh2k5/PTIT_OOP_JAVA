
package model2;


import java.util.*;
class SinhVien1{
    public String name,lop,ns;
    public int ma;
    public double gpa;

    public SinhVien1(int ma, String name, String lop, String ns, double gpa) {
        this.ma = ma;
        this.name = name;
        this.lop = lop;
        this.ns = chuanhoans(ns);
        this.gpa = gpa;
    }


    public String chuanhoans(String ns){
        String[] parts= ns.split("/");
        int h = Integer.parseInt(parts[0]);
        int p = Integer.parseInt(parts[1]);
        int s = Integer.parseInt(parts[2]);

        return String.format("%02d/%02d/%04d",h,p,s);
    }

    public String toString(){
        return "B20DCCN0" +  String.format("%02d",ma) + " " + name + " " + lop  +" " + ns +" " + String.format("%.2f",gpa);
    }

}

public class J05003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        List<SinhVien1> sinhVien1s = new ArrayList<>();
        for(int i=0;i<t;i++){
            int id = i+1;
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String ns = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());

            SinhVien1 sinhVien1 = new SinhVien1(id,name,lop,ns,gpa);
            sinhVien1s.add(sinhVien1);
        }
        for (SinhVien1 sinhVien1:sinhVien1s){
            System.out.println(sinhVien1);
        }
    }
}
