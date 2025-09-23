package ru.kovaleva.itk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CollectionFilter {

    public static <T> T[] filter(T[] array, Filter<T> filter) {
        if (array == null || filter == null) {
            throw new IllegalArgumentException("array или filter не должен быть null");
        }
        if (array.length == 0) {
            return array;
        }

        List<T> resultList = new ArrayList<>();
        for (T element : array) {
            T transformed = filter.apply(element);
            if (transformed != null) {
                resultList.add(transformed);
            }
        }

        return resultList.toArray(Arrays.copyOf(array, resultList.size()));
    }
}
