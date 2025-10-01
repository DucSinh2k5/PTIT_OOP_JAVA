package model2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class GiangVien{
    public String name,nganh;
    public int ma;
    public String ten;

    public GiangVien(int ma, String name, String nganh) {
        this.ma = ma;
        this.name = name;
        this.nganh = chuanhoanganh(nganh);

    }

    public String chuanhoanganh(String nganh){
        StringBuilder sb = new StringBuilder();
        String[] parts = nganh.split(" ");
        for(int i=0; i < parts.length; i++) {
            sb.append(parts[i].charAt(0));
        }
        //return sb.toString();
        return sb.toString().toUpperCase();
    }


    public String timten(String name){
        StringBuilder sb = new StringBuilder();
        String[] parts = name.split(" ");
        sb.append(parts[parts.length-1]);
        return sb.toString();
    }
    public String toString(){
        return "GV" + String.format("%02d",ma) + " "+ name + " " + nganh;
    }
}

public class J05025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<GiangVien> giangViens = new ArrayList<>();

        for(int i=0;i<n;i++){
            int id = i+1;
            String name =sc.nextLine();
            String nganh =sc.nextLine();

            giangViens.add(new GiangVien(id,name,nganh));
        }

        for(GiangVien giangVien : giangViens){
            giangVien.ten = giangVien.timten(giangVien.name);

        }
        giangViens.sort(new Comparator<GiangVien>() {
            @Override
            public int compare(GiangVien o1, GiangVien o2)
            {
                if(!o1.ten.equals(o2.ten)){
                    return o1.ten.compareTo(o2.ten);
                }
                return Integer.compare(o1.ma,o2.ma);
            }
        });

        for(GiangVien giangVien : giangViens){
            System.out.println(giangVien);
        }

    }
}