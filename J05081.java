package model2;

import java.util.*;

class MatHang{
    public String ten,cai;
    public int ma, mua,ban,ln;

    public MatHang(int ma, String ten, String cai, int mua, int ban,int ln) {
        this.ma = ma;
        this.ten = ten;
        this.cai = cai;
        this.mua = mua;
        this.ban = ban;
        this.ln = ln;
    }
    public String toString(){
        return "MH0" + String.format("%02d",ma) + " " + ten + " " + cai + " " + mua +" " + ban + " " + ln;
    }
}
public class J05081 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<MatHang> matHangs = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ten = sc.nextLine();
            String cai = sc.nextLine();
            int mua = Integer.parseInt(sc.nextLine());
            int ban = Integer.parseInt(sc.nextLine());
            int ln = ban - mua;
            int ma = i+1;
            MatHang matHang = new MatHang(ma,ten,cai,mua,ban,ln);
            matHangs.add(matHang);
        }

        int id =0;
        matHangs.sort(new Comparator<MatHang>() {
            @Override
            public int compare(MatHang o1, MatHang o2) {
               if(o1.ln!=o2.ln){
                   return Integer.compare(o2.ln,o1.ln);
               }
               return Integer.compare(o1.ma,o2.ma);
            }
        });

        for(MatHang matHang:matHangs){
           // matHang.ma = ma++;
            System.out.println(matHang);
        }
    }
}
