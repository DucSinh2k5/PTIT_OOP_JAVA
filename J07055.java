package model2;

import java.io.File;
import java.util.*;


class BangDiem2{
    public String name,hang;
    public double d1,d2,d3,tb;
    public int id;

    public BangDiem2(String name, double d1, double d2, double d3, int id) {
        this.name = chuanhoaTen(name);
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
        this.id = id;
    }

    public String chuanhoaTen(String name){
        name = name.trim().toLowerCase();
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String w :parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }
    //    public String chuanhoadiem(double diem){
//        return Stri
//    }
    public String toString(){
        return "SV"+String.format("%02d",id)+ " " + name + " "  + String.format("%.2f",tb) + " " + hang;
    }
}
public class J07055 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<BangDiem2> bangDiems = new ArrayList<>();

        for(int i=0;i<n;i++){
            bangDiems.add(new BangDiem2(sc.nextLine(),Double.parseDouble(sc.nextLine()),Double.parseDouble(sc.nextLine()),Double.parseDouble(sc.nextLine()),i+1));
        }
        Set<Double> set1 = new HashSet<>();

        for(BangDiem2 bangDiem:bangDiems){
           bangDiem.tb = bangDiem.d1 * 0.25 + bangDiem.d2 * 0.35 + bangDiem.d3 * 0.4;
           if(bangDiem.tb < 5){
               bangDiem.hang = "KEM";
           }
           else   if(bangDiem.tb < 6.5){
               bangDiem.hang = "TRUNG BINH";
           }
           else if(bangDiem.tb < 8){
            bangDiem.hang = "KHA";
           }
           else bangDiem.hang = "GIOI";

    }

        bangDiems.sort(new Comparator<BangDiem2>() {
            @Override
            public int compare(BangDiem2 o1, BangDiem2 o2) {
                if(o1.tb != o2.tb){
                    return Double.compare(o2.tb,o1.tb);
                }
                return Integer.compare(o1.id,o2.id);
            }
        });

        for(BangDiem2 bangDiem:bangDiems){
            System.out.println(bangDiem);
        }
    }
}
