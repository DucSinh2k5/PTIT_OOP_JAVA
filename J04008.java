////package model2;
////
////import java.nio.channels.Pipe;
////import java.util.*;
////
////class Point{
////
////    public double a, b, c,d,e,f;
////
////
////    public Point(double a, double b, double c, double d, double e, double f) {
////        this.a = a;
////        this.b = b;
////        this.c = c;
////        this.d = d;
////        this.e = e;
////        this.f = f;
////    }
////
////    public boolean check(double a, double b, double c, double d, double e, double f){
////        if(tinhkc(a,b,c,d) + tinhkc(a,b,e,f) > tinhkc(c,d,e,f) && tinhkc(a,b,c,d) + tinhkc(c,d,e,f) > tinhkc(a,b,e,f) && tinhkc(e,f,c,d) + tinhkc(a,b,e,f) > tinhkc(c,d,a,b)) {
////            return true;
////        }
////        return false;
////    }
////    public double tinhkc(double x, double y,double c, double v){
////        return Math.sqrt(Math.pow(x-c,2) + Math.pow(y-v,2));
////    }
////    public double chuVi() {
////        double ab = tinhkc(a, b, c, d);
////        double bc = tinhkc(c, d, e, f);
////        double ca = tinhkc(e, f, a, b);
////        return ab + bc + ca;
////    }
////}
////public class J04008 {
////    public static void main(String[] args) {
////
////        Scanner sc = new Scanner(System.in);
////        int n = Integer.parseInt(sc.nextLine());
////        List<Point> points = new ArrayList<>();
////        for(int i=0;i<n;i++) {
////            String[] parts = sc.nextLine().trim().split("\\s+");
////            double a = Double.parseDouble(parts[0]);
////            double b = Double.parseDouble(parts[1]);
////            double c = Double.parseDouble(parts[2]);
////            double d = Double.parseDouble(parts[3]);
////            double e = Double.parseDouble(parts[4]);
////            double f = Double.parseDouble(parts[5]);
////
////            Point point = new Point(a, b, c, d, e, f);
////            points.add(point);
////
////        }
////            for(Point point1 : points){
////                if(!point1.check( point1.a,  point1.b,  point1.c,  point1.d,  point1.e,  point1.f)){
////                    System.out.println("INVALID");
////                }
////                else {
////                    System.out.printf("%.3f%n",point1.chuVi());
////                }
////            }
////
////        }
////    }
//
//
//package model2;
//import java.util.Scanner;
// class Point {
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
//    // toString
//    @Override
//    public String toString() {
//        return "(" + x + ", " + y + ")";
//    }
//}
//
//
//public class J04008 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int t = sc.nextInt();
//
//        while (t-- > 0) {
//            Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
//            Point p2 = new Point(sc.nextDouble(), sc.nextDouble());
//            Point p3 = new Point(sc.nextDouble(), sc.nextDouble());
//
//            double a = Point.distance(p1, p2);
//            double b = Point.distance(p2, p3);
//            double c = Point.distance(p3, p1);
//
//
//            if (a + b > c && a + c > b && b + c > a) {
//                double perimeter = a + b + c;
//                System.out.printf("%.3f%n", perimeter);
//            } else {
//                System.out.println("INVALID");
//            }
//        }
//
//        sc.close();
//    }
//}
