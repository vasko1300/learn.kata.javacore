package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K1_5_5_getArrayMiddle {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 4, 5, 7};
        System.out.println(Arrays.toString(getArrayMiddle(numbers)));
    }
    
    public static int[] getArrayMiddle(int[] numbers) {
        int[] result;
        if (numbers.length == 0) {
            result = new int[0];
        } else if (numbers.length % 2 == 0) {
            result = new int[2];
            result[0] = numbers[numbers.length / 2 - 1];
            result[1] = numbers[numbers.length / 2];
        } else {
            result = new int[1];
            result[0] = numbers[numbers.length / 2];
        }
        return result;
    }
}
