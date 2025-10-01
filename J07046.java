package model2;


import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;


class LuuTru{
    public int id;
    public long ngay;
    public String name, ma,vao,ra;

    public LuuTru(int id, String name, String ma, String vao, String ra) {
        this.id = id;
        this.name = name;
        this.ma = ma;
        this.vao = vao;
        this.ra = ra;
    }
    public String toString(){
        return "KH" + String.format("%02d", id) + " " + name + " " + ma + " " + ngay;
    }
}
public class J07046 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACH.in"));

        int n = Integer.parseInt(sc.nextLine());
        List<LuuTru> luuTrus = new ArrayList<>();
        for(int i=0;i<n;i++){
            int id = i+1;
            String name = sc.nextLine();
            String ma = sc.nextLine();
            String vao = sc.nextLine();
            String ra = sc.nextLine();
            luuTrus.add(new LuuTru(id,name,ma,vao,ra));
        }

        for(LuuTru luuTru : luuTrus){
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            Date date1 = sdf.parse(luuTru.vao);
            Date date2 = sdf.parse(luuTru.ra);

           long days = Math.abs(date1.getTime() - date2.getTime());
            luuTru.ngay = TimeUnit.DAYS.convert(days, TimeUnit.MILLISECONDS);
        }

        luuTrus.sort(new Comparator<LuuTru>() {
            @Override
            public int compare(LuuTru o1, LuuTru o2) {
                return Long.compare(o2.ngay,o1.ngay);
            }
        });
        for(LuuTru luuTru : luuTrus){
            System.out.println(luuTru);
        }
    }
}
