package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K0_Interviews_MergingTwoArrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 4, 100};
        int[] arr2 = {-4, 0, 21};
        int[] mergedArray = new int[arr1.length + arr2.length];
        for (int i = 0, j = 0, x = 0; x < mergedArray.length; x++) {
            if (i == arr1.length) {
                mergedArray[x] = arr2[j];
                j++;
            } else if (j == arr2.length) {
                mergedArray[x] = arr1[i];
                i++;
            } else if (arr1[i] <= arr2[j]) {
                mergedArray[x] = arr1[i];
                i++;
            } else {
                mergedArray[x] = arr2[j];
                j++;
            }
        }
        System.out.println(Arrays.toString(mergedArray));
    }
}
