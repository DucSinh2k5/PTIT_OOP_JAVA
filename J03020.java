package model2;

import java.util.*;
public class J03020 {

    public static boolean check(String s){
        int n =s.length();
        int l=0,r=n-1;
        while(l<=r){
            if(s.charAt(l) != s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maxx = -1;
        Map<String,Integer> mp = new LinkedHashMap<>();

        while(sc.hasNext()) {
            String s = sc.next();
            if (check(s)) {
                int c = mp.getOrDefault(s, 0) + 1;
                mp.put(s, c);
            }
            for (Map.Entry<String, Integer> x : mp.entrySet()) {
                maxx = Math.max(x.getKey().length(), maxx);
            }
        }
            //System.out.println(maxx);
             for(Map.Entry<String,Integer> x : mp.entrySet()) {
                 if (x.getKey().length() == maxx) {
                     System.out.println(x.getKey() + " " + x.getValue());
                 }
        }
    }
}

