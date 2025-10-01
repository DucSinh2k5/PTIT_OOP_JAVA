package model2;

import java.nio.channels.Pipe;
import java.util.*;

class Point1{
    public double x1,y1,x2,y2,kc;

    public Point1(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public String toString(){
        return String.format("%.4f",kc);
    }
}

public class J04001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        List<Point1> point1s =new ArrayList<>();
        for(int i=0;i<t;i++){

            String s=  sc.nextLine();
            String[] parts = s.split(" ");

            double x1 = Double.parseDouble(parts[0]);
            double y1 = Double.parseDouble(parts[1]);
            double x2 = Double.parseDouble(parts[2]);
            double y2 = Double.parseDouble(parts[3]);

            Point1 point1 = new Point1(x1,y1,x2,y2);
            point1s.add(point1);

        }

        for(Point1 point1 : point1s){
            point1.kc = Math.sqrt((point1.x1-point1.x2) * (point1.x1 - point1.x2) + (point1.y1-point1.y2) * (point1.y1 - point1.y2));
        }
        for (Point1 point1: point1s){
            System.out.println(point1);
        }
    }
}
