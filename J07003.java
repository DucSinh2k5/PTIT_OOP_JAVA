package model2;
import java.math.BigInteger;
import java.util.*;
import java.io.*;
public class J07003 {
    public static void main(String[] args)throws  Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        String s = sc.next();


            while (s.length() > 1) {
                int n = s.length() / 2;
                BigInteger a = new BigInteger(s.substring(0, n));
                BigInteger b = new BigInteger(s.substring(n));
                BigInteger c = a.add(b);

                System.out.println(c);
                s = c.toString();
            }



    }
}
