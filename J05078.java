package model2;

import java.util.*;

class TinhLuong1{
    public String ma,name,nhom;
    public int luong,ngay, tien,heso;

    public TinhLuong1(String ma, String name, int luong, int ngay) {
        this.ma = ma;
        this.name = name;
        this.luong = luong;
        this.ngay = ngay;
    }
    public String toString(){
        return ma + " " + name + " " + tien * 1000;
    }
}
public class J05078 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Map<String, String> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            String[] parts = sc.nextLine().split(" ");
            String id = parts[0];
            StringBuilder sb =new StringBuilder();
            for(int j=1;j<parts.length;j++){
                sb.append(parts[j]);
                if(j<parts.length-1)  sb.append(" ");
            }
            String tendd =  sb.toString();
            mp.put(id,tendd);
        }

        int m =Integer.parseInt(sc.nextLine());
        List<TinhLuong1> tinhLuongs = new ArrayList<>();
        for(int i=0;i<m;i++){
            String ma = sc.nextLine();
            String name = sc.nextLine();
            int luong = Integer.parseInt(sc.nextLine());
            int ngay =  Integer.parseInt(sc.nextLine());

            tinhLuongs.add(new TinhLuong1(ma,name,luong,ngay));
        }
        String s = sc.nextLine();

        for(TinhLuong1 tinhLuong: tinhLuongs){
            String x = tinhLuong.ma.substring(3);
            if(mp.containsKey(x)){
                tinhLuong.nhom = mp.get(x);
            }
            if(tinhLuong.ma.charAt(0)=='A'){
                int k = Integer.parseInt(tinhLuong.ma.substring(1,3));
                if(k >= 1 &&k<=3 ){
                    tinhLuong.heso = 10;
                }
                else if(k >= 4 &&k<=8 ){
                    tinhLuong.heso = 12;
                }
                else if(k >= 9 &&k<=15 ){
                    tinhLuong.heso = 14;
                }
                else if(k >= 16){
                    tinhLuong.heso =20;
                }
            }
            else if(tinhLuong.ma.charAt(0)=='B'){
                int k = Integer.parseInt(tinhLuong.ma.substring(1,3));
                if(k >= 1 &&k<=3 ){
                    tinhLuong.heso = 10;
                }
                else if(k >= 4 &&k<=8 ){
                    tinhLuong.heso = 11;
                }
                else if(k >= 9 &&k<=15 ){
                    tinhLuong.heso = 13;
                }
                else if(k >= 16){
                    tinhLuong.heso =16;
                }
            }
            else if(tinhLuong.ma.charAt(0)=='C'){
                int k = Integer.parseInt(tinhLuong.ma.substring(1,3));
                if(k >= 1 &&k<=3 ){
                    tinhLuong.heso = 9;
                }
                else if(k >= 4 &&k<=8 ){
                    tinhLuong.heso = 10;
                }
                else if(k >= 9 &&k<=15 ){
                    tinhLuong.heso = 12;
                }
                else if(k >= 16){
                    tinhLuong.heso =14;
                }
            }
            else if(tinhLuong.ma.charAt(0)=='D'){
                int k = Integer.parseInt(tinhLuong.ma.substring(1,3));
                if(k >= 1 &&k<=3 ){
                    tinhLuong.heso = 8;
                }
                else if(k >= 4 &&k<=8 ){
                    tinhLuong.heso = 9;
                }
                else if(k >= 9 &&k<=15 ){
                    tinhLuong.heso = 11;
                }
                else if(k >= 16){
                    tinhLuong.heso =13;
                }
            }
            tinhLuong.tien = tinhLuong.luong * tinhLuong.ngay * tinhLuong.heso;

        }
        String x ="";
        if(mp.containsKey(s)){
            x = mp.get(s);
        }
        System.out.println("Bang luong phong " + x + ":");
        for(TinhLuong1 tinhLuong1 :tinhLuongs){
            if(tinhLuong1.nhom.equals(x)){
                System.out.println(tinhLuong1);
            }
        }


    }
}
