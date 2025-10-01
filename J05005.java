
package model2;


import java.util.*;
class SinhVien3{
    public String name,lop,ns;
    public int ma;
    public double gpa;

    public SinhVien3(int ma, String name, String lop, String ns, double gpa) {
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
public class J05005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        List<SinhVien3> sinhVien1s = new ArrayList<>();
        for(int i=0;i<t;i++){
            int id = i+1;
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String ns = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());

            SinhVien3 sinhVien3 = new SinhVien3(id,name,lop,ns,gpa);
            sinhVien1s.add(sinhVien3);
        }
        sinhVien1s.sort(new Comparator<SinhVien3>() {
            @Override
            public int compare(SinhVien3 o1, SinhVien3 o2) {
                return Double.compare(o2.gpa,o1.gpa);
            }
        });
        for (SinhVien3 sinhVien1:sinhVien1s){
            System.out.println(sinhVien1);
        }
    }
}
