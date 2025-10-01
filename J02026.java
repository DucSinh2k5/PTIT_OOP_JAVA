/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model2;
import java.util.*;
/**
 *
 * @author Dell
 */
public class J02026 {



    static List<List<Integer>> res;

    public static void backtrack(List<Integer> a, List<Integer> tmp, int idx,int k){
        if(tmp.size() == k ){
            res.add(new ArrayList<>(tmp));
            return;
        }
        for(int i = idx+1;i<a.size();i++){
            tmp.add(a.get(i));
            backtrack(a,tmp,i,k);
            tmp.remove(tmp.size()-1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            List<Integer> a = new ArrayList<>();
            for(int i=0;i<n;i++){
                int x = sc.nextInt();
                a.add(x);
            }
            Collections.sort(a);
            res.clear();
            List<Integer> tmp = new ArrayList<>();
            backtrack(a,tmp,0,m);
            for (List<Integer> v : res) {
                for (int x : v) {
                    System.out.print(x + " ");
                }
                System.out.println();
            }

        }
    }
}
