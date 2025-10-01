package model2;

import java.util.*;

class VanDongVien{
    public String name,ns,begin,end;

    public String dich, thuong,tong;
    public int xh,ma,diem;
    public VanDongVien(int ma,String name, String ns, String begin, String end) {
        this.ma = ma;
        this.name = name;
        this.ns = ns;
        this.begin = begin;
        this.end = end;
    }

    public String toString(){
        return "VDV" + String.format("%02d",ma) + " " + name + " " + dich + " " + thuong + " " + tong + " " + xh;
    }

    public String chuanhoa(String x, String x2){
        String[] parts = x.split(":");
        int h = Integer.parseInt(parts[0]);
        int p = Integer.parseInt(parts[1]);
        int s = Integer.parseInt(parts[2]);

        String[] parts2 = x2.split(":");
        int h2 = Integer.parseInt(parts2[0]);
        int p2 = Integer.parseInt(parts2[1]);
        int s2 = Integer.parseInt(parts2[2]);

        int tong =  h * 3600  + p *  60 + s;
        int tong2 = h2 * 3600 + p2 * 60 + s2;
        int hieu = tong2 - tong;

        int ht = (hieu % 3600) / 3600;
        int ph = (hieu - ht * 3600) / 60;
        int sh = hieu - ht * 3600 - ph * 60;
        return String.format("%02d:%02d:%02d", ht,ph,sh);
    }
    public String chuanhoa2(String x, String x2){
        String[] parts = x.split(":");
        int h = Integer.parseInt(parts[0]);
        int p = Integer.parseInt(parts[1]);
        int s = Integer.parseInt(parts[2]);

        String[] parts2 = x2.split(":");
        int h2 = Integer.parseInt(parts2[0]);
        int p2 = Integer.parseInt(parts2[1]);
        int s2 = Integer.parseInt(parts2[2]);

        int tong =  h * 3600  + p *  60 + s;
        int tong2 = h2 * 3600 + p2 * 60 + s2;
        int hieu = tong2 + tong;

        int ht =  (hieu % 3600) / 3600;
        int ph = (hieu - ht * 3600) / 60;
        int sh = hieu - ht * 3600 - ph * 60;
        return String.format("%02d:%02d:%02d", ht,ph,sh);
    }
    public int chuanhoa3(String x){
        String[] parts = x.split(":");
        int h = Integer.parseInt(parts[0]);
        int p = Integer.parseInt(parts[1]);
        int s = Integer.parseInt(parts[2]);
        int tong =  h * 3600  + p *  60 + s;
        return tong;
    }
}

public class J05055 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<VanDongVien> vanDongViens = new ArrayList<>();
        int n=Integer.parseInt(sc.nextLine());

        for(int i=0;i<n;i++){
            int id = i+1;
            String name = sc.nextLine();
            String ns = sc.nextLine();
            String begin = sc.nextLine();
            String end = sc.nextLine();
            vanDongViens.add(new VanDongVien(id,name,ns,begin,end));
        }
        int nam = 2021;

        Vector<Integer> v = new Vector<>();
        Map<Integer,Integer> mp = new HashMap<>();
        for(VanDongVien vanDongVien : vanDongViens){
            StringBuilder sb = new StringBuilder();
            sb.append(vanDongVien.ns.substring(6,10));
            int x = Integer.parseInt(sb.toString());
            int tuoi = nam - x;
            if(tuoi < 18){
                vanDongVien.thuong = "00:00:00";
            }
            else if(tuoi >= 18 && tuoi < 24){
                vanDongVien.thuong = "00:00:01";
            }
            else if(tuoi >= 25 && tuoi < 32){
                vanDongVien.thuong = "00:00:02";
            }
            else vanDongVien.thuong = "00:00:03";
            vanDongVien.dich = vanDongVien.chuanhoa(vanDongVien.begin, vanDongVien.end);
            vanDongVien.tong = vanDongVien.chuanhoa(vanDongVien.thuong,vanDongVien.dich);
            
            
            String[] parts = vanDongVien.tong.split(":");
            int h = Integer.parseInt(parts[0]);
            int p = Integer.parseInt(parts[1]);
            int s = Integer.parseInt(parts[2]);

            int tong = h * 3600 + p * 60 + s;
            v.add(tong);
        }
        Collections.sort(v);

        int c=0;

        for(Integer x : v){
            c++;
            if(!mp.containsKey(x)){
                mp.put(x,c);
            }
        }
        for(VanDongVien vanDongVien : vanDongViens){
            int x = vanDongVien.chuanhoa3(vanDongVien.tong);
            if(mp.containsKey(x)){
                vanDongVien.xh = mp.get(x);
            }
        }
        for(VanDongVien vanDongVien : vanDongViens){
            System.out.println(vanDongVien);
        }
    }
}
