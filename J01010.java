//package model2;
//
//import java.util.*;
//
//public class J01010 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int t =Integer.parseInt(sc.nextLine());
//
//        while(t>0){
//            String s = sc.nextLine();
//            int n = s.length();
//            boolean ok =true;
//            int c=0;
//            for(int i=0;i<n;i++){
//                if (s.charAt(i) != '8' && s.charAt(i) != '9' && s.charAt(i) != '0' && s.charAt(i) != '1') {
//                    ok=false;
//                    break;
//                }
//                else if(s.charAt(i)=='0') c++;
//            }
//            if (!ok) {
//                System.out.println("INVALID");
//            }
//            else if (c == n) { // tất cả là '0'
//                System.out.println("INVALID");
//            }
//            else
//            {
//            StringBuilder sb = new StringBuilder(s);
//                for(int i=0;i<n;i++){
//
//                    if(sb.charAt(i)=='8') sb.setCharAt(i,'0');
//                  else  if(sb.charAt(i)=='9') sb.setCharAt(i,'0');
//                    else if(sb.charAt(i)=='1') sb.setCharAt(i,'1');
//                    else if(sb.charAt(i)=='0') sb.setCharAt(i,'0');
//
//                }
//                s =sb.toString();
//            //   String[] parts = s.split(" ");
//              int kq = Integer.parseInt(s);
//                System.out.println(kq);
//            }
//            t--;
//        }
//    }
//}


package model2;

import java.util.*;

public class J01010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());

        while (t-- > 0) {
            String s = sc.nextLine();
            int n = s.length();
            boolean ok = true;


            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                if (c != '8' && c != '9' && c != '0' && c != '1') {
                    ok = false;
                    break;
                }
            }

            if (!ok) {
                System.out.println("INVALID");
                continue;
            }


            StringBuilder sb = new StringBuilder(s);
            for (int i = 0; i < n; i++) {
                if (sb.charAt(i) == '8' || sb.charAt(i) == '9') sb.setCharAt(i, '0');
            }


            String result = sb.toString().replaceFirst("^0+", "");

            if (result.isEmpty()) {
                System.out.println("INVALID");
            } else {
                System.out.println(result);
            }
        }
    }
}

