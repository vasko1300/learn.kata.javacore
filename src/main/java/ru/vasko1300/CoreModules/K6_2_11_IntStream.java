package ru.vasko1300.CoreModules;

import java.util.function.IntUnaryOperator;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class K6_2_11_IntStream {
    static void main(String[] args) {
        int seed = 13;
        pseudoRandomStream(seed)
                .limit(10)
                .forEach(System.out::println);
    }
    public static IntStream pseudoRandomStream(int seed) {
        return IntStream.iterate(seed, n -> ((n * n) / 10) % 1000);
    }
}
