package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K1_5_7_mergeAndSort {
    public static void main(String[] args) {
        int[] firstArray = {7, 3, 9};
        int[] secondArray = {1, 9, 2};
        System.out.println(Arrays.toString(mergeAndSort(firstArray, secondArray)));
    }

    public static int[] mergeAndSort(int[] firstArray, int[] secondArray) {
        if (firstArray == null) firstArray = new int[0];
        if (secondArray == null) secondArray = new int[0];
        int[] result = new int[firstArray.length + secondArray.length];
        System.arraycopy(firstArray, 0, result, 0, firstArray.length);
        System.arraycopy(secondArray, 0, result, firstArray.length, secondArray.length);
//        Arrays.sort(result);
        
        int n = result.length;
        boolean swapped;
        
        do {
            swapped = false;
            for (int i = 1; i < n; i++) {
                if (result[i - 1] > result[i]) {
                    // Обмен значениями
                    int temp = result[i];
                    result[i] = result[i - 1];
                    result[i - 1] = temp;
                    swapped = true;
                }
            }
            n--;
        } while (swapped);
        
        return result;
    }
}
