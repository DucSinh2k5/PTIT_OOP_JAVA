package model2;

import java.util.ArrayList;
import java.util.*;


class TienDien1{
    public String ma;
    public int id,cu,moi,heso,tien,phu,tong;


    public TienDien1(int id,String ma, int cu, int moi) {
        this.id = id;
        this.ma = ma;
        this.cu = cu;
        this.moi = moi;
    }

    public String toString(){
        return "KH" + String.format("%02d", id) + " " +  heso + " " + tien + " " + phu + " " + tong;
    }
}
public class J05051{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        List<TienDien1> tienDienList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int id = i + 1;
            String ma = sc.nextLine();
            int cu = Integer.parseInt(sc.nextLine());
            int moi = Integer.parseInt(sc.nextLine());

            tienDienList.add(new TienDien1(id, ma, cu, moi));

        }
        for (TienDien1 tienDien : tienDienList) {
            if (tienDien.ma.equals("KD")) {
                tienDien.heso = 3;
            } else if (tienDien.ma.equals("NN")) {
                tienDien.heso = 5;
            } else if (tienDien.ma.equals("TT")) {
                tienDien.heso = 4;
            } else tienDien.heso = 2;

        }
        for (TienDien1 tienDien : tienDienList) {
            tienDien.tien = (tienDien.moi - tienDien.cu) * tienDien.heso * 550;
            if (tienDien.moi - tienDien.cu < 50) {
                tienDien.phu = 0;
            } else if (tienDien.moi - tienDien.cu >= 50 && tienDien.moi - tienDien.cu <= 100) {
                tienDien.phu = (int) Math.round(tienDien.tien * 0.35);
            } else tienDien.phu = (int) Math.round(tienDien.tien);

            tienDien.tong = tienDien.tien + tienDien.phu;
        }
        tienDienList.sort(new Comparator<TienDien1>() {
            @Override
            public int compare(TienDien1 o1, TienDien1 o2) {
                return Integer.compare(o2.tong,o1.tong);
            }
        });
        for(TienDien1 tienDien : tienDienList){
            System.out.println(tienDien);
        }
    }
}
