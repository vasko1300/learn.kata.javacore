package ru.vasko1300.CoreModules;

import java.util.Objects;

public class K5_1_13_Pair_GenericClass {
    public static void main(String[] args) {
        Pair<Integer, String> pair = Pair.of(1, "hello");

        Integer i = pair.getFirst(); // 1

        String s = pair.getSecond(); // "hello"

        Pair<Integer, String> pair2 = Pair.of(1, "hello");

        boolean mustBeTrue = pair.equals(pair2); // true!

        boolean mustAlsoBeTrue = pair.hashCode() == pair2.hashCode(); // true!
        System.out.println(mustBeTrue);
        System.out.println(mustAlsoBeTrue);
    }
    public static class Pair<T, U> {
        private final T first;
        private final U second;
        private Pair(T first, U second) {
            this.first = first;
            this.second = second;
        }
        public T getFirst() {
            return first;
        }
        public U getSecond() {
            return second;
        }
        public static <T, U> Pair<T, U> of(T first, U second) {
            return new Pair(first, second);
        }

        @Override
        public int hashCode() {
            return Objects.hash(getFirst(), getSecond());
        }
        @Override
        public boolean equals(Object pair) {
            return this.hashCode() == pair.hashCode();
        }
    }
}
