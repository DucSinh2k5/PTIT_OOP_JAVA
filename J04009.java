
package model2;
import java.util.Scanner;
//class Point {
//    private double x;
//    private double y;
//
//
//    public Point() {
//        this.x = 0;
//        this.y = 0;
//    }
//
//
//    public Point(double x, double y) {
//        this.x = x;
//        this.y = y;
//    }
//
//
//    public Point(Point p) {
//        this.x = p.x;
//        this.y = p.y;
//    }
//
//    // Getter
//    public double getX() {
//        return x;
//    }
//
//    public double getY() {
//        return y;
//    }
//
//
//    public double distance(Point secondPoint) {
//        return Math.sqrt(Math.pow(this.x - secondPoint.x, 2) +
//                Math.pow(this.y - secondPoint.y, 2));
//    }
//
//
//    public static double distance(Point p1, Point p2) {
//        return Math.sqrt(Math.pow(p1.x - p2.x, 2) +
//                Math.pow(p1.y - p2.y, 2));
//    }
//
//
//    @Override
//    public String toString() {
//        return "(" + x + ", " + y + ")";
//    }
//}


public class J04009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
            Point p2 = new Point(sc.nextDouble(), sc.nextDouble());
            Point p3 = new Point(sc.nextDouble(), sc.nextDouble());

            double a = Point.distance(p1, p2);
            double b = Point.distance(p2, p3);
            double c = Point.distance(p3, p1);


            if (a + b > c && a + c > b && b + c > a) {
                double perimeter = (a + b + c)/2.0;
                double dt =  Math.sqrt(perimeter * (perimeter-a) * (perimeter-b) * (perimeter-c));
                System.out.printf("%.2f%n", dt);
            } else {
                System.out.println("INVALID");
            }
        }

        sc.close();
    }
}