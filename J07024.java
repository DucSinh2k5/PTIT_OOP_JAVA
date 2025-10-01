package model2;

import java.io.*;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;


class WordSet{
    public Set<String> words;

    public WordSet(String filename) throws IOException {
        words = new TreeSet<>();
        Scanner sc = new Scanner(new File(filename));
        while (sc.hasNext()) {
            words.add(sc.next().toLowerCase());
        }
        sc.close();
    }

    public String difference(WordSet oth){
        Set<String> set1 = new TreeSet<>(this.words);
        set1.removeAll(oth.words);
        return String.join(" ", set1);
    }

}
public class J07024 {
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.difference(s2));
        System.out.println(s2.difference(s1));
    }

}
