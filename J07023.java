package model2;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.*;

public class J07023 {

    private static final int MAX = 1000000;
    private static boolean[] isPrime = new boolean[MAX + 1];

    // Sàng nguyên tố
    public static void sieve() {
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i <= MAX; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= MAX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

    public static boolean tn(int n){
        int tmp = n;
        int k =0;
        while(n>0){
            k = k*10+n%10;
            n/=10;
        }
        return k==tmp;
    }
    public static void main(String[] args) throws Exception, ClassNotFoundException{
        sieve();
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("DATA2.in"));

        List<Integer> list1 = (ArrayList<Integer>) ois.readObject();
        List<Integer> list2 = (ArrayList<Integer>) ois2.readObject();


        Map<Integer,Integer> mp = new TreeMap<>();
        Map<Integer,Integer> mp2 = new TreeMap<>();
        for(Integer x : list1){
            if (x <= MAX && isPrime[x] && tn(x)) {
                mp.put(x, mp.getOrDefault(x,0)+1);
            }
        }

        for(Integer x : list2){
            if (x <= MAX && isPrime[x] && tn(x)) {
                mp2.put(x, mp2.getOrDefault(x,0)+1);
            }
        }
        for(Map.Entry<Integer,Integer> x : mp.entrySet()){
            if(mp2.containsKey(x.getKey())){
                System.out.println(x.getKey() + " " + mp.get(x.getKey()) + " " + mp2.get(x.getKey()));
            }
        }
    }
}
