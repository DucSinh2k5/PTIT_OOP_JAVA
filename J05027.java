package model2;

import java.beans.PropertyVetoException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;


class GiangVien3{
    public String name,nganh;
    public int ma;
    public boolean check;
    public String ten;
    public GiangVien3(int ma,String name, String nganh,String ten) {
        this.ma = ma;
        this.name = name;
        this.nganh = chuanhoanganh(nganh);
        this.ten = name.toUpperCase();

    }

    public String chuanhoanganh(String nganh){
        StringBuilder sb = new StringBuilder();
        String[] parts = nganh.split(" ");
        for(int i=0;i< parts.length;i++){
            sb.append(parts[i].charAt(0));
        }
        return sb.toString().toUpperCase();
    }
    public String toString(){
        return "GV" + String.format("%02d", ma) + " " + name + " " + nganh;

    }

    public boolean check(String x){
        String[] parts = ten.split(" ");
        for(int i=0;i<parts.length;i++){
            if(parts[i].contains(x)){
                return true;
            }
        }
        return false;
    }
}
public class J05027 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        List<GiangVien3> giangVien3s = new ArrayList<>();
        for(int i=0;i<t;i++){
            int id =  i+1;
            String name = sc.nextLine();
            String nganh = sc.nextLine();
            String ten = "";

            giangVien3s.add(new GiangVien3(id,name,nganh,ten));

        }
        int q = Integer.parseInt(sc.nextLine());

        while(q-- > 0){
            String s = sc.nextLine();
//            String[] parts = s.split(" ");
//            StringBuilder sb = new StringBuilder();
//
//            for(int i=0;i<parts.length;i++){
//                sb.append(parts[i].charAt(0));
//            }
//            String x = sb.toString().toUpperCase();
            System.out.println("DANH SACH GIANG VIEN THEO TU KHOA " + s + ":");

            for(GiangVien3 giangVien3 : giangVien3s){
                if(giangVien3.check(s.toUpperCase())){
                    System.out.println(giangVien3);
                }
            }
        }
    }
}
