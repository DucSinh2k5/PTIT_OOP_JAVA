package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class GiangVien2{
    public String name,nganh;
    public int ma;

    public GiangVien2(int ma,String name, String nganh) {
        this.ma = ma;
        this.name = name;
        this.nganh = chuanhoanganh(nganh);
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
}
public class J05026 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        List<GiangVien2> giangVien2s = new ArrayList<>();
        for(int i=0;i<t;i++){
            int id =  i+1;
            String name = sc.nextLine();
            String nganh = sc.nextLine();

            giangVien2s.add(new GiangVien2(id,name,nganh));

        }
        int q = Integer.parseInt(sc.nextLine());

        while(q-- > 0){
            String s = sc.nextLine();
            String[] parts = s.split(" ");
            StringBuilder sb = new StringBuilder();

            for(int i=0;i<parts.length;i++){
                sb.append(parts[i].charAt(0));
            }
            String x = sb.toString().toUpperCase();
            System.out.println("DANH SACH GIANG VIEN BO MON " + x + ":");
            for(GiangVien2 giangVien2 : giangVien2s){
                if(giangVien2.nganh.equals(x)){
                    System.out.println(giangVien2);
                }
            }
        }
    }
}
