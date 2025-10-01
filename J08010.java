package model2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.*;


public class J08010 {
    public static boolean tn(String s ){
        String k = "";
        for(int i=s.length()-1;i>=0;i--){
            k+=s.charAt(i);
        }
        return k.equals(s);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String,Integer> mp = new LinkedHashMap<>();
        while(sc.hasNext()){
            String s = sc.next();
            if(tn(s)){
                mp.put(s,mp.getOrDefault(s,0)+1);
            }
        }
        int maxx =-1;
        for(Map.Entry<String, Integer>x : mp.entrySet()){
            maxx = Math.max((int)x.getKey().length(),maxx);
        }

        for(Map.Entry<String, Integer>x : mp.entrySet()){
            if(x.getKey().length()==maxx){
                System.out.println(x.getKey() +" " + x.getValue());
            }
        }
    }
}
