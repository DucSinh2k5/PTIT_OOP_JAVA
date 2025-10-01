package model2;


import java.util.Scanner;

class SinhVien{
    public String hovadem, xeploai,msv,ten,gt;
    public int tuoi;
    public double d1,d2,tong;

    public void setMsv(String msv) {
        this.msv = "D22DCCN" + msv;
    }
    public void input(){
        Scanner sc = new Scanner(System.in);
        String id = sc.nextLine();
        String hodem = sc.nextLine();
        String name = sc.nextLine();
        setMsv(id);
        hovadem=hodem;
        ten = name;
        while(sc.hasNext()){
            int tuoi = Integer.parseInt(sc.nextLine());
            if(tuoi < 18 || tuoi > 23){
                System.out.println("nhap sai");
                continue;
            }
            this.tuoi = tuoi;
            break;
        }
        String gioitinh = sc.nextLine().toLowerCase().trim();
        if(gioitinh.equals("true")) {
            gt = "nam";
        }
        else gt = "nu";

        while(sc.hasNext()){
            double d1 = Double.parseDouble(sc.nextLine());
            if(d1 < 0 || d1 > 10){
                System.out.println("nhap sai");
                continue;
            }
            double d2 = Double.parseDouble(sc.nextLine());
            if(d2 < 0 || d2 > 10){
                System.out.println("nhap sai");
                continue;
            }
            this.d1 = d1;
            this.d2 = d2;
            break;
        }


    }
    public String getHoVaTen(){
        StringBuilder sb = new StringBuilder();
        sb.append(hovadem).append(" ").append(ten);
        return sb.toString();
    }
    public void setDiem(double d1, double d2){
        this.tong = (d1 + d2*2)/3;
    }
    public String getXepLoai(){
        if(tong < 5){
            xeploai = "yeu";
        }
        else if(tong < 6.5) xeploai="trung binh";
        else if(tong<8) xeploai = "kha";
        else if(tong < 9) xeploai= "gioi";
        else xeploai = "xuat sac";
        return xeploai;
    }


    public void output(){
        System.out.println(msv + " " + getHoVaTen() +" " + tuoi + " " + gt + " " + String.format("%.1f",tong) +" " + getXepLoai());

    }


}
public class Test2 {
    public static void main(String[] args) {
        SinhVien s = new SinhVien();
        s.input();
        s.setDiem(4,8);
        s.output();
        System.out.println(s.getHoVaTen() + " " + s.getXepLoai());

    }

}
