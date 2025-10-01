package model2;

import java.util.*;
public class J01003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int a = sc.nextInt();
         int b = sc.nextInt();

        if(a==0 && b!=0){
            System.out.println("VN");
        }
        else if(a == 0 && b==0){
            System.out.println("VSN");
        }
        else System.out.println(String.format("%.2f", (double)-b/a));

    }
}
