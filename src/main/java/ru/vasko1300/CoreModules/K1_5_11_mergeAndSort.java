package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K1_5_11_mergeAndSort {
    public static void main(String[] args) {
        int[] arrA = {1, 3, 7, 5};
        int[] arrB = {8, 4, 2, 4};
        System.out.println(Arrays.toString(mergeAndSort(arrA, arrB)));
    }

    public static int[] mergeAndSort(int[] firstArray, int[] secondArray) {
        int[] result = new int[firstArray.length + secondArray.length];
        if (firstArray.length != 0) {
            System.arraycopy(firstArray, 0, result, 0, firstArray.length);
        }
        if (secondArray.length != 0) {
            System.arraycopy(secondArray, 0, result, firstArray.length, secondArray.length);
        }
        Arrays.sort(result);
        return result;
    }
}
