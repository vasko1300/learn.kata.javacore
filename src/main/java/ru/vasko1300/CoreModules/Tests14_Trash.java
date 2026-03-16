package ru.vasko1300.CoreModules;

import java.util.*;
import java.util.function.BiFunction;
import java.util.stream.Collector;
import java.util.stream.Stream;

public class Tests14_Trash {
    public static void main(String[] args) {
        // <R, A> R collect(Collector<? super T, A, R> collector)
        Stream.of("one", "two", "three", "four",  "five", "six", "seven", "eight", "nine")
                .collect(minMax(Comparator.comparingInt(String::length),
                        (min, max) -> min + "|" + max))
                .ifPresent(System.out::println);
    }
    static <T, R> Collector<? super T, ?, Optional<R>> minMax(Comparator<? super T> comparator, BiFunction<? super T, ? super T, ? extends R> finisher) {
        class Acc {
            T min;
            T max;
            boolean present;

            void add(T t) {
                if (present) {
                    if (comparator.compare(min, t) > 0) min = t;
                    if (comparator.compare(max, t) < 0) max = t;
                } else {
                    min = max = t;
                    present = true;
                }
            }
            Acc combine(Acc other) {
                if (comparator.compare(min, other.min) > 0) min = other.min;
                if (comparator.compare(max, other.max) < 0) max = other.max;
                return this;
            }
        }
        return Collector.of(
                Acc::new,
                Acc::add,
                Acc::combine,
                acc -> acc.present ? Optional.of(finisher.apply(acc.min, acc.max)) : Optional.empty());
    }
}
