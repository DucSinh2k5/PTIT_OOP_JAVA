package model2;



import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.*;

public class J07032 {

    public static boolean tn(int n){
        int tmp = n, k = 0;
        while(n > 0) {
            k = k * 10 + n % 10;
            n /= 10;
        }
        return k == tmp;
    }



    public static int dem(int n){
        int c=0;
        while(n>0){
            int s1 = n%10;
            if(s1 % 2==1){
                c++;
            }
            else {
                return  -1;
            }
            n/=10;
        }
        return c;
    }
    public static void main(String[] args)throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("DATA2.in"));

        List<Integer> list1 = (ArrayList<Integer>) ois.readObject();
        List<Integer> list2 = (ArrayList<Integer>) ois2.readObject();

        Map<Integer,Integer> mp = new TreeMap<>();

        Set<Integer> set2 = new HashSet<>(list2);
        for(Integer x : list1){
            if(tn(x) && dem(x) != -1 && dem(x) % 2 == 1 && dem(x)>1){
                if(set2.contains(x)) {
                    int c = mp.getOrDefault(x, 0) + 1;
                    mp.put(x, c);
                }
            }
        }
        for(Integer x : list2){
            if(tn(x) && dem(x) != -1 && dem(x) % 2 == 1 && dem(x) > 1){
                if(mp.containsKey(x)) {
                    mp.put(x, mp.get(x) + 1);
                }
            }
        }
        int dem=0;
        for(Map.Entry<Integer,Integer> x : mp.entrySet() ){
            if(dem<10) {
                System.out.println(x.getKey() + " " + x.getValue());
                dem++;
            }
        }

    }
}
