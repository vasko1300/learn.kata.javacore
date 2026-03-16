package ru.vasko1300.BasicModules;

public class K1_5_3_Arrays {
    public static void main(String[] args){
        int[] myArray1 = {1, 2, 3, 4, 5};
        int[] myArray2 = {6, 7, 8, 9, 10};
        mergeArrays(myArray1, myArray2);
        mergeArrays2(myArray1, myArray2);
    }
    static int[] mergeArrays(int[] firstArray, int[] secondArray){
        int isum = firstArray.length + secondArray.length;
        int[] mergedArray = new int[isum];
        for (int i=0; i < firstArray.length; i++){
            mergedArray[i] = firstArray[i];
        }
        for (int i = firstArray.length, j = 0; i < isum; i++, j++){
            mergedArray[i] = secondArray[j];
        }
        return mergedArray;
    }
    static int[] mergeArrays2(int[] firstArray, int[] secondArray){
        int isum2 = firstArray.length + secondArray.length;
        int[] mergedArray2 = new int[isum2];
        System.arraycopy(firstArray, 0, mergedArray2, 0, firstArray.length);
        System.arraycopy(secondArray, 0, mergedArray2, firstArray.length, secondArray.length);
        for (int i = 0; i < isum2; i++){
            System.out.println(mergedArray2[i]);
        }
        return mergedArray2;
    }
}
