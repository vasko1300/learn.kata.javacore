package ru.vasko1300.CoreModules;

import java.math.BigInteger;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class K6_2_15_Factorial {
    static void main(String[] args) {
        System.out.println(factorial(0));
    }
    public static BigInteger factorial(int value) {
        return IntStream
                .rangeClosed(1, value)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, BigInteger::multiply);
    }
}
