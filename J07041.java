package model2;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


class Pair4 implements Serializable, Comparable<Pair4>{
    public int first;
    public int second;

    public Pair4(int  first, int second) {
        this.first = first;
        this.second = second;
    }

    public String toString() {
        return "(" + first + ", " + second + ")";
    }



    @Override
    public int compareTo(Pair4 o) {
        return this.first - o.first;
    }

}
public class J07041 {
    public static void main(String[] args) throws Exception, ClassNotFoundException{
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        List<Integer> list = (ArrayList<Integer>) ois.readObject();
        List<Pair4> v = new ArrayList<>();
        for(int i=0;i<list.size()-1;i+=2){
           v.add(new Pair4(list.get(i),list.get(i+1)));
        }

        Collections.sort(v);
        for(int i=0;i<v.size()-1;i++){
            if(v.get(i).first == v.get(i+1).first &&v.get(i).second == v.get(i+1).second ){
                v.remove(v.get(i+1));
            }
        }
        for(Pair4 p : v){
            System.out.println(p);
        }
    }
}
