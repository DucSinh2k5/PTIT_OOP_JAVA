package model2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class TuyenSinh3{

    public String name,dtoc,ma,kq;
    public double diem,ut;
    public int id;

    public TuyenSinh3(int id,String name, String dtoc, String ma, double diem) {
        this.id = id;
        this.name = chuanhoaTen(name);
        this.dtoc = dtoc;
        this.ma = ma;
        this.diem = diem;
    }
    public String chuanhoaTen(String name){
        name = name.trim().toLowerCase();
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String w :parts){
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }
    public String toString(){
        return "TS" + String.format("%02d",id) + " " + name + " " + String.format("%.1f",diem) + " " + kq;

    }
}
public class J07057 {
    public static void main(String[] args)throws  Exception {
        Scanner sc = new Scanner(new File("THISINH.in"));

        int n =Integer.parseInt(sc.nextLine());
        List<TuyenSinh3> tuyenSinh3s = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i+1;
            String name =sc.nextLine();
            double diem = Double.parseDouble(sc.nextLine());
            String dtoc = sc.nextLine();
            String ma = sc.nextLine();

            tuyenSinh3s.add(new TuyenSinh3(id,name,dtoc,ma,diem));
        }

        for(TuyenSinh3 tuyenSinh3 : tuyenSinh3s){
            if(tuyenSinh3.ma.equals("1")){
                tuyenSinh3.ut = 1.5;
            }
            else if(tuyenSinh3.ma.equals("2")){
                tuyenSinh3.ut = 1;
            }
            else if(tuyenSinh3.ma.equals("3")){
                tuyenSinh3.ut = 0;
            }
            if(!tuyenSinh3.dtoc.equals("Kinh")){
                tuyenSinh3.ut+=1.5;
            }
            tuyenSinh3.diem += tuyenSinh3.ut;
            if(tuyenSinh3.diem >= 20.5){
                tuyenSinh3.kq = "Do";
            }
            else tuyenSinh3.kq = "Truot";
        }
        tuyenSinh3s.sort(new Comparator<TuyenSinh3>() {
            @Override
            public int compare(TuyenSinh3 o1, TuyenSinh3 o2) {
               if(o1.diem != o2.diem){
                   return Double.compare(o2.diem,o1.diem);
               }
               return Integer.compare(o1.id,o2.id);
            }
        });
        for(TuyenSinh3 tuyenSinh3:tuyenSinh3s){
            System.out.println(tuyenSinh3);
        }

    }
}
