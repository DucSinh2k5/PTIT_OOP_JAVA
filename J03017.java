package model2;


import java.util.Scanner;

public class J03017 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        while(n-- > 0){
            String s = sc.nextLine();
            int c=0;

            while (true){
                boolean ok = false;
                for(int i=0;i<=s.length()-3;i++){
                    String tmp = s.substring(i,i+3);
                    if(tmp.equals("100")){
                        c+=3;
                        s = s.substring(0,i) + s.substring(i+3);
                        ok=true;
                        break;
                    }
                }
                if(!ok) break;
            }
            System.out.println(c);
        }
    }
}
