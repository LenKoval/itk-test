package ru.kovaleva.itk;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.groupingByConcurrent;
import static java.util.stream.Collectors.averagingInt;

public class ParallelStreamCollectMapAdvancedExample {

    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Student1", Map.of("Math", 90, "Physics", 85)),
                new Student("Student2", Map.of("Math", 95, "Physics", 88)),
                new Student("Student3", Map.of("Math", 88, "Chemistry", 92)),
                new Student("Student4", Map.of("Physics", 78, "Chemistry", 85))
        );

        students.parallelStream()
                .flatMap(student -> student.getGrades().entrySet().stream())
                .collect(groupingByConcurrent(Map.Entry::getKey, averagingInt(Map.Entry::getValue)))
                .entrySet()
                .forEach(System.out::println);
    }
}
