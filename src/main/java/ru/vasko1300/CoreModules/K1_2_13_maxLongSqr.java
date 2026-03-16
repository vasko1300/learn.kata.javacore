package ru.vasko1300.CoreModules;

import java.math.BigInteger;

public class K1_2_13_maxLongSqr {
    public static void main(String[] args) {
        maxLongSqr();
    }

    public static void maxLongSqr() {
        BigInteger maxLong = BigInteger.valueOf(Long.MAX_VALUE);
        BigInteger maxLongSqr = maxLong.multiply(maxLong);
        System.out.println(maxLongSqr);
    }
}
