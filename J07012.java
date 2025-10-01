package model2;
import java.lang.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.time.*;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class J07012 {

    public static char[] a ={',', '.','?','!',':',';','(',')','-','/'};
    public static void main(String[] args) throws  Exception,ClassNotFoundException{
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        List<String> list = (ArrayList<String>) ois.readObject();
        TreeMap<String,Integer> mp = new TreeMap<>();
        String regex = "[\\w]+";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        for(String solve : list){
            Matcher matcher = pattern.matcher(solve);
            while(matcher.find()){
                String tmp = solve.substring(matcher.start(), matcher.end()).toLowerCase();
                if(!mp.containsKey(tmp)){
                    mp.put(tmp, 1);
                }
                else {
                    mp.put(tmp, mp.get(tmp) + 1);
                }
            }
        }
        ArrayList<Map.Entry<String, Integer>> data = new ArrayList<>(mp.entrySet());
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
