package ru.kovaleva.itk;

import java.util.Arrays;
import java.util.Objects;

public class CollectionFilter {

    public static <T> T[] filter(T[] array, Filter<T> filter) {
        return Arrays.stream(array)
                .map(filter::apply)
                .filter(Objects::nonNull)
                .toArray(size -> Arrays.copyOf(array, size));
    }
}
