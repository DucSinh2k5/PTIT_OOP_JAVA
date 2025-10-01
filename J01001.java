package model2;

import java.util.*;
public class J01001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] parts = s.split(" ");
        int a = Integer.parseInt(parts[0]);
        int b = Integer.parseInt(parts[1]);

        if(a<=0 || b<=0) {
            System.out.println(0);
        }
        else {
            System.out.print(2 * (a + b) + " ");
            System.out.println(a * b);
        }
    }
}
