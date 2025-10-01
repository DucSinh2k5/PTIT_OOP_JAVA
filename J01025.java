package model2;

import java.util.*;

public class J01025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        int left = Math.min(x1,x3);
        int right = Math.max(x2,x4);
        int bottom = Math.min(y1,y3);
        int top = Math.max(y2,y4);

        int width = right - left;
        int height = top - bottom;
        int side= Math.max(width,height);
        System.out.println(side * side);


    }
}
