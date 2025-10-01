package model2;

import java.util.*;
class MatHang1{
    public int ma;
    public String ten,nhom;

    public double mua,ban,ln;

    public MatHang1(int ma, String ten, String nhom, double mua, double ban) {
        this.ma = ma;
        this.ten = ten;
        this.nhom = nhom;
        this.mua = mua;
        this.ban = ban;
    }

    public String toString(){
        return ma + " " + ten +" " + nhom + " " + String.format("%.2f",ln);
    }
}

public class J05010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<MatHang1> matHang1s = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            int id = i + 1;
            String name = sc.nextLine();
            String nhom = sc.nextLine();
            double mua = Double.parseDouble(sc.nextLine());
            double ban = Double.parseDouble(sc.nextLine());

            MatHang1 matHang1 = new MatHang1(id,name,nhom,mua,ban);
            matHang1s.add(matHang1);
        }
        for(MatHang1 matHang1:matHang1s){
            matHang1.ln = matHang1.ban - matHang1.mua;
        }
        matHang1s.sort(new Comparator<MatHang1>() {
            @Override
            public int compare(MatHang1 o1, MatHang1 o2) {
                return Double.compare(o2.ln,o1.ln);
            }
        });
        for(MatHang1 matHang1:matHang1s){
            System.out.println(matHang1);
        }

    }
}
