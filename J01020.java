package model2;

import java.util.*;

public class J01020 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for(int t=0; t<T; t++){
            int N = sc.nextInt();

            if(N == 0){
                System.out.println("Impossible");
                continue;
            }

            Set<Character> seen = new HashSet<>();
            int k = 0;
            int limit = 1000000;
            while(seen.size() < 10 && k < limit){
                k++;
                int num = N * k;
                String s = String.valueOf(num);
                for(char c : s.toCharArray()){
                    seen.add(c);
                }
            }

            if(seen.size() == 10){
                System.out.println(N * k);
            } else {
                System.out.println("Impossible");
            }
        }
    }
}
