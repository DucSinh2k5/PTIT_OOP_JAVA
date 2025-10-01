package model2;

import java.io.*;
import java.util.*;
class WordSet {
    private Set<String> words;

    public WordSet(String filename) throws IOException {
        words = new TreeSet<>();
        Scanner sc = new Scanner(new File(filename));
        while (sc.hasNext()) {
            words.add(sc.next().toLowerCase());
        }
        sc.close();
    }

    public String union(WordSet other) {
        Set<String> result = new TreeSet<>(this.words);
        result.addAll(other.words);
        return String.join(" ", result);
    }

    public String intersection(WordSet other) {
        Set<String> result = new TreeSet<>(this.words);
        result.retainAll(other.words);
        return String.join(" ", result);
    }
}

public class J07014 {
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}
