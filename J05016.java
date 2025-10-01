package model2;

import java.time.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

class KhachSan{
    public String name,phong,vao,ra;
    public int ma,phu,tong,ngay;

    public KhachSan(int ma,String name, String phong, String vao, String ra, int phu) {
        this.ma = ma;
        this.name = name;
        this.phong = phong;
        this.vao = vao;
        this.ra = ra;
        this.phu = phu;
    }
    public String toString(){
        return "KH" + String.format("%02d", ma) + " " + name + " " + phong + " " + ngay + " " + tong;
    }
}

public class J05016 {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<KhachSan> khachSans = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            int id = i+1;
            String name = sc.nextLine();
            String phong = sc.nextLine();
            String vao = sc.nextLine();
            String ra = sc.nextLine();
            int phu = Integer.parseInt(sc.nextLine());
            khachSans.add(new KhachSan(id,name,phong,vao,ra,phu));
        }

        for(KhachSan   khachSan : khachSans){
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
              Date d1 = sdf.parse(khachSan.vao);
              Date d2 = sdf.parse(khachSan.ra);
            long diffMilli = d2.getTime() - d1.getTime();
            int days = (int) TimeUnit.MILLISECONDS.toDays(diffMilli);
            khachSan.ngay = days + 1;
            if(khachSan.phong.charAt(0)=='1'){
                khachSan.tong = khachSan.phu + khachSan.ngay * 25;
            }
            else if(khachSan.phong.charAt(0)=='2'){
                khachSan.tong = khachSan.phu + khachSan.ngay * 34;
            }
            else if(khachSan.phong.charAt(0)=='3'){
                khachSan.tong = khachSan.phu + khachSan.ngay * 50;
            }
            else if(khachSan.phong.charAt(0)=='4'){
                khachSan.tong = khachSan.phu + khachSan.ngay * 80;
            }

        }
        khachSans.sort(new Comparator<KhachSan>() {
            @Override
            public int compare(KhachSan o1, KhachSan o2) {
                return Integer.compare(o2.tong,o1.tong);
            }
        });
        for(KhachSan khachSan : khachSans){
            System.out.println(khachSan);
        }
    }
}
