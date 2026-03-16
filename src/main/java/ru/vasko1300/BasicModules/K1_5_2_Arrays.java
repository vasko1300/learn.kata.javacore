package ru.vasko1300.BasicModules;

public class K1_5_2_Arrays {
    public static void main(String[] args){
        int[] myArray = new int[5];
        fillAndPrintArray(myArray);
    }
    static void fillAndPrintArray(int[] arr){
        for (int i=0; i < arr.length; i++){
            arr[i] = i * i;
            System.out.println(arr[i]);
        }
    }
}
