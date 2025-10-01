//package model2;
//
//import java.math.BigInteger;
//import java.util.*;
//public class J03013 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int t= Integer.parseInt(sc.nextLine());
//
//        for(int i=0;i<t;i++){
//            BigInteger a = new BigInteger(sc.nextLine());
//            BigInteger b = new BigInteger(sc.nextLine());
//            BigInteger diff = a.subtract(b).abs();
//
//            int maxLen = Math.max(a.toString().length(), b.toString().length());
//
//            String result = diff.toString();
//            while (result.length() < maxLen) {
//                result = "0" + result;
//            }
//
//            System.out.println(result);
//        }
//    }
//}

package model2;
import java.math.BigInteger;
import java.util.Scanner;

public class J03013{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            BigInteger c = a.subtract(b).abs();

            StringBuilder sb = new StringBuilder(c.toString());
            int maxLen = Math.max(a.toString().length(), b.toString().length());
            while (sb.length() < maxLen) {
                sb.insert(0, '0');
            }
            System.out.println(sb.toString());
        }
    }
}

