package model2;

import java.math.BigInteger;
import java.util.Scanner;

public class J03018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        BigInteger FOUR = BigInteger.valueOf(4);

        while (t-- > 0) {
            BigInteger n = sc.nextBigInteger();
            if (n.mod(FOUR).equals(BigInteger.ZERO)) {
                System.out.println(4);
            } else {
                System.out.println(0);
            }
        }
    }
}
