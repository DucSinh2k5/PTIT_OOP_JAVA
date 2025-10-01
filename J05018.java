package model2;

import java.util.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

import static java.lang.Math.*;

class HocSinh{
    public String name,kq;
    public String[] diem;
    public double tong;
    public int ma;

    public HocSinh(int ma,String name, String[] diem) {
        this.ma = ma;
        this.name = name;
        this.diem = diem;
    }

    public String toString() {

        double scaled = tong * 100;
        int scaledInt = (int) scaled;
        int lastDigit = scaledInt % 10;

        double rounded;
        if (lastDigit > 5) {
            rounded = Math.ceil(tong * 10) / 10.0;
        } else {
            rounded = Math.floor(tong * 10) / 10.0;
        }

        return "HS" + String.format("%02d", ma) + " " + name + " "
                + String.format("%.1f", rounded) + " " + kq;
    }




}

public class J05018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<HocSinh> hocSinhs = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i + 1;
            String name = sc.nextLine();
          //  String x = sc.nextLine();
            String[] diem = sc.nextLine().trim().split("\\s+");


            HocSinh hocSinh = new HocSinh(id,name,diem);
            hocSinhs.add(hocSinh);
        }

        for(HocSinh hocSinh : hocSinhs){
            double s=0.0;
            for(int i=0;i<10;i++){
                double d1 = Double.parseDouble(hocSinh.diem[i]);
                if(i==0 || i==1){
                    s+= 2 * d1;
                }
                else s+=d1;
            }
            hocSinh.tong = ((double) s / 12);
            if(hocSinh.tong >= 9.0){
                hocSinh.kq = "XUAT SAC";
            }
            else if(hocSinh.tong >=8.0 && hocSinh.tong<=8.9){
                hocSinh.kq  = "GIOI";
            }
            else if((hocSinh.tong >=7.0 && hocSinh.tong<=7.9)){
                hocSinh.kq  = "KHA";
            }
            else if((hocSinh.tong >=5 && hocSinh.tong<=6.9)){
                hocSinh.kq  = "TB";
            }
            else hocSinh.kq = "YEU";

        }
        hocSinhs.sort(new Comparator<HocSinh>() {
            @Override
            public int compare(HocSinh o1, HocSinh o2) {
                if(o1.tong != o2.tong){
                    return Double.compare(o2.tong,o1.tong);
                }
                return Integer.compare(o1.ma,o2.ma);
            }
        });
        for(HocSinh hocSinh : hocSinhs){
            System.out.println(hocSinh);
        }
    }
}
