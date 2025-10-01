//package model2;
//
//import java.util.ArrayList;
//import java.util.*;
//
//
//class TienDien{
//    public String ma;
//    public int id,cu,moi,heso,tien,phu,tong;
//
//
//    public TienDien(int id,String ma, int cu, int moi) {
//        this.id = id;
//        this.ma = ma;
//        this.cu = cu;
//        this.moi = moi;
//    }
//
//    public String toString(){
//        return "KH" + String.format("%02d", id) + " " +  heso + " " + tien + " " + phu + " " + tong;
//    }
//}
//public class J05050 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = Integer.parseInt(sc.nextLine());
//        List<TienDien> tienDienList = new ArrayList<>();
//        for (int i = 0; i < n; i++) {
//            int id = i + 1;
//            String ma = sc.nextLine();
//            int cu = Integer.parseInt(sc.nextLine());
//            int moi = Integer.parseInt(sc.nextLine());
//
//            tienDienList.add(new TienDien(id, ma, cu, moi));
//
//        }
//        for (TienDien tienDien : tienDienList) {
//            if (tienDien.ma.equals("KD")) {
//                tienDien.heso = 3;
//            } else if (tienDien.ma.equals("NN")) {
//                tienDien.heso = 5;
//            } else if (tienDien.ma.equals("TT")) {
//                tienDien.heso = 4;
//            } else tienDien.heso = 2;
//
//        }
//        for (TienDien tienDien : tienDienList) {
//            tienDien.tien = (tienDien.moi - tienDien.cu) * tienDien.heso * 550;
//            if (tienDien.moi - tienDien.cu < 50) {
//                tienDien.phu = 0;
//            } else if (tienDien.moi - tienDien.cu >= 50 && tienDien.moi - tienDien.cu <= 100) {
//                tienDien.phu = (int) Math.round(tienDien.tien * 0.35);
//            } else tienDien.phu = (int) Math.round(tienDien.tien);
//
//            tienDien.tong = tienDien.tien + tienDien.phu;
//        }
//
//        for(TienDien tienDien : tienDienList){
//            System.out.println(tienDien);
//        }
//    }
//}



package model2;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.io.*;
import java.text.*;
//
class Electricity {
    static int id = 0;
    private String code = "KH", type;
    private long change, k, money, bonus, total;
    public Electricity(String type, long previous, long latest){
        id += 1;
        this.code += String.format("%02d", id);
        this.type = type;
        this.k = this.getK();
        this.change = latest - previous;
        this.money = this.change * this.k * 550;
        this.bonus = this.getBonus();
        this.total = this.money + this.bonus;
    }

    private long getK(){
        if(this.type.compareTo("KD") == 0) return 3;
        else if(this.type.compareTo("NN") == 0) return 5;
        else if(this.type.compareTo("TT") == 0) return 4;
        else return 2;
    }

    private long getBonus(){
        if(this.change < 50) return 0;
        else if(this.change >= 50&&this.change <= 100) return (long)Math.round((double)(this.money * 35) / 100);
        else return this.money;
    }

    @Override
    public String toString(){
        return this.code + " " + this.k + " " + this.money + " " + this.bonus + " " + this.total;
    }
}

public class J05050 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<Electricity> solve = new ArrayList<>();
        while(t-- > 0){
            solve.add(new Electricity(sc.nextLine(), Long.parseLong(sc.nextLine()), Long.parseLong(sc.nextLine())));
        }
        for(Electricity x: solve){
            System.out.println(x);
        }
    }

}