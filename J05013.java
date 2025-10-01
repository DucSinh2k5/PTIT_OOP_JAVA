package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

class TuyenDung{
    public String name,kq;
    public int id;
    public double lt,th,tb;

    public TuyenDung(String name, int id, double lt, double th) {
        this.name = name;
        this.id = id;
        this.lt = lt;
        this.th = th;
    }

    public String toString(){
        return "TS" + String.format("%02d", id) + " " + name + " " + String.format("%.2f",tb) + " " + kq;
    }
}

public class J05013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<TuyenDung> tuyenDungs = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i+1;
            String name = sc.nextLine();
            double lt = Double.parseDouble(sc.nextLine());
            double th = Double.parseDouble(sc.nextLine());
            tuyenDungs.add(new TuyenDung(name,id,lt,th));


        }
        for(TuyenDung tuyenDung : tuyenDungs){
            if(tuyenDung.lt > 10){
                tuyenDung.lt /=10;
            }
            if(tuyenDung.th > 10){
                tuyenDung.th /= 10;
            }
            tuyenDung.tb = (tuyenDung.lt + tuyenDung.th) / 2;
            if(tuyenDung.tb < 5) tuyenDung.kq = "TRUOT";
            else if(tuyenDung.tb >= 5  &&tuyenDung.tb < 8 ) tuyenDung.kq = "CAN NHAC";
            else if(tuyenDung.tb >= 8  &&tuyenDung.tb <= 9.5 ) tuyenDung.kq = "DAT";
            else tuyenDung.kq = "XUAT SAC";
        }
        tuyenDungs.sort(new Comparator<TuyenDung>() {
            @Override
            public int compare(TuyenDung o1, TuyenDung o2) {
                return Double.compare(o2.tb,o1.tb);
            }
        });
        for(TuyenDung tuyenDung : tuyenDungs){
            System.out.println(tuyenDung);
        }

    }
}
