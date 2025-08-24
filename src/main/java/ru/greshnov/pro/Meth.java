package ru.greshnov.pro;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Meth {
    public static List<String> first(List<String> lst) {
        return lst
                .stream()
                .filter(x -> Objects.nonNull(x) && !x.isBlank())
                .distinct()
                .toList();
    }
    public static Long second(List<String> lst) {
        return lst
                .stream()
                .flatMapToInt(String::chars)
                .filter(Character::isLetter)
                .distinct()
                .count();
    }
    public static String third(List<String> lst) {
        return lst
                .stream()
                .max(Comparator.comparing(String::length))
                .get();
    }
    public static Integer fourth(List<Integer> lst) {
        return lst
                .stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .skip(2)
                .findFirst()
                .orElse(null);
    }
    public static List<String> fifth(List<Employee> lst) {
        return lst
                .stream()
                .filter(x -> x.getPost().equals("Инженер"))
                .sorted(Comparator.comparing(Employee::getAge).reversed())
                .limit(3)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
    public static Double sixth(List<Employee> lst) {
        return lst
                .stream()
                .filter(x -> x.getPost().equals("Инженер"))
                .map(Employee::getAge)
                .mapToDouble(Integer::doubleValue)
                .average()
                .orElse(0.0);
    }
    public static Map<Integer, List<String>> seventh(String lst) {
        return Arrays
                .stream(lst
                        .replaceAll("[,.!?]+","")
                        .trim()
                        .toUpperCase()
                        .split(" "))
                .distinct()
                .collect(Collectors.toMap(String::length,
                        value -> List.of(value),
                        (key1, key2) -> Stream.concat(key1.stream(), key2.stream()).toList()));
    }
    public static List<String> eighth(List<String> lst) {
        return lst
                .stream()
                .flatMap(x -> Stream.of(x
                        .replaceAll("[,.!?]+","")
                        .trim()
                        .toUpperCase()
                        .split(" ")))
                //.distinct()
                .collect(Collectors.toMap(String::length,
                value -> List.of(value),
                        (key1, key2) -> Stream.concat(key1.stream(), key2.stream()).toList()))
                .entrySet()
                .stream()
                .max(Comparator.comparingInt(Map.Entry::getKey))
                .map(Map.Entry::getValue)
                .orElse(null);
    }
}
