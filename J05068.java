package model2;

import java.util.*;

class XangDau2{
    public String ma,hang;
    public long sl,dongia,thue,tien;

    public XangDau2(String ma, long sl) {
        this.ma = ma;
        this.sl = sl;
    }
    public String toString(){
        return ma + " " + hang + " " + dongia + " " + thue + " " + tien;
    }
}

public class J05068 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        List<XangDau2> xangDaus = new ArrayList<>();
        int n=Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            String s = sc.nextLine();
            String[] parts = s.split(" ");
            String ma = parts[0];
            long sl = Long.parseLong(parts[1]);

            xangDaus.add(new XangDau2(ma,sl));
        }

        for(XangDau2 xangDau : xangDaus){
            if(xangDau.ma.charAt(0)=='X'){
                xangDau.dongia = 128000;
                xangDau.thue = (long ) (xangDau.dongia * xangDau.sl * 0.03);

            }
            else  if(xangDau.ma.charAt(0)=='D'){
                xangDau.dongia = 11200;
                xangDau.thue = (long ) (xangDau.dongia * xangDau.sl * 0.035);
            }
            else if(xangDau.ma.charAt(0) == 'N'){
                xangDau.dongia = 9700;
                xangDau.thue =  (long) (xangDau.dongia * xangDau.sl * 0.02);
            }


            if(xangDau.ma.endsWith("BP")){
                xangDau.hang = "British Petro";
            }
            else  if(xangDau.ma.endsWith("ES")){
                xangDau.hang = "Esso";
            }
            else  if(xangDau.ma.endsWith("SH")){
                xangDau.hang ="Shell";
            }
            else  if(xangDau.ma.endsWith("CA")){
                xangDau.hang ="Castrol";
            }
            else if(xangDau.ma.endsWith("MO")){
                xangDau.hang = "Mobil";
            }
            else if(xangDau.ma.endsWith("TN")){
                xangDau.hang = "Trong Nuoc";
                xangDau.thue = 0;
            }
            xangDau.tien = (xangDau.dongia * (long) xangDau.sl + xangDau.thue);
        }
        xangDaus.sort(new Comparator<XangDau2>() {
            @Override
            public int compare(XangDau2 o1, XangDau2 o2) {
                return Long.compare(o2.tien,o1.tien);
            }
        });
        for(XangDau2 xangDau : xangDaus){
            System.out.println(xangDau);
        }
    }
}
