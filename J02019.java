package model2;

import java.util.*;

public class J02019 {

    public static List<Integer> list = new ArrayList<>();

    public static boolean dem(int n){
        int s=0;

        for(int i=2;i<=Math.sqrt(n);i++) {
            if (n % i == 0) {
                s += i;
                if (i != n / i) {
                    s += (n / i);
                }
            }
        }
        s+=1;
        if(s>n){
           return true;
        }
        return false;
    }
    public static void tao(int limit){
        for(int i = 12; i <= limit; i++){
            if(dem(i)){
               list.add(i);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a = sc.nextInt();
        int b =sc.nextInt();
        int c=0;
        tao(1000000);
//        int left = Collections.binarySearch(list, a);
//        if(left < 0) left = -left - 1;
//
//        int right = Collections.binarySearch(list, b);
//        if(right < 0) right = -right - 2;
//
//        int count = 0;
//        if(left <= right){
//            count = right - left +
        for(int i=a;i<=b;i++){

        }
        System.out.println(c);
    }
}
