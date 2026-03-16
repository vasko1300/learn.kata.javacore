package ru.vasko1300.CoreModules;

public class K1_5_3_ArrayPrint {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 5, 6, 7, 7};
        printArray(numbers);
    }
    public static void printArray(int[] numbers) {
        if (numbers.length == 0) {
            System.out.println("[]");
        } else {
            System.out.print("[");
            for (int i = 0; i < numbers.length - 1; i++) {
                System.out.print(numbers[i] + ", ");
            }
            System.out.println(numbers[numbers.length - 1] + "]");
        }
    }
}
