package ru.kovaleva.itk;

import static ru.kovaleva.itk.CollectionFilter.filter;

public class Main {

    public static void main(String[] args) {
        String[] words = {"itk", "kovaleva"};
        String[] uppercased = filter(words, s -> s.toUpperCase());
        for (String w : uppercased) {
            System.out.println(w);
        }
    }
}
