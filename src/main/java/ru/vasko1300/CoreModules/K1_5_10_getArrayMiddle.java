package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K1_5_10_getArrayMiddle {
    public static void main(String[] args) {
        int[] arrA = {1, 5, 2, 17};
        int[] arrB = {14, 16, 3};
        int[] arrC = {};

        System.out.println(Arrays.toString(getArrayMiddle(arrA)));
        System.out.println(Arrays.toString(getArrayMiddle(arrB)));
        System.out.println(Arrays.toString(getArrayMiddle(arrC)));
    }

    public static int[] getArrayMiddle(int[] numbers) {
        if (numbers.length == 0) {
            return numbers;
        } else if (numbers.length % 2 == 0) {
            int[] middle = Arrays.copyOfRange(numbers, numbers.length / 2 - 1, numbers.length / 2 + 1);
            return middle;
        } else {
            int[] middle = Arrays.copyOfRange(numbers, numbers.length / 2, numbers.length / 2 + 1);
            return middle;
        }
    }
}
