package model2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Point2{
    public double x,y;
    public double dt;

    public Point2(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public String toString(){
        return String.format("%.3f",dt);
    }

}
public class J05008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            List<Point2> point2s = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                double x = sc.nextDouble();
                double y = sc.nextDouble();

                point2s.add(new Point2(x, y));

            }
            double s = 0.0;
            for (int i = 0; i < n; i++) {
                int j = (i + 1) % n;
                s += point2s.get(i).x * point2s.get(j).y
                        - point2s.get(j).x * point2s.get(i).y;
            }
            s = Math.abs(s) / 2.0;
            System.out.printf("%.3f%n", s);
        }
    }
}
