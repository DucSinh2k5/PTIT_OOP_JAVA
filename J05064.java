package model2;


import java.util.*;

class ThuNhap{
    public String ma,ten;
    public int luong,pc,heso,tong;

    public ThuNhap(String ma, String ten, int luong) {
        this.ma = ma;
        this.ten = ten;
        this.luong = luong;
    }

    public String toString(){
        return ma + " " + ten + " " + heso + " " + pc + " " + tong;
    }
}
public class J05064 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<ThuNhap> thuNhaps = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0;i<n;i++){
            String ma= sc.nextLine();
            String ten = sc.nextLine();
            int luong = Integer.parseInt(sc.nextLine());

            thuNhaps.add(new ThuNhap(ma,ten,luong));

        }
        Map<String,Integer> mp = new HashMap<>();

        for(ThuNhap thuNhap : thuNhaps) {
            StringBuilder sb =new StringBuilder();
            String s = thuNhap.ma.substring(0,2);

            if(s.equals("HT")){
                thuNhap.pc = 2000000;
            }
            if(s.equals("HP")){
                thuNhap.pc =900000;
            }

            thuNhap.heso = Integer.parseInt(thuNhap.ma.substring(2));

            if(s.equals("GV")){
                thuNhap.pc = 500000;
            }
            thuNhap.tong = thuNhap.luong * thuNhap.heso + thuNhap.pc;
        }
        int c=0,d=0;
        for(ThuNhap thuNhap:thuNhaps){
            if(thuNhap.ma.substring(0,2).equals("HT")) c++;

            if(thuNhap.ma.substring(0,2).equals("HT") && c>1) {
                continue;
               // System.out.println(thuNhap.ma.substring(0,2));
            }
            if(thuNhap.ma.substring(0,2).equals("HP")) d++;
            if(thuNhap.ma.substring(0,2).equals("HP") && d>2) {
                continue;
            }
            else System.out.println(thuNhap);
        }
    }

}
