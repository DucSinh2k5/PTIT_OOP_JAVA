
package model2;
import java.math.BigInteger;
import java.util.*;

public class J03015{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            BigInteger c = a.subtract(b);

//            StringBuilder sb = new StringBuilder(c.toString());
//            int maxLen = Math.max(a.toString().length(), b.toString().length());
//            while (sb.length() < maxLen) {
//                sb.insert(0, '0');
//            }
            System.out.println(c.toString());
        }

}

