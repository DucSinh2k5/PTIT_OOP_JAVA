package model2;

import java.util.*;
public class J01017 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);

        int t = Integer.parseInt(sc.nextLine());

        for(int z=0;z<t;z++){

            String N = sc.nextLine();

            boolean thoaMan = true;  // giả sử thỏa mãn

            for (int i = 1; i < N.length(); i++) {
                int diff = Math.abs((N.charAt(i) - '0') - (N.charAt(i - 1) - '0'));
                if (diff != 1) {
                    thoaMan = false;
                    break;
                }
            }

            if (thoaMan) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
