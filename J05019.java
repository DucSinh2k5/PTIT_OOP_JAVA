package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.*;


class LuongMua{
    public String name,vao,ra;
    public int mua,id;
    public double tb;
    public LuongMua(int id,String name, String vao, String ra, int mua) {
        this.id = id;
        this.name = name;
        this.vao = vao;
        this.ra = ra;
        this.mua = mua;
    }
    public String toString(){
        return "T" + String.format("%02d",id )+ " " + name + " " + String.format("%.2f",tb);
    }
}
public class J05019 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<LuongMua> luongMuas = new ArrayList<>();
        Set<String> se = new LinkedHashSet<>();
        Map<String, Double> mp = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            int id = i +1;
            String name = sc.nextLine();
            String vao = sc.nextLine();
            String ra = sc.nextLine();
            int mua = Integer.parseInt(sc.nextLine());

            luongMuas.add(new LuongMua(id,name,vao,ra,mua));
            se.add(name);
        }
        for(String x :se) {
            double tgian = 0.0;
            int luong = 0;
            for (LuongMua luongMua : luongMuas) {
                if (luongMua.name.equals(x)){
                    String[] parts = luongMua.vao.split(":");
                    String[] parts2 = luongMua.ra.split(":");
                    double tinh = (double) ((Integer.parseInt(parts2[0]) * 60 + Integer.parseInt(parts2[1])) - (Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]))) /60;
                    tgian+=tinh;
                    luong+=luongMua.mua;
                }
            }
            double kqua = (double)luong / tgian;
            mp.put(x,kqua);
        }



            for(LuongMua luongMua : luongMuas){
                if(mp.containsKey(luongMua.name)){
                    luongMua.tb = mp.get(luongMua.name);
                }
            }
            for(String x : se){
                for(LuongMua luongMua : luongMuas){
                    if(luongMua.name.equals(x)){
                        System.out.println(luongMua);
                        break;
                    }

                }
            }





    }
}
