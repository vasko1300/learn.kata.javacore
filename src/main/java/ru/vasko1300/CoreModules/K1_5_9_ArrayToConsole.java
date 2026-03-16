package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K1_5_9_ArrayToConsole {
    public static void main(String[] args) {
        int[] arrA = {1,2,3,4,5,5,6,7,7};
        int[] arrB = {};

        printArray(arrA);
        printArray(arrB);
    }

    public static void printArray(int[] numbers) {
        System.out.println(Arrays.toString(numbers));
    }
}
