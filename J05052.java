package model2;


import java.util.*;

class DonHang{
    public String ten,ma,stt;
    public int dongia,sl,giam,tien;

    public DonHang(String ten, String ma, int dongia, int sl) {
        this.ten = ten;
        this.ma = ma;
        this.dongia = dongia;
        this.sl = sl;
    }
    public String toString(){
        return ten + " " + ma + " " + stt + " " + giam +" " + tien;
    }
}
public class J05052 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<DonHang> donHangs = new ArrayList<>();
        int n =Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            String ten = sc.nextLine();
            String ma =sc.nextLine();
            int dongia = Integer.parseInt(sc.nextLine());
            int sl = Integer.parseInt(sc.nextLine());

            donHangs.add(new DonHang(ten,ma,dongia,sl));
        }

        for(DonHang donHang : donHangs){
            StringBuilder sbstt = new StringBuilder();
            for(int i=1;i<4;i++){
                sbstt.append(donHang.ma.charAt(i));
            }
            donHang.stt = sbstt.toString();
            if(donHang.ma.charAt(donHang.ma.length()-1)=='1'){
                donHang.giam = (int) (donHang.dongia * donHang.sl * 0.5);
            }
            else donHang.giam = (int) (donHang.dongia * donHang.sl * 0.3);
            donHang.tien = donHang.dongia * donHang.sl - donHang.giam;

        }
        for(DonHang donHang : donHangs){
            System.out.println(donHang);
        }
    }

}


