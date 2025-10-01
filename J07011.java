//package model2;
//
//import java.io.File;
//import java.util.*;
//
//public class J07011 {
//    public static char[] a = {',', '.', '?', '!', ':', ';', '(', ')', '/'};
//
//    public static void main(String[] args) throws Exception {
//        Scanner sc = new Scanner(new File("VANBAN.in"));
//        int n = Integer.parseInt(sc.nextLine());
//
//        Map<String, Integer> mp = new TreeMap<>();
//
//        while (n-- > 0) {
//            String s = sc.nextLine().toLowerCase();
//
//
//            for (char c : a) {
//                s = s.replace(c, ' ');
//            }
//
//
//            String[] parts = s.split("\\s+");
//            for (String word : parts) {
//                if (!word.isEmpty()) {
//
//                    if (word.contains("-")) {
//                        String[] sub = word.split("-");
//                        for (String w : sub) {
//                            if (!w.isEmpty()) {
//                                mp.put(w, mp.getOrDefault(w, 0) + 1);
//                            }
//                        }
//                    } else {
//                        mp.put(word, mp.getOrDefault(word, 0) + 1);
//                    }
//                }
//            }
//        }
//
//        List<Map.Entry<String,Integer>> list = new ArrayList<>(mp.entrySet());
//       list.sort(new Comparator<Map.Entry<String, Integer>>() {
//           @Override
//           public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
//               int cmp = o2.getValue().compareTo(o1.getValue());
//               if (cmp == 0) {
//                   return o1.getKey().compareTo(o2.getKey());
//               }
//               return cmp;
//           }
//       });
//        for (Map.Entry<String, Integer> entry : list) {
//            System.out.println(entry.getKey() + " " + entry.getValue());
//        }
//    }
//}


//Created by Campus
package model2;
import java.lang.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.time.*;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
//
public class J07011{
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        String regex = "[\\w]+";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        TreeMap<String, Integer> res = new TreeMap<>();
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0){
            String solve = sc.nextLine();
            Matcher matcher = pattern.matcher(solve);
            while(matcher.find()){
                String tmp = solve.substring(matcher.start(), matcher.end()).toLowerCase();
                if(!res.containsKey(tmp)){
                    res.put(tmp, 1);
                }
                else {
                    res.put(tmp, res.get(tmp) + 1);
                }
            }
        }
        ArrayList<Map.Entry<String, Integer>> data = new ArrayList<>(res.entrySet());
        Collections.sort(data, new Comparator<Map.Entry<String, Integer>>(){
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2){
                return o2.getValue() - o1.getValue();
            }
        });
        for(Map.Entry<String, Integer> entry: data){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}