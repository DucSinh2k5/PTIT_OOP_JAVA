package model2;

import java.util.*;
public class J01012 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0;i<t;i++){
            long n = sc.nextLong();
            int c=0;
            for(int j=2;j<=Math.sqrt(n);j++){
                if(n%j==0){
                    if(j%2==0) c+=1;
                    if(j!=n/j && (n/j) % 2==0) c+=1;
                }
            }
            if(n%2==0)c+=1;
            System.out.println(c);

        }
        
    }
}
