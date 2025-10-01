package model2;

import java.util.*;


class DiemDanh{
    public String ma,ten,lop,kq="";
    public int diem;

    public DiemDanh(String ma, String ten, String lop, int diem) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.diem = diem;
    }

    public String toString(){
        return ma + " " + ten + " " + lop + " " + diem + " " + kq;
    }

}
public class J05074 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<DiemDanh> diemDanhs = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            int diem = 10;
            diemDanhs.add(new DiemDanh(ma, ten, lop, diem));
        }
        Map<String, String> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String s = sc.nextLine();
            String[] parts = s.split(" ");
            String id = parts[0];
            String nghi = parts[1];

            for (DiemDanh diemDanh : diemDanhs) {
                if (diemDanh.ma.equals(id)) {
                    for (int j = 0; j < nghi.length(); j++) {
                        if (nghi.charAt(j) == 'x') {
                            continue;
                        } else if (nghi.charAt(j) == 'v') {
                            diemDanh.diem -= 2;
                        } else if (nghi.charAt(j) == 'm') {
                            diemDanh.diem -= 1;
                        }
                        if (diemDanh.diem <= 0) {
                            diemDanh.diem = 0;
                            diemDanh.kq = "KDDK";
                            break;
                        }
                    }
                }
            }
        }
        for (DiemDanh diemDanh : diemDanhs) {
            System.out.println(diemDanh);
        }
    }

}
