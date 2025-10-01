package model2;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;


class WordSet{

    public Set<String> words;

    public WordSet(String line){
        words = new TreeSet<>();
        String[] parts = line.toLowerCase().split("\\s+");
        for(String w : parts){
            words.add(w);
        }
    }

    public String union(WordSet oth){
        Set<String> res = new TreeSet<>(this.words);
        res.addAll(oth.words);
        return  String.join(" ", res);
    }
    public String intersection(WordSet other) {
        Set<String> result = new TreeSet<>(this.words);
        result.retainAll(other.words);
        return String.join(" ", result);
    }


}
public class J04022 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}
