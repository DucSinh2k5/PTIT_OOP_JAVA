package model2;


import java.util.*;

class KhachHang{
    public String name,gt,ns,dc;
    public int ma,ngay,thang,nam;
    public KhachHang(int ma,String name, String gt, String ns, String dc) {
        this.ma = ma;
        this.name = chuanhoaten(name);
        this.gt = gt;
        this.ns = chuanhoans(ns);
        this.dc = dc;

    }

    public String toString(){
        return "KH0" + String.format("%02d",ma) +" " + name + " " + gt + " " + dc + " " + ns;
    }

    public String chuanhoaten(String name){
        name = name.trim().toLowerCase();
        StringBuilder sb = new StringBuilder();
        String[] s = name.trim().split("\\s+");
        for(String w: s){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }
    public String chuanhoans(String ns){
        String[] parts = ns.split("/");
        int ngay = Integer.parseInt(parts[0]);
        int thang = Integer.parseInt(parts[1]);
        int nam = Integer.parseInt(parts[2]);

        return String.format("%02d/%02d/%04d",ngay,thang,nam);
    }

}
public class J05082 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n =Integer.parseInt(sc.nextLine());
        List<KhachHang> khachHangs = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i +1;
            String name =sc.nextLine();
            String gt = sc.nextLine();
            String ns = sc.nextLine();
            String dc = sc.nextLine();

            khachHangs.add(new KhachHang(id,name,gt,ns,dc));
        }
        for(KhachHang khachHang : khachHangs){
            String[] parts = khachHang.ns.split("/");
            khachHang.ngay = Integer.parseInt(parts[0]);
            khachHang.thang = Integer.parseInt(parts[1]);
            khachHang.nam = Integer.parseInt(parts[2]);
        }
        khachHangs.sort(new Comparator<KhachHang>() {
            @Override
            public int compare(KhachHang o1, KhachHang o2) {
               if(o1.nam != o2.nam){
                   return Integer.compare(o1.nam,o2.nam);
               }
                if(o1.thang != o2.thang){
                    return Integer.compare(o1.thang,o2.thang);
                }
                return Integer.compare(o1.ngay,o2.ngay);
            }
        });
        for(KhachHang khachHang : khachHangs){
            System.out.println(khachHang);
        }
    }
}
