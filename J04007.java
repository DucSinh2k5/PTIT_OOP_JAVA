package model2;
import java.util.*;

class NhanVien{
    public String name,gt,ns,dc,mst,nkhd;

    public NhanVien(String name, String gt, String ns, String dc, String mst, String nkhd) {
        this.name = name;
        this.gt = gt;
        this.ns = chuanhoans(ns);
        this.dc = dc;
        this.mst = mst;
        this.nkhd = chuanhoans(nkhd);
    }
    public String toString(){
        return "00001" + " " + name + " "+gt+" "+  ns + " " + dc +" " + mst +" "+ nkhd;
    }
    public String chuanhoans(String ns){
        String[] parts = ns.split("/");
        int h = Integer.parseInt(parts[0]);
        int p = Integer.parseInt(parts[1]);
        int s = Integer.parseInt(parts[2]);
        return String.format("%02d/%02d/%04d",h,p,s);
    }
}
public class J04007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name =sc.nextLine();
        String gt =sc.nextLine();
        String ns =sc.nextLine();
        String dc =sc.nextLine();
        String mst =sc.nextLine();
        String nkhd =sc.nextLine();

        NhanVien nhanVien = new NhanVien(name,gt,ns,dc,mst,nkhd);
        System.out.println(nhanVien);
    }
}
