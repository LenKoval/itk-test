package ru.kovaleva.itk;

import java.util.Map;

import static ru.kovaleva.itk.ElementCounter.countOfElements;

public class Main {

    public static void main(String[] args) {
        String[] words = {"java", "itk", "itk", "java", "java", "lena"};
        Map<String, Integer> result1 = countOfElements(words);

        System.out.println(result1);

        String[] empty = {};
        Map<String, Integer> result2 = countOfElements(empty);

        System.out.println(result2);
    }
}
