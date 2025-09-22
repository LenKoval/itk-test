package ru.kovaleva.itk;

import java.util.Arrays;

public class CollectionFilter {

    public static <T> T[] filter(T[] array, Filter<T> filter) {
        return Arrays.stream(array)
                .map(filter::apply)
                .toArray(size -> Arrays.copyOf(array, size));
    }
}
