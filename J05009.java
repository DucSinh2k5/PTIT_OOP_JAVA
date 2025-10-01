package model2;

import  java.util.*;


class ThiSinh{
    public String name,ns;
    public int ma;
    public double d1,d2,d3,tong;


    public ThiSinh(int ma,String name, String ns, double d1, double d2, double d3) {
        this.ma = ma;
        this.name = name;
        this.ns = ns;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }
    public String toString(){
        return ma + " " + name + " " + ns + " " + tong;
    }
}
public class J05009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<ThiSinh> thiSinhs = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i + 1;
            String name = sc.nextLine();
            String ns = sc.nextLine();
            double d1 = Double.parseDouble(sc.nextLine());
            double d2 = Double.parseDouble(sc.nextLine());
            double d3 = Double.parseDouble(sc.nextLine());

            ThiSinh thiSinh = new ThiSinh(id,name,ns,d1,d2,d3);
            thiSinhs.add(thiSinh);

        }

        for(ThiSinh thiSinh : thiSinhs){
            thiSinh.tong = thiSinh.d1 + thiSinh.d2 + thiSinh.d3;
        }

        thiSinhs.sort(new Comparator<ThiSinh>() {
            @Override
            public int compare(ThiSinh o1, ThiSinh o2) {
                if(o1.tong != o2.tong){
                    return Double.compare(o2.tong,o1.tong);
                }
                return Integer.compare(o1.ma,o2.ma);
            }
        });
        double maxx = Math.max(-1,thiSinhs.get(0).tong);
        for(int i=0;i<n;i++){
            if(thiSinhs.get(i).tong == maxx){
                System.out.println(thiSinhs.get(i));
            }

        }
    }
}