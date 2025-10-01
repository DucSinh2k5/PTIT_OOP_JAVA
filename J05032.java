package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Tuoi{
    public String name,ns;
    public int ngay,thang,nam;

    public Tuoi(String name, String ns, int ngay, int thang, int nam) {
        this.name = name;
        this.ns = ns;
        this.ngay = ngay;
        this.thang = thang;
        this.nam = nam;
    }

    public String toString(){
        return name;
    }

    public void chuanhoa(){
        String[] parts = ns.split("/");
        ngay = Integer.parseInt(parts[0]);
        thang =Integer.parseInt(parts[1]);
        nam = Integer.parseInt(parts[2]);
    }
}
public class J05032 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Tuoi> tuois = new ArrayList<>();
        for(int i=0;i<n;i++){
            String s = sc.nextLine();
            String[] parts = s.split(" ");

            String name = parts[0];
            String ns = parts[1];
            int ngay = 0,thang=0,nam=0;

            tuois.add(new Tuoi(name,ns,ngay,thang,nam));
        }
        for(Tuoi tuoi : tuois){
            tuoi.chuanhoa();
        }
        tuois.sort(new Comparator<Tuoi>() {
            @Override
            public int compare(Tuoi o1, Tuoi o2) {
                if(o1.nam != o2.nam){
                    return Integer.compare(o1.nam,o2.nam);
                }
                if(o1.thang != o2.thang){
                    return Integer.compare(o1.thang,o2.thang);
                }
                return Integer.compare(o1.ngay,o2.ngay);
            }
        });

        System.out.print(tuois.get(n-1) + "\n" + tuois.get(0) +"\n");

    }
}
