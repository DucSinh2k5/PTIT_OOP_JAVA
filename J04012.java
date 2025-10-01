package model2;


import java.util.*;

class NhanVien1{
    public String name,cv;
    public int luong,ngay, thuong,pc,tn;

    public NhanVien1(String name, String cv, int luong, int ngay) {
        this.name = name;
        this.cv = cv;
        this.luong = luong;
        this.ngay = ngay;
    }

    public String toString(){
        return "NV01" + " " + name +" " + luong + " " + thuong + " " + pc + " " + tn;
    }
}
public class J04012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int luong = Integer.parseInt(sc.nextLine());
        int ngay = Integer.parseInt(sc.nextLine());
        String cv = sc.nextLine();

        NhanVien1 nhanVien1 = new NhanVien1(name,cv,luong,ngay);

        nhanVien1.luong = nhanVien1.luong * nhanVien1.ngay;


        if(nhanVien1.ngay >=25) {
            nhanVien1.thuong = (int)(nhanVien1.luong * 0.2);

           // nhanVien1.luong =  (nhanVien1.luong + nhanVien1.thuong);

        }
        else if(nhanVien1.ngay >= 22 && nhanVien1.ngay <25) {
            nhanVien1.thuong = (int)(nhanVien1.luong * 0.1);
            //nhanVien1.luong = (int) (nhanVien1.luong + nhanVien1.thuong);
        }

        if(nhanVien1.cv.equals("GD")) nhanVien1.pc = 250000;
        else if(nhanVien1.cv.equals("PGD")) nhanVien1.pc = 200000;
        else if(nhanVien1.cv.equals("TP")) nhanVien1.pc = 180000;
        else nhanVien1.pc = 150000;

        nhanVien1.tn = nhanVien1.luong + nhanVien1.thuong + nhanVien1.pc;

        System.out.println(nhanVien1);
    }
}

