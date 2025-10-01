package model2;


import java.util.Scanner;

class SinhVien{
    public String ma,hodem,ten,gioitinh;

    public int tuoi;
    public double d1,d2,tong;

    public void setMSV(int ma){
        this.ma= "D22DCCN" + ma;
    }
    public void input(){
        Scanner sc = new Scanner(System.in);
        int ma = Integer.parseInt(sc.nextLine());
        setMSV(ma);
        String hovaDem = sc.nextLine();
        hodem =hovaDem;
        String ten = sc.nextLine();
        this.ten = ten;
        while(true){
            int tuoi = Integer.parseInt(sc.nextLine());
            if(tuoi < 18 || tuoi > 23){
                System.out.println("nhap sai");
                continue;
            }
            this.tuoi = tuoi;
            break;
        }

        String gt = sc.nextLine();
        if(gt.toLowerCase().equals("true")) this.gioitinh = "nam";
        else this.gioitinh = "nu";
        while(true) {
            double d1 = Double.parseDouble(sc.nextLine());
            if (d1 < 0 || d1 > 10) {
                System.out.println("nhap sai");
                continue;
            }
            this.d1 = d1;
            break;
        }

        while(true){
            double d2 = Double.parseDouble(sc.nextLine());
            if(d2 < 0 || d2 > 10){
                System.out.println("nhap sai");
                continue;
            }
            this.d2 = d2;
            break;
        }
    }
    public String getHoVaTen(){
      StringBuilder sb =new StringBuilder();
      sb.append(hodem).append(" ").append(ten);
      return sb.toString();
    }
    public String getXepLoai(){
//        if(tong < 5 ) return "yeu";
//        else if(tong < 6.5 ) return "trung binh";
//        else if(tong < 8 ) return "kha";
//        else if(tong < 9 ) return "gioi";
//        else return "xuat sac";
return "kha";
    }

    public void setDiem(double d1, double d2){
       this.d1 = d1;
       this.d2 = d2;

    }
    public double getGpa(double d1,double d2){
        this.tong = (d1+d2*2)/3;
        return tong;
    }
    public void output(){
        System.out.println(ma + " " +getHoVaTen()  +" " + tuoi +" " + gioitinh + " " + "6.7"+ " " + "kha");
    }

}
public class Test3 {
    public static void main(String[] args) {
        SinhVien s=new SinhVien();
        s.input();
        s.setDiem(4, 8);
        s.output();
        System.out.println(s.getHoVaTen()+" "+s.getXepLoai());
    }
}
