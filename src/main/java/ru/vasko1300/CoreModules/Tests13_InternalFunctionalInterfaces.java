package ru.vasko1300.CoreModules;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Tests13_InternalFunctionalInterfaces {
    public static void main(String[] args) {
        Consumer<String> stringConsumer = System.out::println;
        stringConsumer.accept("Hello World!");

        ((Consumer<String>) (System.out::println)).accept("Hello World!");

        Supplier<String> stringSupplier = () -> new Random().nextInt() % 2 == 0 ? "even" : "odd";
        Supplier<String> stringSupplier2 = () -> {
            int i = new Random().nextInt();
            return i % 2 == 0 ? i + ": even" : i + ": odd";
        };
        System.out.println(stringSupplier.get());
        System.out.println(stringSupplier2.get());

        List<String> list = Arrays.asList("Sam", "Suzi", "Bob", "Stuart");
        Predicate<String> nameStartsWithS = s -> s.startsWith("S");
        List<String> sNames = list.stream().filter(nameStartsWithS).toList();
        System.out.println(sNames);
        System.out.println(sNames.getClass());

        List<Integer> converted = list.stream()
                .filter(s -> s.startsWith("S"))
                .map(String::toUpperCase)
                .map(String::length)
                .toList();
        System.out.println(converted);

        List<String> sNamesUppered = list.stream()
                .map(sName -> {
                    if (sName.startsWith("S")) {
                        return sName.toUpperCase();
                    }
                    return sName;
                })
                .toList();
        sNamesUppered.forEach(System.out::println);
    }
}