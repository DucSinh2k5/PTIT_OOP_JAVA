package model2;

import java.util.*;
import java.io.*;

class LoaiPhong implements Comparable<LoaiPhong> {
    public String ma,name;
    public int gia;
    public double phi;
    public String parts;


    public LoaiPhong(String parts) {

        String[] phan = parts.split(" ");
        this.ma = phan[0];
        this.name = phan[1];
        this.gia = Integer.parseInt(phan[2]);
        this.phi = Double.parseDouble(phan[3]);
    }

    @Override
    public int compareTo(LoaiPhong o) {
        return name.compareTo(o.name);
    }
    public String toString(){
        return  ma + " " + name + " " + gia + " " + phi;
    }

}
public class J07045 {
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
    }
}
