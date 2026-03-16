package ru.vasko1300.CoreModules;

import java.math.BigInteger;

public class K1_4_6_Factorial {
    public static void main(String[] args) {
        int argument = 5;
        System.out.println(factorialTroughFor(argument));
        System.out.println(factorial(argument));
    }

    public static BigInteger factorialTroughFor(int argument) {
        BigInteger factorial = BigInteger.ONE;
        for (int i = 1; i <= argument; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }
        return factorial;
    }

    public static BigInteger factorial(int n) {
        if (n == 0 || n == 1) {
            return BigInteger.ONE;
        }
        return BigInteger.valueOf(n).multiply(factorial(--n));
    }
}
