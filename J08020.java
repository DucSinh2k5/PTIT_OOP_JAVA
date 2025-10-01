package model2;

import java.util.Scanner;
import java.util.Stack;

public class J08020 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0){
            String s = sc.nextLine();
            int n = s.length();
            Stack<String> st = new Stack<>();
            boolean ok= true;
            for(int i=0;i<n;i++){
                if(s.charAt(i) == '(' || s.charAt(i)=='[' || s.charAt(i) == '{'){
                    st.push(String.valueOf(s.charAt(i)));
                }
                if(!st.empty()){
                    if(st.peek().equals(String.valueOf('(')) && s.charAt(i)==')'){
                        st.pop();
                    }
                    else if(st.peek().equals(String.valueOf('[')) && s.charAt(i)==']'){
                        st.pop();
                    }
                    else if(st.peek().equals(String.valueOf('{')) && s.charAt(i)=='}'){
                        st.pop();
                    }

                }
            }

            if( st.empty()){
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}
