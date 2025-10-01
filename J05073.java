package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class GiaBan{
    public String ma;
    public int sl,dongia;
    public double thue,vc,tong;

    public GiaBan(String ma, int sl, int dongia) {
        this.ma = ma;
        this.sl = sl;
        this.dongia = dongia;
    }
    public String toString(){
        return ma + " "   + String.format("%.2f",tong);


    }
}
public class J05073 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<GiaBan> giaBans =new ArrayList<>();
        for(int i=0;i<n;i++){
            String[] parts = sc.nextLine().split(" ");
            giaBans.add(new GiaBan(parts[0],Integer.parseInt(parts[1]),Integer.parseInt(parts[2])));
        }
        for(GiaBan giaBan : giaBans)
        {
            if(giaBan.ma.startsWith("T"))
            {
                giaBan.thue =  0.29;
                giaBan.vc = 0.04;
            }
            else  if(giaBan.ma.startsWith("C"))
            {
                giaBan.thue =  0.10;
                giaBan.vc = 0.03;
            }
            else  if(giaBan.ma.startsWith("D"))
            {
                giaBan.thue =  0.08;
                giaBan.vc = 0.025;
            }
            else  if(giaBan.ma.startsWith("M"))
            {
                giaBan.thue =  0.02;
                giaBan.vc = 0.005;
            }
            if(giaBan.ma.endsWith("C"))
                giaBan.thue = (double)giaBan.thue * 0.95;
            giaBan.tong = (((giaBan.sl * giaBan.dongia) + ((giaBan.sl * giaBan.dongia) * giaBan.thue) + ((giaBan.sl * giaBan.dongia) * giaBan.vc)) * 1.2)/giaBan.dongia;
        }
        for(GiaBan giaBan:giaBans)
        {
            System.out.println(giaBan);
        }

    }
}
