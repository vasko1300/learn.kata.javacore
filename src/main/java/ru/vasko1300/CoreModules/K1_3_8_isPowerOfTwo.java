package ru.vasko1300.CoreModules;

import java.math.BigDecimal;
import java.math.BigInteger;

public class K1_3_8_isPowerOfTwo {
    public static void main(String[] args) {
        int value = 1;
        {
            System.out.println(isPowerOfTwo1(value)); // Максимальное значение для этого метода около 262144
            System.out.println(isPowerOfTwo2(value)); // Побитовое сравнение
            System.out.println(isPowerOfTwo3(value)); // С помощью логарифма int по основанию 2
            System.out.println(isPowerOfTwo4(value)); // С помощью перебора и условия
            System.out.println(isPowerOfTwo5(value)); // С помощью функции Integer.bitCount(int)
        }
    }

    public static boolean isPowerOfTwo1(int value) {
        if (value == 0) {
            return false;
        }
        String binaryFromDecimalString = Integer.toString(Math.abs(value), 2);
        long decimalFromString = Long.parseLong(binaryFromDecimalString);
        long log10Value = (long) Math.log10(decimalFromString);
        boolean is = ((long) Math.pow(10, log10Value) == decimalFromString);
        return is;
    }
    public static boolean isPowerOfTwo2(int value) {
        value = Math.abs(value);
        if ((value & (value - 1)) == 0 && value != 0) {
            return true;
        }
        return false;
    }
    public static boolean isPowerOfTwo3(int value) {
        if (value == 0) {
            return false;
        }

        value = Math.abs(value);
        int log2Value = (int) (Math.log(value) / Math.log(2));
        return value == Math.pow(2, log2Value);
    }
    public static boolean isPowerOfTwo4(int value) {
        if (value == 0) {
            return false;
        } else if (value == 1) {
            return true;
        }

        int log2Value;
        value = Math.abs(value);
        if (value == 1) {
            log2Value = 0;
        } else {
            int y = value;
            for (log2Value = 1; (Math.round(y / 2) != 1); log2Value++) {
                y = Math.round(y / 2); // при value = 2 следующий цикл выполнен не будет
            }
        }
        return value == Math.pow(2, log2Value);
    }
    public static boolean isPowerOfTwo5(int value) {
        return Integer.bitCount(Math.abs(value)) == 1;
    }
}
