package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class TrungTuyen{
    public String ma,name,kq;
    public Double d1,d2,d3,tong,ut;

    public TrungTuyen(String ma, String name, Double d1, Double d2, Double d3) {
        this.ma = ma;
        this.name = name;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }

    public String chuanhoa(double s){
        if(s == (int)s){
            return String.format("%.0f",s);
        }
        else return String.format("%.1f",s);
    }

    public String toString(){
        return ma + " " + name + " " + chuanhoa(ut) +" " + chuanhoa(tong) + " " + kq;
    }
}

public class J05059 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n =Integer.parseInt(sc.nextLine());
        List<TrungTuyen> trungTuyens = new ArrayList<>();

        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            double d1 =Double.parseDouble(sc.nextLine());
            double d2 =Double.parseDouble(sc.nextLine());
            double d3 =Double.parseDouble(sc.nextLine());
            trungTuyens.add(new TrungTuyen(ma,name,d1,d2,d3));
        }
        int chitieu = Integer.parseInt(sc.nextLine());
        for(TrungTuyen trungTuyen: trungTuyens){
            String s = trungTuyen.ma.substring(0,3);
            if(s.equals("KV1")){
                trungTuyen.ut = 0.5;
            }
            else if(s.equals("KV2")){
                trungTuyen.ut = 1.0;
            }
            else trungTuyen.ut = 2.5;
            trungTuyen.tong = trungTuyen.d1 * 2 + trungTuyen.d2+trungTuyen.d3 + trungTuyen.ut;

        }
        trungTuyens.sort(new Comparator<TrungTuyen>() {
            @Override
            public int compare(TrungTuyen o1, TrungTuyen o2) {
                if(o1.tong != o2.tong){
                    return Double.compare(o2.tong,o1.tong);
                }
                return o1.ma.compareTo(o2.ma);
            }
        });
        double diemchuan = 0.0;
        for(int i=0;i<n;i++){
            if(chitieu==i+1){
                diemchuan = trungTuyens.get(i).tong;
                break;
            }
        }
        System.out.println(String.format("%.1f",diemchuan));
        for(TrungTuyen trungTuyen:trungTuyens){
            if(trungTuyen.tong >= diemchuan){
                trungTuyen.kq = "TRUNG TUYEN";
            }
            else trungTuyen.kq = "TRUOT";
            System.out.println(trungTuyen);
        }

    }
}
