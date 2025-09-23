package ru.kovaleva.itk;

import java.util.Arrays;

import static ru.kovaleva.itk.CollectionFilter.filter;

public class Main {

    public static void main(String[] args) {
        String[] words = {"itk", "java", "kovaleva", "filter"};
        String[] longWords = filter(words, s -> s.length() > 3 ? s : null);
        System.out.println(Arrays.toString(longWords));

        //String[] filterEmpty = filter(null, null);

        String[] emptyArr = {};
        String[] emptyFilter = filter(emptyArr, s -> s.length() > 3 ? s : null);
        System.out.println(Arrays.toString(emptyFilter));

    }
}
