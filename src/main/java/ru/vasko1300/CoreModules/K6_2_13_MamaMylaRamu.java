package ru.vasko1300.CoreModules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class K6_2_13_MamaMylaRamu {
    static void main(String[] args) {
//     Мама мыла-мыла-мыла раму!
//     Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed sodales consectetur purus at faucibus. Donec mi quam, tempor vel ipsum non, faucibus suscipit massa. Morbi lacinia velit blandit tincidunt efficitur. Vestibulum eget metus imperdiet sapien laoreet faucibus. Nunc eget vehicula mauris, ac auctor lorem. Lorem ipsum dolor sit amet, consectetur adipiscing elit. Integer vel odio nec mi tempor dignissim.

//        Scanner sc = new Scanner(System.in);
//        sc.useLocale(Locale.ROOT);
//        sc.useDelimiter("[\\s\\p{Punct}]+");
//        sc.tokens()
//                .map(String::toLowerCase)
//                .collect(Collectors.groupingBy(String::toString, Collectors.counting()))
//                .entrySet()
//                .stream()
//                .sorted(Map.Entry.<String, Long>comparingByValue()
//                        .reversed()
//                        .thenComparing(Map.Entry.comparingByKey()))
//                .map(entry -> entry.getKey())
//                .limit(10)
//                .forEach(System.out::println);
        Map<String, Integer> wordMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ROOT);
        sc.useDelimiter("[\\s\\p{Punct}]+");
        sc.tokens()
                .map(String::toLowerCase)
                .map(w -> {
                    wordMap.put(w, wordMap.getOrDefault(w, 0) + 1);
                    return Map.entry(w, wordMap.get(w));
                })
                .sorted(Map.Entry.<String, Integer>comparingByValue()
                        .reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .map(Map.Entry::getKey)
                .distinct()
                .limit(10)
                .forEach(System.out::println);
    }
}