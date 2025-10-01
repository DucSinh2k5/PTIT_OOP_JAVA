package model2;

import java.io.File;
import java.util.*;


class BangDiem{
    public String name;
    public double d1,d2,d3,tb;
    public int id, hang;

    public BangDiem(String name, double d1, double d2, double d3, int id) {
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
public class J07054 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<BangDiem> bangDiems = new ArrayList<>();

        for(int i=0;i<n;i++){
            bangDiems.add(new BangDiem(sc.nextLine(),Double.parseDouble(sc.nextLine()),Double.parseDouble(sc.nextLine()),Double.parseDouble(sc.nextLine()),i+1));
        }
      Set<Double> set1 = new HashSet<>();

        for(BangDiem bangDiem:bangDiems){
            bangDiem.tb = (bangDiem.d1 * 3 + bangDiem.d2 * 3 + bangDiem.d3 * 2) / 8.0;
            if(bangDiem.tb>10){
                bangDiem.tb = 10;
            }
            bangDiem.tb = Math.round(bangDiem.tb*100.0)/100.0;
        }

        bangDiems.sort(new Comparator<BangDiem>() {
            @Override
            public int compare(BangDiem o1, BangDiem o2) {
                if(o1.tb != o2.tb){
                    return Double.compare(o2.tb,o1.tb);
                }
                return Integer.compare(o1.id,o2.id);
            }
        });
        bangDiems.get(0).hang = 1;
        for(int i=1;i<n;i++){
            if(Double.compare(bangDiems.get(i).tb, bangDiems.get(i-1).tb) == 0){
                bangDiems.get(i).hang = bangDiems.get(i-1).hang;
            } else {
                bangDiems.get(i).hang = i+1;
            }
        }
        for(BangDiem bangDiem:bangDiems){
            System.out.println(bangDiem);
        }
    }
}
