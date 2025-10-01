package model2;

import java.util.*;
class Time {
    public int h,p,s,tong;

    public Time(int h, int p, int s,int tong) {
        this.h = h;
        this.p = p;
        this.s = s;
        this.tong =tong;
    }
    public String toString(){
        return h + " " + p + " " + s;
    }

}
public class J05033 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Time> times = new ArrayList<>();
        for(int i=0;i<n;i++){
            String s1 = sc.nextLine();
            String[] parts = s1.split(" ");
            int h = Integer.parseInt(parts[0]);
            int p = Integer.parseInt(parts[1]);
            int s = Integer.parseInt(parts[2]);

            int tong = h*3600+p*60+s;
            Time time = new Time(h,p,s,tong);
            times.add(time);

        }
        times.sort(new Comparator<Time>() {
            @Override
            public int compare(Time o1, Time o2) {
                return Integer.compare(o1.tong,o2.tong);
            }
        });
        for(Time time : times){
            System.out.println(time);
        }
    }

}
