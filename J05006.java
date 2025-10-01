
package model2;


import java.util.*;
class NhanVien4{
    public String name,gt,ns,dc,mst,nkhd;
    public int ma;
//    public double gpa;


    public NhanVien4(int ma,String name, String gt, String ns, String dc, String mst, String nkhd) {
        this.ma=ma;
        this.name = chuanhoaTen(name);
        this.gt = gt;
        this.ns = chuanhoans(ns);
        this.dc = dc;
        this.mst = mst;
        this.nkhd =chuanhoans(nkhd);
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
        return "000" +  String.format("%02d",ma) + " " + chuanhoaTen(name) + " " +gt+" " +   ns +" " + dc +" " + mst +" " +  nkhd;
    }

}
public class J05006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        List<NhanVien4> sinhVien1s = new ArrayList<>();
        for(int i=0;i<t;i++){
            int id = i+1;
            String name = sc.nextLine();
            String gt = sc.nextLine();
            String ns = sc.nextLine();
            String dc = sc.nextLine();
            String mst = sc.nextLine();
            String nkhd = sc.nextLine();
            NhanVien4 sinhVien3 = new NhanVien4(id,name,gt,ns,dc,mst,nkhd);
            sinhVien1s.add(sinhVien3);
        }
//        sinhVien1s.sort(new Comparator<NhanVien4>() {
//            @Override
//            public int compare(NhanVien4 o1, NhanVien4 o2) {
//                return Double.compare(o2.gpa,o1.gpa);
//            }
//        });
        for (NhanVien4 sinhVien1:sinhVien1s){
            System.out.println(sinhVien1);
        }
    }
}
