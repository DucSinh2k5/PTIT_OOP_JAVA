package model2;

import java.util.*;

public class J01026 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0){
            int s = sc.nextInt();
            if(Math.sqrt(s) == (int)(Math.sqrt(s))){
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}
