package model2;


import java.util.*;

class Rectangle{
    public int w,h,cvi,dt;
    public String col;

    public Rectangle(int w, int h, String col) {
        this.w = w;
        this.h = h;
        this.col = chuanhoa(col);
    }

    public String chuanhoa(String col){
        String[] w = col.split("\\s+");
        for(int i=0;i<w.length;i++){
            w[i] = w[i].substring(0,1).toUpperCase() + w[i].substring(1).toLowerCase();
        }
        col = String.join(" ",w);
        return col;
    }
    public String toString(){
        return String.format("%d",cvi) +" " +  String.format("%d",dt) + " " + col;
    }

}
public class J04002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String[] parts = s.split(" ");

        int h = Integer.parseInt(parts[0]);
        int w = Integer.parseInt(parts[1]);
        String col = parts[2];

        Rectangle rectangle = new Rectangle(w,h,col);

        rectangle.cvi = 2 * (rectangle.w + rectangle.h);
        rectangle.dt = rectangle.w * rectangle.h;
        if(rectangle.w > 0 && rectangle.h > 0)
             System.out.println(rectangle);
        else System.out.println("INVALID");

    }
}
