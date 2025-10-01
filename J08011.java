package model2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.*;


public class J08011 {
    public static boolean tang(String s ){
      for(int i=0;i<s.length()-1;i++){
          if(s.charAt(i+1) - '0' < s.charAt(i)-'0'){
              return false;
          }
      }
      return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String,Integer> mp = new LinkedHashMap<>();
        while(sc.hasNext()){
            String s = sc.next();
            if(tang(s)){
                mp.put(s,mp.getOrDefault(s,0)+1);
            }
        }

        List<Map.Entry<String,Integer>> list = new ArrayList<>(mp.entrySet());
        list.sort(Map.Entry.<String, Integer>comparingByValue().reversed());

        for(Map.Entry<String, Integer> x :list){
            System.out.println(x.getKey()+" " + x.getValue());
        }
    }
}
