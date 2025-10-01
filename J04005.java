package model2;

import java.util.*;
class Thisinh{
    public String name,ns;
    public double d1,d2,d3,td;

    public Thisinh(String name, String ns, double d1, double d2, double d3) {
        this.name = name;
        this.ns = ns;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }
    public String toString(){
        return name + " " + ns + " " + String.format("%.1f",td);
    }

//    public String chuanhoans(String ns){
//        String[] parts = ns.split("/");
//        int h = Integer.parseInt(parts[0]);
//        int p = Integer.parseInt(parts[1]);
//        int s = Integer.parseInt(parts[2]);
//        return String.format("%02/%02d/%02d",h,p,s);
//    }
}


public class J04005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String ns = sc.nextLine();
        double d1 = Double.parseDouble(sc.nextLine());
        double d2 = Double.parseDouble(sc.nextLine());
        double d3 = Double.parseDouble(sc.nextLine());


        Thisinh thisinh = new Thisinh(name,ns,d1,d2,d3);

        thisinh.td = thisinh.d1 + thisinh.d2+thisinh.d3;

        System.out.println(thisinh);
    }
}

