
package model2;


import java.util.*;
class SinhVien2{
    public String name,lop,ns;
    public int ma;
    public double gpa;

    public SinhVien2(int ma, String name, String lop, String ns, double gpa) {
        this.ma = ma;
        this.name = chuanhoaTen(name);
        this.lop = lop;
        this.ns = chuanhoans(ns);
        this.gpa = gpa;
    }
    public String chuanhoaTen(String s){
        s = s.toLowerCase().trim();
        String[] words = s.split("\\s+");
        StringBuilder sb = new StringBuilder();

        for(String w : words){
            sb.append(Character.toUpperCase(w.charAt(0)))
                    .append(w.substring(1))
                    .append(" ");
        }
        return sb.toString().trim();
    }

    public String chuanhoans(String ns){
        String[] parts= ns.split("/");
        int h = Integer.parseInt(parts[0]);
        int p = Integer.parseInt(parts[1]);
        int s = Integer.parseInt(parts[2]);

        return String.format("%02d/%02d/%04d",h,p,s);
    }

    public String toString(){
        return "B20DCCN0" +  String.format("%02d",ma) + " " + chuanhoaTen(name) + " " + lop  +" " + ns +" " + String.format("%.2f",gpa);
    }

}
public class J05004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        List<SinhVien2> sinhVien1s = new ArrayList<>();
        for(int i=0;i<t;i++){
            int id = i+1;
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String ns = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());

            SinhVien2 sinhVien2 = new SinhVien2(id,name,lop,ns,gpa);
            sinhVien1s.add(sinhVien2);
        }
        for (SinhVien2 sinhVien1:sinhVien1s){
            System.out.println(sinhVien1);
        }
    }
}
