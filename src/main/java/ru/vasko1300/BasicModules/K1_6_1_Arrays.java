package ru.vasko1300.BasicModules;

public class K1_6_1_Arrays {
    public static void main(String[] args){
        int[] myArray = new int[5];
        printArray(myArray);
    }
    public static void printArray(int[] array) {
        fillArray(array);
    }
    public static void fillArray(int[] array) {
        for (int i = 0; i < array.length; i++){
            array[i] = i * i;
            System.out.println(array[i]);
        }
    }
}
