package ru.vasko1300.CoreModules;

import java.util.Comparator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class K6_2_12_findMinMax {
    public static void main(String[] args) {
        Stream<Integer> stream = IntStream.range(0, 10).boxed();
        Comparator<Integer> order = Comparator.reverseOrder();
        BiConsumer<Integer, Integer> minMaxConsumer = (a, b) -> {
            System.out.println(a + " " + b);
        };
        new K6_2_12_findMinMax().findMinMax(stream, order, minMaxConsumer);
    }
    public <T> void findMinMax(
            Stream<? extends T> stream,
            Comparator<? super T> order,
            BiConsumer<? super T, ? super T> minMaxConsumer) {
        List<? extends T> list = stream.toList();
        T max = list.stream().max(order).orElse(null);
        T min = list.stream().min(order).orElse(null);
        minMaxConsumer.accept(min, max);
    }
}
