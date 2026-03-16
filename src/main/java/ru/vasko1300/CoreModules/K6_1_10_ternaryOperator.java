package ru.vasko1300.CoreModules;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

public class K6_1_10_ternaryOperator {
    static void main(String[] args) {
        new K6_1_10_ternaryOperator().run();
    }
    public void run() {
        Predicate<Object> condition = Objects::isNull;
        Function<Object, Integer> ifTrue = obj -> -1;
        Function<CharSequence, Integer> ifFalse = CharSequence::length;
        Function<String, Integer> safeStringLength = ternaryOperator(condition, ifTrue, ifFalse);
        System.out.println(safeStringLength.apply("asdf"));;
    }
    public <T, U> Function<T, U> ternaryOperator(
        Predicate<? super T> condition,
        Function<? super T, ? extends U> ifTrue,
        Function<? super T, ? extends U> ifFalse) {
        return str -> condition.test(str) ? ifTrue.apply(str) : ifFalse.apply(str);
    }
}
