package ru.kovaleva.itk;

public interface Filter<T> {

    T apply(T o);
}
