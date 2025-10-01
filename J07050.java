package model2;

import java.io.File;
import java.util.*;
class MatHang2{
    public int ma;
    public String ten,nhom;

    public double mua,ban,ln;

    public MatHang2(int ma, String ten, String nhom, double mua, double ban) {
        this.ma = ma;
        this.ten = ten;
        this.nhom = nhom;
        this.mua = mua;
        this.ban = ban;
    }

    public String toString(){
        return "MH" + String.format("%02d",ma) + " " + ten +" " + nhom + " " + String.format("%.2f",ln);
    }
}

public class J07050 {
    public static void main(String[] args)throws Exception {
        Scanner sc = new Scanner(new File("MATHANG.in"));
        List<MatHang2> matHang1s = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            int id = i + 1;
            String name = sc.nextLine();
            String nhom = sc.nextLine();
            double mua = Double.parseDouble(sc.nextLine());
            double ban = Double.parseDouble(sc.nextLine());

            MatHang2 matHang1 = new MatHang2(id,name,nhom,mua,ban);
            matHang1s.add(matHang1);
        }
        for(MatHang2 matHang1:matHang1s){
            matHang1.ln = matHang1.ban - matHang1.mua;
        }
        matHang1s.sort(new Comparator<MatHang2>() {
            @Override
            public int compare(MatHang2 o1, MatHang2 o2) {
                return Double.compare(o2.ln,o1.ln);
            }
        });
        for(MatHang2 matHang1:matHang1s){
            System.out.println(matHang1);
        }

    }
}
