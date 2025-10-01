package model2;

import  java.util.*;

class Point{
   public double x,y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }
    public static Point nextPoint(Scanner sc){
        double x = sc.nextDouble();
        double y = sc.nextDouble();
        return new Point(x,y);
    }
    public double distance(Point secondPoint) {
        return Math.sqrt(Math.pow(this.x - secondPoint.x, 2) +
                Math.pow(this.y - secondPoint.y, 2));
    }


    public static double distance(Point p1, Point p2) {
        return Math.sqrt(Math.pow(p1.x - p2.x, 2) +
                Math.pow(p1.y - p2.y, 2));
    }

}
class Triangle{
    public Point p1,p2,p3;

    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }
    public boolean valid(){
        double a = Point.distance(p1,p2);
        double b = Point.distance(p1,p3);
        double c = Point.distance(p3,p2);

        if(a+b>c && a+c>b&&b+c>a) return true;
        return false;
    }
    public String getPerimeter(){
        double a = Point.distance(p1,p2);
        double b = Point.distance(p1,p3);
        double c = Point.distance(p3,p2);

        return  String.format("%.3f",a+b+c);
    }
}




public class J04019 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- >0){
            Triangle a = new Triangle(Point.nextPoint(sc), Point.nextPoint(sc), Point.nextPoint(sc));
            if(!a.valid()){
                System.out.println("INVALID");
            } else{
                System.out.println(a.getPerimeter());
            }
        }
    }
}
