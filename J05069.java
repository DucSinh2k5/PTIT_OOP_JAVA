package model2;

import java.util.*;

class BongDa{
    public String ma,ten,id;
    public int gia,tien,sl;

    public BongDa(String ma, String ten, int gia) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
    }
    public String toString(){
        return id + " " + ten + " " + tien;
    }

}

public class J05069 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =Integer.parseInt(sc.nextLine());
        List<BongDa> bongDas = new ArrayList<>();
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            int gia = Integer.parseInt(sc.nextLine());

            bongDas.add(new BongDa(ma,ten,gia));

        }
        int q = Integer.parseInt(sc.nextLine());
        Map<String,Integer> mp = new HashMap<>();
        while(q-- > 0){
            String[] parts = sc.nextLine().split(" ");
            String max = parts[0];
            int sl = Integer.parseInt(parts[1]);
            mp.put(max,sl);

            String y = max.substring(1, 3);
        for(BongDa bongDa : bongDas) {
            String x = bongDa.ma;
                if (x.equals(y)) {
                    bongDa.id = max;
                    bongDa.sl = sl;
                    bongDa.tien = sl * bongDa.gia;
                //    System.out.println(bongDa);
                }
            }
        }
        bongDas.sort(new Comparator<BongDa>() {
            @Override
            public int compare(BongDa o1, BongDa o2) {
                if(o1.tien != o2.tien){
                    return Integer.compare(o2.tien,o1.tien);
                }
                return o1.ten.compareTo(o2.ten);
            }
        });
        for (BongDa bongDa:bongDas){
            System.out.println(bongDa);
        }

    }
}
