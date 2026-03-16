package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K1_5_4_getSubArrayBetween {
    public static void main(String[] args) {
        int[] numbers = {1,3,5,6,9,11,24};
        int start = 4;
        int end = 10;
        System.out.println(Arrays.toString(getSubArrayBetween(numbers, start, end)));
    }

    public static int[] getSubArrayBetween(int[] numbers, int start, int end) {
        int[] result;
        int startIndex = -1;
        int endIndex = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] >= start && numbers[i] <= end) {
                startIndex = i;
                break;
            }
        }
        for (int i = numbers.length - 1; i >= 0 ; i--) {
            if (numbers[i] >= start && numbers[i] <= end) {
                endIndex = i;
                break;
            }
        }
        if (startIndex >= 0 && endIndex >= 0) {
            result = new  int[endIndex - startIndex + 1];
            for (int i = 0, j = startIndex; i < result.length; i++, j++) {
                result[i] = numbers[j];
            }
        } else {
            result = new  int[0];
        }
        return result;
    }
}
