package model2;


import java.util.*;

class TienNuoc{
    public int id,vao,ra,tong;
    public String name;

    public TienNuoc(int id, int vao, int ra, String name) {
        this.id = id;
        this.vao = vao;
        this.ra = ra;
        this.name = name;
    }

    public String toString(){
        return "KH" + String.format("%02d",id) + " " + name + " " + tong;
    }
}
public class J05017 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<TienNuoc> tienNuocs = new ArrayList<>();

        for(int i=0;i<n;i++){
            int id= i+1;
            String name =sc.nextLine();
            int vao = Integer.parseInt(sc.nextLine());
            int ra = Integer.parseInt(sc.nextLine());

            tienNuocs.add(new TienNuoc(id,vao,ra,name));

        }

        for (TienNuoc t : tienNuocs) {
            int hieu = t.ra - t.vao;
            int cost = 0;
            double phuphi = 0;
            if (hieu <= 50) {
                cost = hieu * 100;
                phuphi = 0.02;
            } else if (hieu <= 100) {
                cost = 50 * 100 + (hieu - 50) * 150;
                phuphi = 0.03;
            } else {
                cost = 50 * 100 + 50 * 150 + (hieu - 100) * 200;
                phuphi = 0.05;
            }

            t.tong = (int)Math.round(cost * (1 + phuphi));
        }

        tienNuocs.sort(new Comparator<TienNuoc>() {
            @Override
            public int compare(TienNuoc o1, TienNuoc o2) {
                return Integer.compare(o2.tong,o1.tong);
            }
        });
        for(TienNuoc tienNuoc : tienNuocs){
            System.out.println(tienNuoc);
        }
    }
}
